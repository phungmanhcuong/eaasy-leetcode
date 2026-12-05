class Solution:
    def largestMerge(self, word1: str, word2: str) -> str:
        out = []
        i = j = 0
        while i < len(word1) or j < len(word2):
            # the larger remaining string goes first; on equal first letters this looks further ahead
            if word1[i:] > word2[j:]:
                out.append(word1[i])
                i += 1
            else:
                out.append(word2[j])
                j += 1
        return "".join(out)
