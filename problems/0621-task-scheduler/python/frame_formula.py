class Solution:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        count = Counter(tasks)
        most = max(count.values())
        tied = sum(1 for c in count.values() if c == most)  # how many task types have the maximum count
        # (most - 1) full rounds of length n + 1, then one last slot for each of the tied types
        frame = (most - 1) * (n + 1) + tied
        return max(frame, len(tasks))  # with many task types there is no idle time at all
