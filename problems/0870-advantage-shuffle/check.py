from collections import Counter


def check(args, expected, actual):
    """Any permutation of nums1 that achieves the maximum number of positions with actual[i] > nums2[i]."""
    nums1, nums2 = args
    if not isinstance(actual, list) or Counter(actual) != Counter(nums1):
        return False
    # the optimum: match sorted nums1 against sorted nums2 with two pointers
    a, b = sorted(nums1), sorted(nums2)
    best = j = 0
    for x in a:
        if x > b[j]:
            best += 1
            j += 1
    return sum(x > y for x, y in zip(actual, nums2)) == best
