class Solution:
    def haveConflict(self, event1: List[str], event2: List[str]) -> bool:
        # "HH:MM" strings compare in time order; touching end points count as a conflict
        return event1[0] <= event2[1] and event2[0] <= event1[1]
