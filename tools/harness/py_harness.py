"""Runs LeetCode-style Python solution files against JSON cases.

Input: the path of a jobs file (a JSON list), the same file the Java harness reads. Each solution file is executed
exactly as committed, in a namespace that holds what LeetCode provides (typing names, common modules, ListNode,
TreeNode). Output: one JSON line per job on stdout. tools/run.py compares the values with the expected ones.
"""

from __future__ import annotations

import copy
import json
import signal
import sys
import time
from collections import deque
from pathlib import Path

NODE_LIMIT = 2_000_000

PRELUDE = """
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, OrderedDict, defaultdict, deque
from functools import cache, cmp_to_key, lru_cache, reduce
from heapq import heapify, heappop, heappush, heappushpop, heapreplace, nlargest, nsmallest
from itertools import accumulate, chain, combinations, count, groupby, permutations, product, zip_longest
from math import ceil, comb, floor, gcd, inf, isqrt, lcm, log, log2, sqrt
from typing import Any, Callable, Deque, Dict, Generator, Iterable, Iterator, List, Optional, Set, Tuple, Union


class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next


class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right
"""


class CaseTimeout(Exception):
    pass


def _alarm(signum, frame):
    raise CaseTimeout()


def build_list(vals, ns):
    head = tail = None
    for v in vals or []:
        node = ns["ListNode"](v)
        if head is None:
            head = node
        else:
            tail.next = node
        tail = node
    return head


def build_tree(vals, ns):
    if not vals or vals[0] is None:
        return None
    node_cls = ns["TreeNode"]
    root = node_cls(vals[0])
    queue = deque([root])
    i = 1
    while queue and i < len(vals):
        node = queue.popleft()
        if vals[i] is not None:
            node.left = node_cls(vals[i])
            queue.append(node.left)
        i += 1
        if i < len(vals) and vals[i] is not None:
            node.right = node_cls(vals[i])
            queue.append(node.right)
        i += 1
    return root


def conv(value, type_name, ns):
    """JSON value -> the Python value LeetCode would pass for a parameter of this type."""
    t = (type_name or "").strip()
    if t == "ListNode":
        return build_list(value, ns)
    if t == "TreeNode":
        return build_tree(value, ns)
    if value is None:
        return None
    if t.endswith("[]"):
        return [conv(v, t[:-2], ns) for v in value]
    if t.startswith("list<") and t.endswith(">"):
        return [conv(v, t[5:-1], ns) for v in value]
    return value


def ser(value):
    if value is None or isinstance(value, (bool, int, str)):
        return value
    if isinstance(value, float):
        return value
    if isinstance(value, (list, tuple, deque)):
        return [ser(v) for v in value]
    if isinstance(value, (set, frozenset)):
        return [ser(v) for v in value]
    if isinstance(value, dict):
        return {str(k): ser(v) for k, v in value.items()}
    name = type(value).__name__
    if name == "ListNode":
        out = []
        while value is not None:
            if len(out) > NODE_LIMIT:
                raise RuntimeError("list longer than the limit (cycle?)")
            out.append(value.val)
            value = value.next
        return out
    if name == "TreeNode":
        out = []
        queue = deque([value])
        while queue:
            if len(out) > NODE_LIMIT:
                raise RuntimeError("tree larger than the limit (cycle?)")
            node = queue.popleft()
            if node is None:
                out.append(None)
                continue
            out.append(node.val)
            queue.append(node.left)
            queue.append(node.right)
        while out and out[-1] is None:
            out.pop()
        return out
    return str(value)


def run_case(ns, job, case):
    params = job.get("params") or []
    if job.get("adapter_py"):
        # a problem-specific run(args) builds the input (cycles, random pointers, graphs), calls the
        # solution and returns a plain value
        return {"value": ser(ns["run"](copy.deepcopy(case["args"])))}
    if job["kind"] == "design":
        cls = ns[job["name"]]
        methods = job.get("methods") or {}
        obj = None
        outs = []
        for k, op in enumerate(case["ops"]):
            raw = copy.deepcopy(case["args"][k])
            if k == 0:
                types = job.get("ctor_params") or []
                obj = cls(*[conv(v, types[i] if i < len(types) else "", ns) for i, v in enumerate(raw)])
                outs.append(None)
            else:
                types = methods.get(op) or []
                result = getattr(obj, op)(*[conv(v, types[i] if i < len(types) else "", ns) for i, v in enumerate(raw)])
                outs.append(ser(result))
        return {"value": outs}
    raw = copy.deepcopy(case["args"])
    args = [conv(v, params[i] if i < len(params) else "", ns) for i, v in enumerate(raw)]
    result = getattr(ns["Solution"](), job["name"])(*args)
    after = []
    for a in args:
        try:
            after.append(ser(a))
        except Exception:
            after.append(None)
    return {"value": ser(result), "args": after}


def timed(ns, job, case, timeout_s):
    t0 = time.perf_counter()
    signal.setitimer(signal.ITIMER_REAL, timeout_s)
    try:
        res = run_case(ns, job, case)
    except CaseTimeout:
        res = {"timeout": True}
    except RecursionError as exc:
        res = {"error": f"RecursionError: {exc}"}
    except Exception as exc:
        res = {"error": f"{type(exc).__name__}: {exc}"}
    finally:
        signal.setitimer(signal.ITIMER_REAL, 0)
    res["ms"] = int((time.perf_counter() - t0) * 1000)
    return res


def run_job(job):
    res = {"id": job["id"]}
    try:
        ns: dict = {"__name__": "solution"}
        exec(compile(PRELUDE, "<prelude>", "exec"), ns)
        if job.get("support_py"):
            exec(compile(Path(job["support_py"]).read_text(), job["support_py"], "exec"), ns)
        exec(compile(Path(job["file"]).read_text(), job["file"], "exec"), ns)
        if job.get("adapter_py"):
            exec(compile(Path(job["adapter_py"]).read_text(), job["adapter_py"], "exec"), ns)
    except Exception as exc:
        res["compile_error"] = f"{type(exc).__name__}: {exc}"
        return res
    timeout_s = job.get("timeout_ms", 10000) / 1000
    res["results"] = [timed(ns, job, case, timeout_s) for case in job["cases"]]
    return res


def main():
    jobs = json.loads(Path(sys.argv[1]).read_text())
    signal.signal(signal.SIGALRM, _alarm)
    real_out = sys.stdout
    sys.stdout = sys.stderr  # a solution's prints must not break the one-line-per-job output
    for job in jobs:
        real_out.write(json.dumps(run_job(job)) + "\n")
        real_out.flush()


if __name__ == "__main__":
    # Python 3.11+ keeps pure-Python calls off the C stack, so a high limit is enough for deep recursion.
    sys.setrecursionlimit(1_000_000)
    main()
