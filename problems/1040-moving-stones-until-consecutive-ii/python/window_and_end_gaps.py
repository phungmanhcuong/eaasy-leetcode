class Solution:
    def numMovesStonesII(self, stones: List[int]) -> List[int]:
        s = sorted(stones)
        n = len(s)
        # maximum: the first move jumps over one outer gap, which is lost; all other free cells are used one by one
        most = max(s[-1] - s[1] - (n - 2), s[-2] - s[0] - (n - 2))
        # minimum: slide a window of n consecutive positions and count the stones already inside
        fewest = n
        left = 0
        for right in range(n):
            while s[right] - s[left] + 1 > n:
                left += 1
            inside = right - left + 1
            if inside == n - 1 and s[right] - s[left] + 1 == n - 1:
                # n - 1 stones already consecutive and the last one outside: it cannot simply be placed next
                # to them (it would still be an endpoint), so two moves are needed
                fewest = min(fewest, 2)
            else:
                fewest = min(fewest, n - inside)
        return [fewest, most]
