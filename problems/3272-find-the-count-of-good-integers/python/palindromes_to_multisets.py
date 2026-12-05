class Solution:
    def countGoodIntegers(self, n: int, k: int) -> int:
        fact = [1] * (n + 1)
        for i in range(1, n + 1):
            fact[i] = fact[i - 1] * i
        half = (n + 1) // 2
        multisets = set()
        for h in range(10 ** (half - 1), 10 ** half):  # the first half has no leading zero
            left = str(h)
            p = left + left[:n // 2][::-1]  # the full palindrome
            if int(p) % k == 0:
                multisets.add("".join(sorted(p)))  # only the digits matter
        total = 0
        for m in multisets:
            count = Counter(m)
            arrangements = fact[n]
            for c in count.values():
                arrangements //= fact[c]
            if count["0"]:  # take away arrangements that start with 0
                zero_first = fact[n - 1] // fact[count["0"] - 1]
                for dgt, c in count.items():
                    if dgt != "0":
                        zero_first //= fact[c]
                arrangements -= zero_first
            total += arrangements
        return total
