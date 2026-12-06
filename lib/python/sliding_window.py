def longest_window(nums, limit: int) -> int:
    """Longest subarray with sum <= limit (all numbers >= 0).

    The same shape fits most window problems: add nums[right], then move left until the window is valid again.
    """
    best = left = total = 0
    for right, x in enumerate(nums):
        total += x  # grow on the right
        while total > limit:
            total -= nums[left]  # shrink on the left until valid
            left += 1
        best = max(best, right - left + 1)
    return best
