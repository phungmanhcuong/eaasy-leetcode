class Solution:
    def reformatDate(self, date: str) -> str:
        day, month, year = date.split()
        months = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"]
        return f"{year}-{months.index(month) + 1:02d}-{int(day[:-2]):02d}"  # day[:-2] drops "st", "th", ...
