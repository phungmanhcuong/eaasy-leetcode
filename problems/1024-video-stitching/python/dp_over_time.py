class Solution:
    def videoStitching(self, clips: List[List[int]], time: int) -> int:
        need = [0] + [inf] * time  # need[t]: fewest clips that cover [0, t]
        for t in range(1, time + 1):
            for start, end in clips:
                if start < t <= end:  # this clip can be the last one covering up to t
                    need[t] = min(need[t], need[start] + 1)
        return -1 if need[time] == inf else need[time]
