class Solution:
    def dayOfTheWeek(self, day: int, month: int, year: int) -> str:
        def is_leap(y: int) -> bool:
            return y % 4 == 0 and (y % 100 != 0 or y % 400 == 0)

        names = ["Friday", "Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday"]
        month_days = [31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31]
        # days elapsed since 1 January 1971, which was a Friday
        days = sum(366 if is_leap(y) else 365 for y in range(1971, year))
        days += sum(month_days[: month - 1]) + (1 if month > 2 and is_leap(year) else 0)
        days += day - 1
        return names[days % 7]
