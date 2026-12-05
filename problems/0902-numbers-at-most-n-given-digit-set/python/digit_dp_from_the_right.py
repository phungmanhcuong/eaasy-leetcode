class Solution:
    def atMostNGivenDigitSet(self, digits: List[str], n: int) -> int:
        s = str(n)
        length, d = len(s), len(digits)
        # tight[i]: ways to choose the digits at positions i.. so that they do not exceed n's suffix s[i:]
        tight = [0] * length + [1]  # the empty suffix
        for i in range(length - 1, -1, -1):
            free = d ** (length - 1 - i)
            for digit in digits:
                if digit < s[i]:
                    tight[i] += free  # anything may follow
                elif digit == s[i]:
                    tight[i] += tight[i + 1]  # the rest must still stay within n's suffix
        return sum(d ** l for l in range(1, length)) + tight[0]
