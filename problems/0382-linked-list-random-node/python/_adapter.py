def run(args):
    """args: [list values]. Draws many times and returns "uniform" when every node is drawn equally often."""
    vals = args[0]
    dummy = tail = ListNode(0)
    for v in vals:
        tail.next = ListNode(v)
        tail = tail.next
    copies = Counter(vals)
    sol = Solution(dummy.next)
    per = 10000  # expected number of draws per node
    seen = Counter(sol.getRandom() for _ in range(per * len(vals)))
    for v in seen:
        if v not in copies:
            return f"getRandom returned {v}, which is not in the list"
    for v, k in copies.items():
        want = per * k
        if not want * 0.93 <= seen[v] <= want * 1.07:
            return f"not uniform: {v} drawn {seen[v]} times, expected about {want}"
    return "uniform"
