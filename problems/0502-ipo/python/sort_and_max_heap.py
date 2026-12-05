class Solution:
    def findMaximizedCapital(self, k: int, w: int, profits: List[int], capital: List[int]) -> int:
        projects = sorted(zip(capital, profits))  # by increasing required capital
        affordable = []  # profits of the projects within reach, as a max-heap (negated)
        nxt = 0  # first project (in sorted order) that is not affordable yet
        for _ in range(k):
            while nxt < len(projects) and projects[nxt][0] <= w:
                heappush(affordable, -projects[nxt][1])  # unlocked by the current capital
                nxt += 1
            if not affordable:
                break  # nothing can be started, now or later
            w -= heappop(affordable)  # do the most profitable project that is within reach
        return w
