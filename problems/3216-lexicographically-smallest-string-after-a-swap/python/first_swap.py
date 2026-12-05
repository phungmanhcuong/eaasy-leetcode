class Solution:
    def getSmallestString(self, s: str) -> str:
        a = list(s)
        for i in range(len(a) - 1):
            if (int(a[i]) - int(a[i + 1])) % 2 == 0 and a[i] > a[i + 1]:  # same parity, and it helps
                a[i], a[i + 1] = a[i + 1], a[i]
                break  # only one swap is allowed
        return "".join(a)
