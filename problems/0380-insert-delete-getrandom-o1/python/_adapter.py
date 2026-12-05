def run(args):
    """args: [operations, parameters]. Returns the result of every operation; a getRandom result is replaced by
    "ok" when the value is in the set. A last entry reports whether getRandom is uniform over the final content."""
    ops, params = args
    obj = None
    model = set()
    out = []
    for op, p in zip(ops, params):
        if op == "RandomizedSet":
            obj = RandomizedSet()
            out.append(None)
        elif op == "insert":
            out.append(obj.insert(p[0]))
            model.add(p[0])
        elif op == "remove":
            out.append(obj.remove(p[0]))
            model.discard(p[0])
        else:
            r = obj.getRandom()
            out.append("ok" if r in model else f"getRandom returned {r}, which is not in the set")
    per = 10000  # expected number of times each value is drawn
    seen = Counter(obj.getRandom() for _ in range(per * len(model)))
    for v in seen:
        if v not in model:
            return out + [f"getRandom returned {v}, which is not in the set"]
    for v in model:
        if not per * 0.93 <= seen[v] <= per * 1.07:
            return out + [f"not uniform: {v} drawn {seen[v]} times, expected about {per}"]
    return out + ["uniform"]
