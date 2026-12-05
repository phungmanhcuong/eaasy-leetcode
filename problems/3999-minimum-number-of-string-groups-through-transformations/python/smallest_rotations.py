class Solution:
    def minimumGroups(self, words: List[str]) -> int:
        def smallest_rotation(s: str) -> str:
            """The smallest of all rotations of s, found with two competing start points."""
            n = len(s)
            if n == 0:
                return s
            d = s + s
            i, j, k = 0, 1, 0
            while i < n and j < n and k < n:
                a, b = d[i + k], d[j + k]
                if a == b:
                    k += 1
                    continue
                if a > b:
                    i += k + 1  # no rotation starting in i .. i + k can be the smallest
                else:
                    j += k + 1
                if i == j:
                    j += 1
                k = 0
            start = min(i, j)
            return d[start:start + n]

        # the two parts together also fix the length of the word
        return len({(smallest_rotation(w[0::2]), smallest_rotation(w[1::2])) for w in words})
