class Solution:
    def findGoodIntegers(self, n: int) -> List[int]:
        count = Counter()
        a = 1
        while a ** 3 <= n:
            b = a
            while a ** 3 + b ** 3 <= n:
                count[a ** 3 + b ** 3] += 1
                b += 1
            a += 1
        return sorted(x for x, c in count.items() if c >= 2)  # two or more ways
