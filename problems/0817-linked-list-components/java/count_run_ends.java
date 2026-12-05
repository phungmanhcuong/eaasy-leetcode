class Solution {
    public int numComponents(ListNode head, int[] nums) {
        Set<Integer> chosen = new HashSet<>();
        for (int x : nums) {
            chosen.add(x);
        }
        int components = 0;
        for (ListNode node = head; node != null; node = node.next) {
            // the last node of a run: it is chosen and the next one (if any) is not
            if (chosen.contains(node.val) && (node.next == null || !chosen.contains(node.next.val))) {
                components++;
            }
        }
        return components;
    }
}
