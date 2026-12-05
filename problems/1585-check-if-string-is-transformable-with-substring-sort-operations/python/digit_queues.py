class Solution:
    def isTransformable(self, s: str, t: str) -> bool:
        where = [deque() for _ in range(10)]  # unused positions of each digit in s, left to right
        for i, ch in enumerate(s):
            where[int(ch)].append(i)
        for ch in t:
            d = int(ch)
            if not where[d]:
                return False  # s does not have this digit (any more)
            pos = where[d][0]
            if any(where[small] and where[small][0] < pos for small in range(d)):
                return False  # a smaller digit is in front of it: sorting can never move d past it
            where[d].popleft()
        return True
