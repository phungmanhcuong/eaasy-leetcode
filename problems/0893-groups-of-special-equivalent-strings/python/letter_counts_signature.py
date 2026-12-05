class Solution:
    def numSpecialEquivGroups(self, words: List[str]) -> int:
        groups = set()
        for w in words:
            count = [0] * 52  # 26 counters for even positions, then 26 for odd positions
            for i, c in enumerate(w):
                count[ord(c) - ord("a") + 26 * (i % 2)] += 1
            groups.add(tuple(count))
        return len(groups)
