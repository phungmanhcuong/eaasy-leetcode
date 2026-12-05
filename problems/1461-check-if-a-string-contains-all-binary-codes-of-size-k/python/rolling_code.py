class Solution:
    def hasAllCodes(self, s: str, k: int) -> bool:
        mask = (1 << k) - 1
        seen = set()
        code = 0
        for i, ch in enumerate(s):
            code = ((code << 1) & mask) | int(ch)  # drop the oldest bit, add the new one
            if i >= k - 1:
                seen.add(code)
        return len(seen) == 1 << k  # every one of the 2^k codes appeared
