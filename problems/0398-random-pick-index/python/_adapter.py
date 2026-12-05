def run(args):
    """args: [nums, targets]. For every target, draws many times; "uniform" when each of its indices is equally likely."""
    nums, targets = args
    given = list(nums)
    sol = Solution(list(nums))
    per = 10000  # expected number of draws per index
    for target in targets:
        places = [i for i, x in enumerate(given) if x == target]
        seen = Counter()
        for _ in range(per * len(places)):
            i = sol.pick(target)
            if not isinstance(i, int) or not 0 <= i < len(given) or given[i] != target:
                return f"pick({target}) returned {i}, which does not hold the target"
            seen[i] += 1
        for i in places:
            if not per * 0.93 <= seen[i] <= per * 1.07:
                return f"not uniform: index {i} picked {seen[i]} times, expected about {per}"
    return "uniform"
