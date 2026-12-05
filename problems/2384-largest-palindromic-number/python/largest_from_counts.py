class Solution:
    def largestPalindromic(self, num: str) -> str:
        count = Counter(num)
        half = ""
        for d in "9876543210":
            if d == "0" and not half:
                break  # zeros cannot lead the number
            half += d * (count[d] // 2)  # pairs go on both sides, biggest first
            count[d] %= 2
        middle = next((d for d in "9876543210" if count[d] > 0), "")  # the biggest leftover digit
        return (half + middle + half[::-1]) or "0"
