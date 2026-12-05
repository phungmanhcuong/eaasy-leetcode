class Solution {
    public boolean isPalindrome(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            values.add(node.val);
        }
        for (int lo = 0, hi = values.size() - 1; lo < hi; lo++, hi--) {
            if (!values.get(lo).equals(values.get(hi))) { // equals: Integer objects, not ints
                return false;
            }
        }
        return true;
    }
}
