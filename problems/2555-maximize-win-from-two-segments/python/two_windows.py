class Solution:
    def maximizeWin(self, prizePositions: List[int], k: int) -> int:
        p = prizePositions
        best = [0] * (len(p) + 1)  # best[i]: most prizes in one segment using only prizes before i
        answer = left = 0
        for right in range(len(p)):
            while p[right] - p[left] > k:
                left += 1  # the segment ending at right covers prizes left..right
            here = right - left + 1
            answer = max(answer, here + best[left])  # plus the best segment entirely before it
            best[right + 1] = max(best[right], here)
        return answer
