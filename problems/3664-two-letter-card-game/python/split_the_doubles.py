class Solution:
    def score(self, cards: List[str], x: str) -> int:
        first_x, second_x, doubles = Counter(), Counter(), 0  # "x?", "?x" by other letter; "xx"
        for a, b in cards:
            if a == x and b == x:
                doubles += 1
            elif a == x:
                first_x[b] += 1
            elif b == x:
                second_x[a] += 1

        def with_doubles(counts) -> List[int]:
            """For s = 0 .. cards: pairs when s doubles each take one card (from the most common letter)."""
            heap = [-c for c in counts.values()]
            heapq.heapify(heap)
            left = sum(counts.values())
            res = []
            for s in range(left + 1):
                top = -heap[0] if heap else 0
                res.append(s + min(left // 2, left - top))  # doubles used + pairs among the rest
                if s < sum(counts.values()):
                    c = -heapq.heappop(heap)  # a double takes one card of the most common letter
                    if c > 1:
                        heapq.heappush(heap, -(c - 1))
                    left -= 1
            return res

        left, right = with_doubles(first_x), with_doubles(second_x)
        return max(left[min(t, len(left) - 1)] + right[min(doubles - t, len(right) - 1)]
                   for t in range(doubles + 1))  # t doubles to the "x?" side, the rest to the other
