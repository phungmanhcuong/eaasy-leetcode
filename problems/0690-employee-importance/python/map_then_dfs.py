class Solution:
    def getImportance(self, employees: List['Employee'], id: int) -> int:
        by_id = {e.id: e for e in employees}

        def total(eid: int) -> int:
            """Importance of this employee and of everyone below."""
            e = by_id[eid]
            return e.importance + sum(total(sub) for sub in e.subordinates)

        return total(id)
