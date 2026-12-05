class Solution:
    def checkRecord(self, s: str) -> bool:
        absences = 0
        late_run = 0  # consecutive late days ending at the current day
        for c in s:
            if c == "L":
                late_run += 1
                if late_run >= 3:
                    return False
            else:
                late_run = 0
                if c == "A":
                    absences += 1
                    if absences >= 2:
                        return False
        return True
