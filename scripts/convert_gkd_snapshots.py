#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""GKD 真机快照 → jvmTest 回归 fixture 转换器（含 PII 脱敏）。

来源：i.gkd.li 公开快照（flat 节点表：id/pid/attr），转为嵌套树 JSON
（name/attributes/children —— 与 MatchSimulatedNode 序列化同构，
可被 SimulatedNodeAdapter 直接消费）。

脱敏策略（保选择器语义、去个人内容）：
  · text/desc 为 null 保持 null（规则大量依赖 text!=null / desc$ 判别）；
  · 微信系统字符串白名单（广告/关闭/确认/取消/头像 等 UI 文案）原样保留；
  · desc$="的头像" 的赞助主头像：前缀统一替换为「主的」（后缀语义保留，
    v14 头像判别链只断言后缀；好友动态头像 desc='头像' 不动——判别面保留）；
  · 其余文本（朋友圈正文/好友昵称/电话号码等个人内容）→ 「<已脱敏>」；
  · 设备信息字段（device 等）不入 fixture；仅保留 appId/activityId/微信版本。

用法：convert_gkd_snapshots.py <snapDir>...   （/tmp/snaps/snap<id> 目录列表）
输出：skip-ad-v8/gkd-app/src/jvmTest/resources/wechat-snapshots/<id>.json
"""
import json
import os
import re
import sys

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT_DIR = os.path.join(REPO, "skip-ad-v8/gkd-app/src/jvmTest/resources/wechat-snapshots")

# 微信系统 UI 文案白名单（选择器断言面——非个人内容，原样保留）
SYSTEM_TEXT = re.compile(
    r"^(广告|廣告|Sponsored|头像|的头像|"
    r"关闭(该广告|广告|此广告)?|關閉(此廣告|廣告)?|Close|"
    r"直接关闭|关闭广告|不感兴趣(原因)?|对这条广告不感兴趣|"
    r"确认|取消|转发|评论|赞|全文|收起|"
    r"跳过|知道了|以后不再看到这种广告|.*广告.*不感兴趣.*)$"
)
AVATAR_DESC = re.compile(r"^(.*)的头像$")


def scrub_attr(attr: dict) -> dict:
    out = {}
    for k, v in attr.items():
        if k in ("text", "desc"):
            if v is None:
                out[k] = None
            elif k == "desc":
                m = AVATAR_DESC.match(v)
                if m is not None:
                    out[k] = "主的头像"  # 赞助主前缀统一脱敏；desc$="的头像" 语义保留
                elif v == "头像" or SYSTEM_TEXT.match(v):
                    out[k] = v
                else:
                    out[k] = "<已脱敏>"
            else:
                out[k] = v if SYSTEM_TEXT.match(v) else "<已脱敏>"
        else:
            out[k] = v
    return out


def convert(snap_dir: str) -> str:
    sid = os.path.basename(snap_dir).replace("snap", "")
    data = json.load(open(os.path.join(snap_dir, "snapshot.json"), encoding="utf-8"))
    nodes = {n["id"]: n for n in data["nodes"]}
    kids: dict = {}
    for n in data["nodes"]:
        kids.setdefault(n["pid"], []).append(n["id"])
    roots = [i for i in nodes if nodes[i]["pid"] not in nodes]
    assert len(roots) == 1, f"expect single root, got {len(roots)}"

    def build(nid: int) -> dict:
        n = nodes[nid]
        return {
            "name": n["attr"]["name"],
            "attributes": {k: v for k, v in scrub_attr(n["attr"]).items() if k != "name"},
            "children": [build(c) for c in sorted(kids.get(nid, []))],
        }

    ver = data.get("appVersionName") or (data.get("appInfo") or {}).get("versionName")
    fixture = {
        "source": "gkd-snapshot",
        "snapshotId": int(sid),
        "sourceUrl": f"https://i.gkd.li/i/{sid}",
        "appId": data.get("appId") or (data.get("appInfo") or {}).get("id"),
        "activityId": data.get("activityId"),
        "appVersionName": ver,
        "note": "真机节点树已脱敏（个人文本→<已脱敏>、赞助主前缀→主的；结构与选择器断言面原样）",
        "root": build(roots[0]),
    }
    return json.dumps(fixture, ensure_ascii=False, separators=(",", ":"))


def main() -> None:
    os.makedirs(OUT_DIR, exist_ok=True)
    for snap_dir in sys.argv[1:]:
        sid = os.path.basename(snap_dir).replace("snap", "")
        text = convert(snap_dir)
        out = os.path.join(OUT_DIR, f"{sid}.json")
        open(out, "w", encoding="utf-8").write(text)
        print(f"{sid}: {len(text)} chars -> {out}")


if __name__ == "__main__":
    main()
