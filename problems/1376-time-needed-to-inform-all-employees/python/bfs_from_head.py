class Solution:
    def numOfMinutes(self, n: int, headID: int, manager: List[int], informTime: List[int]) -> int:
        reports = defaultdict(list)
        for employee, boss in enumerate(manager):
            if boss != -1:
                reports[boss].append(employee)
        best = 0
        stack = [(headID, 0)]  # (employee, minute the news reaches them)
        while stack:
            person, minute = stack.pop()
            best = max(best, minute)
            for r in reports[person]:
                stack.append((r, minute + informTime[person]))  # the manager needs informTime minutes
        return best
