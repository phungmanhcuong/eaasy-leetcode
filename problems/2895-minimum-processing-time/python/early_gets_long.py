class Solution:
    def minProcessingTime(self, processorTime: List[int], tasks: List[int]) -> int:
        p = sorted(processorTime)  # free earliest first
        t = sorted(tasks, reverse=True)  # longest first
        return max(p[i] + t[4 * i] for i in range(len(p)))  # its longest task decides when it is done
