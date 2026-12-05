class Solution:
    def splitArray(self, nums: List[int], k: int) -> int:
        n = len(nums)
        prefix = list(accumulate(nums, initial=0))
        # best[i]: smallest possible largest part when the first i numbers are split into j parts (j = current round)
        best = [0] + [inf] * n
        for j in range(1, k + 1):
            nxt = [inf] * (n + 1)
            for i in range(j, n + 1):
                top = inf
                for cut in range(i - 1, j - 2, -1):  # the last part is nums[cut:i]; it grows as cut moves left
                    last = prefix[i] - prefix[cut]
                    if last >= top:
                        break  # the last part alone is already no better than the best found
                    worst = best[cut] if best[cut] > last else last
                    if worst < top:
                        top = worst
                nxt[i] = top
            best = nxt
        return best[n]
