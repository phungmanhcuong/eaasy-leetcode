class Solution:
    def kthLargestValue(self, matrix: List[List[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        px = [[0] * (n + 1) for _ in range(m + 1)]  # XOR of the rectangle rows 0..i-1, columns 0..j-1
        values = []
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                # the overlap px[i-1][j-1] is counted twice and cancels out, so XOR it back in
                px[i][j] = px[i - 1][j] ^ px[i][j - 1] ^ px[i - 1][j - 1] ^ matrix[i - 1][j - 1]
                values.append(px[i][j])
        return heapq.nlargest(k, values)[-1]
