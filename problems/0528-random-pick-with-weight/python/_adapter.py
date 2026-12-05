def run(args):
    """args: [weights]. "proportional" when every index is picked in proportion to its weight (within 7 %)."""
    given = list(args[0])
    sol = Solution(list(given))
    per_unit = 8000  # expected picks per unit of weight
    hits = Counter()
    for _ in range(per_unit * sum(given)):
        i = sol.pickIndex()
        if not isinstance(i, int) or not 0 <= i < len(given):
            return f"pickIndex returned {i}"
        hits[i] += 1
    for i, weight in enumerate(given):
        expected = per_unit * weight
        if not expected * 0.93 <= hits[i] <= expected * 1.07:
            return f"not proportional: index {i} picked {hits[i]} times, expected about {expected}"
    return "proportional"
