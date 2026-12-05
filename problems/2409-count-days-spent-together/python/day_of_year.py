class Solution:
    def countDaysTogether(self, arriveAlice: str, leaveAlice: str, arriveBob: str, leaveBob: str) -> int:
        days = [31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]

        def day(date: str) -> int:
            month, d = int(date[:2]), int(date[3:])
            return sum(days[: month - 1]) + d

        start = max(day(arriveAlice), day(arriveBob))  # both are there from the later arrival
        end = min(day(leaveAlice), day(leaveBob))  # until the earlier departure
        return max(0, end - start + 1)
