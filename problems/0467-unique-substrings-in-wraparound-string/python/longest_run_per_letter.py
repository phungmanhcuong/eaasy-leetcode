class Solution:
    def findSubstringInWraproundString(self, s: str) -> int:
        longest = defaultdict(int)  # longest[c]: length of the longest valid run that ends with letter c
        run = 0  # length of the valid run ending at the current position
        for i, c in enumerate(s):
            # the run continues when this letter follows the previous one in the alphabet (z -> a included)
            if i > 0 and (ord(c) - ord(s[i - 1])) % 26 == 1:
                run += 1
            else:
                run = 1
            if run > longest[c]:
                longest[c] = run
        # a run of length L ending with c contains L distinct valid strings ending with c
        return sum(longest.values())
