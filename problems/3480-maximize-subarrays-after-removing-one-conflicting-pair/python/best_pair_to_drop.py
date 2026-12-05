class Solution:
    def maxSubarrays(self, n: int, conflictingPairs: List[List[int]]) -> int:
        starting_at = defaultdict(list)  # pairs listed by their smaller end a
        high = []
        for i, (x, y) in enumerate(conflictingPairs):
            starting_at[min(x, y)].append(i)
            high.append(max(x, y))
        gain = [0] * len(conflictingPairs)  # extra subarrays if this pair is dropped
        min1 = min2 = n + 1  # smallest and second smallest b among pairs with a >= l
        who = -1  # the pair with the smallest b
        base = 0
        for l in range(n, 0, -1):
            for i in starting_at[l]:
                b = high[i]
                if b < min1:
                    min1, min2, who = b, min1, i
                elif b < min2:
                    min2 = b
            base += min1 - l  # ends from l to min1 - 1 are fine
            if who != -1:
                gain[who] += min2 - min1  # without that pair, ends could reach min2 - 1
        return base + max(gain)
