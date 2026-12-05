class Solution:
    def hardestWorker(self, n: int, logs: List[List[int]]) -> int:
        best = (0, 0)  # (minus length, id): the smallest is the answer
        prev = 0  # the previous task ended here
        first = True
        for worker, end in logs:
            key = (-(end - prev), worker)  # longer first, then the smaller id
            if first or key < best:
                best, first = key, False
            prev = end
        return best[1]
