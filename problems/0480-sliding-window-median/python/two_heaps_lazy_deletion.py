class Solution:
    def medianSlidingWindow(self, nums: List[int], k: int) -> List[float]:
        small = []  # lower half as a max-heap (values negated)
        large = []  # upper half as a min-heap
        delayed = defaultdict(int)  # value -> copies still to be removed
        size = [0, 0]  # elements of small / large that are really in the window

        def prune(heap: list, sign: int) -> None:
            """Removes outdated elements from the top, so that the top is always a real element of the window."""
            while heap and delayed[sign * heap[0]] > 0:
                delayed[sign * heap[0]] -= 1
                heappop(heap)

        def balance() -> None:
            """Keeps size[0] == size[1] or size[0] == size[1] + 1."""
            if size[0] > size[1] + 1:
                heappush(large, -heappop(small))
                size[0] -= 1
                size[1] += 1
                prune(small, -1)
            elif size[0] < size[1]:
                heappush(small, -heappop(large))
                size[0] += 1
                size[1] -= 1
                prune(large, 1)

        res = []
        for i, x in enumerate(nums):
            if not small or x <= -small[0]:
                heappush(small, -x)
                size[0] += 1
            else:
                heappush(large, x)
                size[1] += 1
            balance()
            if i >= k:
                old = nums[i - k]
                delayed[old] += 1  # do not search the heap: remember the removal
                if old <= -small[0]:
                    size[0] -= 1
                    if old == -small[0]:
                        prune(small, -1)
                else:
                    size[1] -= 1
                    if old == large[0]:
                        prune(large, 1)
                balance()
            if i >= k - 1:
                res.append(float(-small[0]) if k % 2 else (-small[0] + large[0]) / 2)
        return res
