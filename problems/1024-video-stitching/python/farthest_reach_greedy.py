class Solution:
    def videoStitching(self, clips: List[List[int]], time: int) -> int:
        reach = [0] * (time + 1)  # reach[s]: farthest end among the clips that start at s
        for start, end in clips:
            if start <= time:
                reach[start] = max(reach[start], end)
        count = current_end = farthest = 0  # chosen clips cover [0, current_end]
        for t in range(time):
            farthest = max(farthest, reach[t])  # best end with one more clip starting in the covered part
            if farthest <= t:
                return -1  # no clip covers the moment after t
            if t == current_end:
                count += 1  # the current clip ends here: switch to the one reaching farthest
                current_end = farthest
        return count
