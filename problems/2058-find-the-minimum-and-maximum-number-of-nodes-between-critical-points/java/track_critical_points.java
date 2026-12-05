class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int first = -1;
        int last = -1;
        int minGap = Integer.MAX_VALUE;
        int prev = head.val;
        int pos = 1;
        for (ListNode cur = head.next; cur != null && cur.next != null; cur = cur.next, pos++) {
            int next = cur.next.val;
            boolean critical = (cur.val > prev && cur.val > next) || (cur.val < prev && cur.val < next);
            if (critical) {
                if (first == -1) {
                    first = pos;
                } else {
                    minGap = Math.min(minGap, pos - last); // only neighbours can be closest
                }
                last = pos;
            }
            prev = cur.val;
        }
        if (first == last) {
            return new int[] {-1, -1}; // fewer than two critical points
        }
        return new int[] {minGap, last - first};
    }
}
