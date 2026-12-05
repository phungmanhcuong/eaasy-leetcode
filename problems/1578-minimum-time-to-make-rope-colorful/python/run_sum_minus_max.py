class Solution:
    def minCost(self, colors: str, neededTime: List[int]) -> int:
        total = 0
        i = 0
        while i < len(colors):
            j = i
            while j < len(colors) and colors[j] == colors[i]:  # one run of one colour
                j += 1
            run = neededTime[i:j]
            total += sum(run) - max(run)  # keep the slowest one, remove the rest
            i = j
        return total
