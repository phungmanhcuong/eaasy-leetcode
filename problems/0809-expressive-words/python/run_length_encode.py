class Solution:
    def expressiveWords(self, s: str, words: List[str]) -> int:
        def encode(t: str) -> List[Tuple[str, int]]:
            """Run-length encoding as (letter, length) pairs."""
            runs = []
            for c in t:
                if runs and runs[-1][0] == c:
                    runs[-1] = (c, runs[-1][1] + 1)
                else:
                    runs.append((c, 1))
            return runs

        target = encode(s)
        count = 0
        for w in words:
            runs = encode(w)
            if len(runs) == len(target) and all(
                    a == b and (m == k or (m > k and m >= 3))
                    for (a, m), (b, k) in zip(target, runs)):
                count += 1
        return count
