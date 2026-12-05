class Solution:
    def daysBetweenDates(self, date1: str, date2: str) -> int:
        def is_leap(y: int) -> bool:
            return y % 4 == 0 and (y % 100 != 0 or y % 400 == 0)

        def days(date: str) -> int:
            """Days from 1 January 1971 to the date."""
            y, m, d = map(int, date.split("-"))
            month_days = [31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]
            total = d - 1 + sum(366 if is_leap(year) else 365 for year in range(1971, y))
            total += sum(month_days[: m - 1]) + (1 if m > 2 and is_leap(y) else 0)
            return total

        return abs(days(date1) - days(date2))
