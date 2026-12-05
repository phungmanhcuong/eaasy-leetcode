class Solution:
    def colorTheArray(self, n: int, queries: List[List[int]]) -> List[int]:
        color = [0] * (n + 2)  # padded with 0 at both ends (0 = no colour)

        def pairs_at(i: int) -> int:
            return sum(1 for j in (i - 1, i + 1) if color[i] and color[i] == color[j])

        pairs, res = 0, []
        for index, c in queries:
            i = index + 1
            pairs -= pairs_at(i)  # forget this cell's old pairs
            color[i] = c
            pairs += pairs_at(i)  # count its new pairs
            res.append(pairs)
        return res
