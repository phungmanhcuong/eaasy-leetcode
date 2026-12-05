class Solution:
    def longestSubsequenceRepeatedK(self, s: str, k: int) -> str:
        count = Counter(s)
        usable = sorted(c for c in count if count[c] >= k)  # letters that can appear in the answer at all

        def fits(seq: str) -> bool:
            """Is seq repeated k times a subsequence of s?"""
            target = seq * k
            j = 0
            for c in s:
                if j < len(target) and c == target[j]:
                    j += 1
            return j == len(target)

        best = ""
        level = [""]
        while level:  # level by level: longer candidates come later
            nxt = [cur + c for cur in level for c in usable if fits(cur + c)]
            if nxt:
                best = max(nxt)  # the longest found so far; the largest among them
            level = nxt
        return best
