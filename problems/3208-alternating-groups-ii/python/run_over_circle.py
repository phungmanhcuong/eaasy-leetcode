class Solution:
    def numberOfAlternatingGroups(self, colors: List[int], k: int) -> int:
        n = len(colors)
        count, run = 0, 1  # run: alternating tiles ending at position i
        for i in range(1, n + k - 1):  # go past the end to catch groups that wrap
            run = run + 1 if colors[i % n] != colors[(i - 1) % n] else 1
            if run >= k:  # the window of k tiles ending here alternates
                count += 1
        return count
