class Solution:
    def totalFruit(self, fruits: List[int]) -> int:
        count = defaultdict(int)  # fruit type -> occurrences inside the window
        best = left = 0
        for right, f in enumerate(fruits):
            count[f] += 1
            while len(count) > 2:  # three types: give up trees from the left
                g = fruits[left]
                count[g] -= 1
                if count[g] == 0:
                    del count[g]
                left += 1
            best = max(best, right - left + 1)
        return best
