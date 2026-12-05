class Solution:
    def longestBalanced(self, s: str) -> int:
        best = run = 0
        for i, c in enumerate(s):  # one letter: the longest run
            run = run + 1 if i and s[i - 1] == c else 1
            best = max(best, run)
        for x, y, z in (("a", "b", "c"), ("a", "c", "b"), ("b", "c", "a")):  # two letters, z excluded
            first, diff = {0: -1}, 0  # difference -> first index with it
            for i, c in enumerate(s):
                if c == z:  # the third letter cuts the stretch
                    first, diff = {0: i}, 0
                    continue
                diff += 1 if c == x else -1
                if diff in first:
                    best = max(best, i - first[diff])  # equal counts since that index
                else:
                    first[diff] = i
        first = {(0, 0): -1}  # all three letters: two differences
        cnt = {"a": 0, "b": 0, "c": 0}
        for i, c in enumerate(s):
            cnt[c] += 1
            key = (cnt["a"] - cnt["b"], cnt["b"] - cnt["c"])
            if key in first:
                best = max(best, i - first[key])
            else:
                first[key] = i
        return best
