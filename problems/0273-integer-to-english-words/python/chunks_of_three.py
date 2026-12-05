class Solution:
    BELOW_20 = ["", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven",
                "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"]
    TENS = ["", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"]
    UNITS = ["", "Thousand", "Million", "Billion"]

    def numberToWords(self, num: int) -> str:
        if num == 0:
            return "Zero"
        groups = []  # lowest group first
        unit = 0
        while num > 0:
            num, chunk = divmod(num, 1000)
            if chunk:  # an empty group ("000") contributes nothing, not even its unit word
                words = self.three_digits(chunk)
                if self.UNITS[unit]:
                    words.append(self.UNITS[unit])
                groups.append(" ".join(words))
            unit += 1
        return " ".join(reversed(groups))

    def three_digits(self, n: int) -> List[str]:
        """Words for 1..999."""
        words = []
        if n >= 100:
            words += [self.BELOW_20[n // 100], "Hundred"]
            n %= 100
        if n >= 20:
            words.append(self.TENS[n // 10])
            n %= 10
        if n > 0:
            words.append(self.BELOW_20[n])  # 1..19 in one word
        return words
