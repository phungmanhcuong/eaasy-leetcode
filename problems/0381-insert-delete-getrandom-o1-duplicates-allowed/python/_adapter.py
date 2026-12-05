def run(args):
    """args: [operations, parameters]. Returns the result of every operation; a getRandom result is replaced by
    "ok" when the value is in the collection. A last entry reports whether getRandom draws each value in
    proportion to its number of copies in the final content."""
    ops, params = args
    obj = None
    model = Counter()
    out = []
    for op, p in zip(ops, params):
        if op == "RandomizedCollection":
            obj = RandomizedCollection()
            out.append(None)
        elif op == "insert":
            out.append(obj.insert(p[0]))
            model[p[0]] += 1
        elif op == "remove":
            out.append(obj.remove(p[0]))
            if model[p[0]] > 0:
                model[p[0]] -= 1
        else:
            r = obj.getRandom()
            out.append("ok" if model[r] > 0 else f"getRandom returned {r}, which is not in the collection")
    model = +model  # drop the zero counts
    per = 10000  # expected number of draws per copy
    seen = Counter(obj.getRandom() for _ in range(per * sum(model.values())))
    for v in seen:
        if v not in model:
            return out + [f"getRandom returned {v}, which is not in the collection"]
    for v, copies in model.items():
        want = per * copies
        if not want * 0.93 <= seen[v] <= want * 1.07:
            return out + [f"not proportional: {v} drawn {seen[v]} times, expected about {want}"]
    return out + ["proportional"]
