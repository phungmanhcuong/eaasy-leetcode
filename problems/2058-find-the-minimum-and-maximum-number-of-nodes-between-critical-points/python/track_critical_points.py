class Solution:
    def nodesBetweenCriticalPoints(self, head: Optional[ListNode]) -> List[int]:
        first = last = -1
        min_gap = inf
        prev, cur, pos = head.val, head.next, 1
        while cur and cur.next:
            nxt = cur.next.val
            if (cur.val > prev and cur.val > nxt) or (cur.val < prev and cur.val < nxt):
                if first == -1:
                    first = pos
                else:
                    min_gap = min(min_gap, pos - last)  # only neighbours can be closest
                last = pos
            prev, cur, pos = cur.val, cur.next, pos + 1
        if first == last:
            return [-1, -1]  # fewer than two critical points
        return [min_gap, last - first]
