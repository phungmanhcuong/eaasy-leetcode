class Solution:
    def longestDecomposition(self, text: str) -> int:
        lo, hi = 0, len(text)  # the undecided part is text[lo:hi]
        chunks = 0
        while lo < hi:
            for length in range(1, (hi - lo) // 2 + 1):
                if text[lo : lo + length] == text[hi - length : hi]:
                    chunks += 2  # the shortest matching pair of outer chunks
                    lo += length
                    hi -= length
                    break
            else:
                chunks += 1  # what is left is the middle chunk
                break
        return chunks
