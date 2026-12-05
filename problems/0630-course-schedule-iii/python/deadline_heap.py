class Solution:
    def scheduleCourse(self, courses: List[List[int]]) -> int:
        taken = []  # durations of the courses taken, as a max-heap (negated)
        time = 0  # total duration of the courses taken
        for duration, last_day in sorted(courses, key=lambda c: c[1]):  # earliest deadline first
            time += duration
            heappush(taken, -duration)
            if time > last_day:
                time += heappop(taken)  # over the deadline: give up the longest course (possibly this one)
        return len(taken)
