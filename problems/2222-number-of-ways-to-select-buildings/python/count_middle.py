class Solution:
    def numberOfWays(self, s: str) -> int:
        total0 = s.count("0")
        total1 = len(s) - total0
        seen0 = seen1 = ways = 0
        for c in s:
            if c == "0":
                ways += seen1 * (total1 - seen1)  # the middle of 1-0-1
                seen0 += 1
            else:
                ways += seen0 * (total0 - seen0)  # the middle of 0-1-0
                seen1 += 1
        return ways
