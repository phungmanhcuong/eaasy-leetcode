class Solution:
    def minimizeStringValue(self, s: str) -> str:
        count = Counter(c for c in s if c != "?")
        heap = [(count[c], c) for c in "abcdefghijklmnopqrstuvwxyz"]  # (times used, letter)
        heapq.heapify(heap)
        chosen = []
        for _ in range(s.count("?")):
            used, c = heapq.heappop(heap)  # the least used letter
            chosen.append(c)
            heapq.heappush(heap, (used + 1, c))
        fill = iter(sorted(chosen))  # same letters, smallest string
        return "".join(next(fill) if c == "?" else c for c in s)
