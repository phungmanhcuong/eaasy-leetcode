class Solution:
    def numberOfRounds(self, loginTime: str, logoutTime: str) -> int:
        def minutes(t: str) -> int:
            return int(t[:2]) * 60 + int(t[3:])

        start, end = minutes(loginTime), minutes(logoutTime)
        if end < start:
            end += 24 * 60  # played past midnight
        first_start = -(-start // 15)  # the first round that starts after logging in (round up)
        last_end = end // 15  # the last round boundary before logging out (round down)
        return max(0, last_end - first_start)
