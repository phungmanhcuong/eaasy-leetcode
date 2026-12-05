class Solution:
    def minimumEffort(self, tasks: List[List[int]]) -> int:
        start = spent = 0  # starting energy needed so far; energy used so far
        for actual, minimum in sorted(tasks, key=lambda t: t[1] - t[0], reverse=True):  # biggest gap first
            start = max(start, spent + minimum)  # we must still have `minimum` left at this point
            spent += actual
        return start
