class Solution:
    def maximumSwap(self, num: int) -> int:
        digits = list(str(num))
        last = {d: i for i, d in enumerate(digits)}  # rightmost position of each digit
        for i, d in enumerate(digits):
            for bigger in "987654321":  # the largest digit that can improve this position
                if bigger <= d:
                    break
                if last.get(bigger, -1) > i:
                    j = last[bigger]
                    digits[i], digits[j] = digits[j], digits[i]
                    return int("".join(digits))
        return num
