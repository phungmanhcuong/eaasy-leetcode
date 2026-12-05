class Solution:
    def scheduleCourse(self, courses: List[List[int]]) -> int:
        n = len(courses)
        least = [0] + [inf] * n  # least[j]: smallest total time to complete j of the courses seen so far
        for duration, last_day in sorted(courses, key=lambda c: c[1]):
            for j in range(n, 0, -1):  # downwards: each course is used at most once
                if least[j - 1] + duration <= last_day:  # taking it last keeps its deadline
                    least[j] = min(least[j], least[j - 1] + duration)
        return max(j for j in range(n + 1) if least[j] < inf)
