class Solution:
    def canArrange(self, arr: List[int], k: int) -> bool:
        count = Counter(x % k for x in arr)  # Python's % already gives 0..k-1 for negative numbers
        if count[0] % 2:
            return False  # numbers divisible by k must pair among themselves
        return all(count[r] == count[k - r] for r in range(1, k))  # remainder r pairs with k - r
