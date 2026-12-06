def pair_with_sum(sorted_nums, target: int):
    """Indexes (i, j), i < j, with sorted_nums[i] + sorted_nums[j] == target, or None."""
    i, j = 0, len(sorted_nums) - 1
    while i < j:
        s = sorted_nums[i] + sorted_nums[j]
        if s == target:
            return i, j
        if s < target:
            i += 1  # need a bigger sum: only moving i can give one
        else:
            j -= 1
    return None
