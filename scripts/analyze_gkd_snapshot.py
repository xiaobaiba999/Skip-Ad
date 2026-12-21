#!/usr/bin/env python3
import sys
"""Analyze GKD snapshot node trees (flat list format): find ad markers and card structures."""
import json, sys

import sys as _sys
def load(sid):
    return json.load(open(sid + '/snapshot.json', encoding='utf-8'))

def build_tree(d):
    nodes = {n['id']: dict(n['attr'], _id=n['id'], _pid=n['pid']) for n in d['nodes']}
    kids = {}
    for n in d['nodes']:
        kids.setdefault(n['pid'], []).append(n['id'])
    return nodes, kids

def walk_tree(nodes, kids, nid, depth, out, maxdepth=80):
    if depth > maxdepth: return
    n = nodes[nid]
    out.append((depth, n))
    for c in sorted(kids.get(nid, [])):
        walk_tree(nodes, kids, c, depth + 1, out, maxdepth)

def label(n):
    cls = (n.get('name') or '?').split('.')[-1]
    s = f"{cls}"
    if n.get('vid'): s += f" vid={n['vid']}"
    if n.get('text') is not None: s += f' text="{n["text"]}"'
    if n.get('desc') is not None: s += f' desc="{n["desc"]}"'
    s += f" click={n.get('clickable')}"
    if n.get('visibleToUser') is not None: s += f" vis={n.get('visibleToUser')}"
    if n.get('childCount') is not None: s += f" ch={n.get('childCount')}"
    if n.get('width') is not None: s += f" wh={n.get('width')}x{n.get('height')}"
    if n.get('index') is not None: s += f" idx={n.get('index')}"
    return s

for sid in sys.argv[1:]:
    d = load(sid)
    nodes, kids = build_tree(d)
    ver = d.get('appVersionName') or (d.get('appInfo') or {}).get('versionName')
    print(f"\n{'='*95}\nSNAP {sid} · WeChat {ver} · {d.get('activityId','').split('.')[-1]} · nodes={len(nodes)}")
    flat = []
    walk_tree(nodes, kids, 0, 0, flat)
    # print markers
    marker_ids = []
    for depth, n in flat:
        txt = n.get('text') or ''
        desc = n.get('desc') or ''
        if ('广告' in txt or '广告' in desc or 'Sponsored' in txt or 'Sponsored' in desc
                or '廣告' in txt or '廣告' in desc):
            print(f"  d{depth}: {label(n)}")
            marker_ids.append(n['_id'])
    # for each marker, print its ancestor chain upward
    for mid in marker_ids:
        chain = []
        cur = nodes[mid]
        while cur['_pid'] != -1:
            cur = nodes[cur['_pid']]
            chain.append(cur)
        print(f"  --- ancestor chain for marker id={mid} (top-down):")
        for anc in reversed(chain):
            print(f"      {label(anc)}")
