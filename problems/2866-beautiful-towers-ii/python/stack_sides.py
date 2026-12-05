class Solution:
    def maximumSumOfHeights(self, maxHeights: List[int]) -> int:
        h = maxHeights
        n = len(h)

        def best_rising(order):
            """total[i]: best sum of towers from the start of `order` up to i, with tower i at full height."""
            total = [0] * n
            stack = []
            prev_end = order[0] - (order[1] - order[0] if n > 1 else 1)  # the index just before the start
            for i in order:
                while stack and h[stack[-1]] >= h[i]:
                    stack.pop()  # these get cut down to h[i]
                j = stack[-1] if stack else prev_end  # the last smaller limit
                total[i] = (total[j] if stack else 0) + h[i] * abs(i - j)
                stack.append(i)
            return total

        left = best_rising(list(range(n)))
        right = best_rising(list(range(n - 1, -1, -1)))
        return max(left[i] + right[i] - h[i] for i in range(n))  # the peak was counted twice
