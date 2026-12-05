class Solution:
    def jobScheduling(self, startTime: List[int], endTime: List[int], profit: List[int]) -> int:
        jobs = sorted(zip(endTime, startTime, profit))
        ends = [e for e, _, _ in jobs]
        best = [0]  # best[i]: most profit using the first i jobs in end order
        for i, (end, start, gain) in enumerate(jobs):
            k = bisect_right(ends, start, 0, i)  # jobs that finish by the start of this one
            best.append(max(best[-1], best[k] + gain))  # skip it, or take it
        return best[-1]
