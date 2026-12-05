class Solution:
    def nextBeautifulNumber(self, n: int) -> int:
        x = n + 1
        while True:
            count = Counter(str(x))
            if all(int(d) == c for d, c in count.items()):  # every digit d appears exactly d times
                return x
            x += 1
