class Solution:
    def numberOfUniqueGoodSubsequences(self, binary: str) -> int:
        mod = 1_000_000_007
        ends0 = ends1 = 0  # distinct subsequences starting with 1, by their last digit
        for c in binary:
            if c == "0":
                ends0 = (ends0 + ends1) % mod  # append 0 to every one of them
            else:
                ends1 = (ends0 + ends1 + 1) % mod  # append 1 to every one, or start "1"
        return (ends0 + ends1 + ("0" in binary)) % mod  # "0" itself counts once
