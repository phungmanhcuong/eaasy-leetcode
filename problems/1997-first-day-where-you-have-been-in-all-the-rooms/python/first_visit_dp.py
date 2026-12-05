class Solution:
    def firstDayBeenInAllRooms(self, nextVisit: List[int]) -> int:
        mod = 1_000_000_007
        day = [0] * len(nextVisit)  # day[i]: the first day you stand in room i
        for i in range(len(nextVisit) - 1):
            # the first visit sends you back to nextVisit[i]; climbing back to i takes day[i] - day[nextVisit[i]]
            # days; the second visit moves you on to i + 1
            day[i + 1] = (2 * day[i] - day[nextVisit[i]] + 2) % mod
        return day[-1]
