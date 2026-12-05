class Solution:
    def shortestBeautifulSubstring(self, s: str, k: int) -> str:
        ones = [i for i, c in enumerate(s) if c == "1"]  # positions of the 1s
        options = [s[ones[i]:ones[i + k - 1] + 1] for i in range(len(ones) - k + 1)]  # the 1s number i..i+k-1
        return min(options, key=lambda t: (len(t), t), default="")  # shorter first, then smaller
