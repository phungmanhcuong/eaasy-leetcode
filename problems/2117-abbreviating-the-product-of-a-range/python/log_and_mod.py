class Solution:
    def abbreviateProduct(self, left: int, right: int) -> str:
        from math import log10

        twos = fives = 0
        for i in range(left, right + 1):
            x = i
            while x % 2 == 0:
                x //= 2
                twos += 1
            x = i
            while x % 5 == 0:
                x //= 5
                fives += 1
        zeros = min(twos, fives)  # each 2 with a 5 makes one trailing zero
        drop2 = drop5 = zeros
        exact, big, last, log_sum = 1, False, 1, 0.0
        for i in range(left, right + 1):
            log_sum += log10(i)  # log10 of the full product
            x = i
            while drop2 and x % 2 == 0:
                x //= 2
                drop2 -= 1
            while drop5 and x % 5 == 0:
                x //= 5
                drop5 -= 1
            last = last * x % 100_000  # the product without trailing zeros, mod 100000
            if not big:
                exact *= x
                big = exact >= 10**10  # more than 10 digits: switch to the short form
        if not big:
            return f"{exact}e{zeros}"
        first = int(10 ** (log_sum - int(log_sum) + 4))  # the leading digits only depend on the fraction
        return f"{first}...{last:05d}e{zeros}"
