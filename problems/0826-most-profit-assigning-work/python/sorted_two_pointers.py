class Solution:
    def maxProfitAssignment(self, difficulty: List[int], profit: List[int], worker: List[int]) -> int:
        jobs = sorted(zip(difficulty, profit))  # easiest job first
        total = best = j = 0  # best: best profit among the jobs the current worker can do
        for ability in sorted(worker):  # weakest worker first
            while j < len(jobs) and jobs[j][0] <= ability:
                best = max(best, jobs[j][1])  # stays valid for every stronger worker
                j += 1
            total += best
        return total
