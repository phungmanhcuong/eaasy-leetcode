class Solution:
    def findEvenNumbers(self, digits: List[int]) -> List[int]:
        have = Counter(digits)
        res = []
        for x in range(100, 1000, 2):  # only even 3-digit numbers
            need = Counter(int(c) for c in str(x))
            if all(have[d] >= c for d, c in need.items()):
                res.append(x)
        return res
