class Solution:
    def maximumRobots(self, chargeTimes: List[int], runningCosts: List[int], budget: int) -> int:
        max_q = deque()  # indexes with decreasing charge times
        total = left = best = 0
        for right, charge in enumerate(chargeTimes):
            while max_q and chargeTimes[max_q[-1]] <= charge:
                max_q.pop()  # smaller charge times can never be the window's max again
            max_q.append(right)
            total += runningCosts[right]
            while max_q and chargeTimes[max_q[0]] + (right - left + 1) * total > budget:
                total -= runningCosts[left]
                if max_q[0] == left:
                    max_q.popleft()
                left += 1  # too expensive: drop the leftmost robot
            best = max(best, right - left + 1)
        return best
