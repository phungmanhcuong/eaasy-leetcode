class Solution:
    BELOW_20 = ["", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven",
                "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"]
    TENS = ["", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"]

    def numberToWords(self, num: int) -> str:
        def words(n: int) -> List[str]:
            if n == 0:
                return []
            if n < 20:
                return [self.BELOW_20[n]]
            if n < 100:
                return [self.TENS[n // 10]] + words(n % 10)
            if n < 1000:
                return [self.BELOW_20[n // 100], "Hundred"] + words(n % 100)
            for value, name in ((10**9, "Billion"), (10**6, "Million"), (10**3, "Thousand")):
                if n >= value:
                    return words(n // value) + [name] + words(n % value)
            return []

        return " ".join(words(num)) or "Zero"
