class Solution:
    def longestDiverseString(self, a: int, b: int, c: int) -> str:
        left = {"a": a, "b": b, "c": c}
        out = []
        while True:
            for ch in sorted(left, key=left.get, reverse=True):  # most copies left first
                if left[ch] == 0:
                    return "".join(out)  # nothing allowed is left
                if out[-2:] == [ch, ch]:
                    continue  # a third one in a row is not allowed
                out.append(ch)
                left[ch] -= 1
                break
            else:
                return "".join(out)
