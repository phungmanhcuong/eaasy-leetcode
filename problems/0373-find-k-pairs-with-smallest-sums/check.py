from collections import Counter


def check(args, expected, actual):
    """Pairs with equal sums may come in any order: compare the sums, and check every pair exists often enough."""
    nums1, nums2, k = args
    if len(actual) != len(expected):
        return False
    if sorted(a + b for a, b in actual) != sorted(a + b for a, b in expected):
        return False
    if [a + b for a, b in actual] != sorted(a + b for a, b in actual):
        return False  # must be listed by non-decreasing sum
    available = Counter()
    c1, c2 = Counter(nums1), Counter(nums2)
    for a, b in set(map(tuple, actual)):
        available[(a, b)] = c1[a] * c2[b]
    used = Counter(map(tuple, actual))
    return all(used[p] <= available[p] for p in used)
