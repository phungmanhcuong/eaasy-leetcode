class Solution:
    def findIntegers(self, n: int) -> int:
        fib = [1, 2]  # fib[k]: binary strings of length k without two consecutive ones
        for _ in range(30):
            fib.append(fib[-1] + fib[-2])
        count = 0
        prev_one = False  # was the previous (higher) bit of n a 1?
        for bit in range(30, -1, -1):
            if n >> bit & 1:
                # put a 0 here instead: the number is then smaller than n whatever follows
                count += fib[bit]
                if prev_one:
                    return count  # n itself has "11": no number sharing this prefix is valid
                prev_one = True
            else:
                prev_one = False
        return count + 1  # n itself is valid
