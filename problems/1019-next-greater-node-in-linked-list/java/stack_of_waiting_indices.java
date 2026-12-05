class Solution {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> values = new ArrayList<>();
        List<Integer> answer = new ArrayList<>();
        Deque<Integer> waiting = new ArrayDeque<>(); // positions without a larger value yet; their values decrease
        for (ListNode node = head; node != null; node = node.next) {
            while (!waiting.isEmpty() && values.get(waiting.peek()) < node.val) {
                answer.set(waiting.pop(), node.val); // this node is the first larger value after that position
            }
            waiting.push(values.size());
            values.add(node.val);
            answer.add(0); // stays 0 if nothing larger follows
        }
        int[] res = new int[answer.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = answer.get(i);
        }
        return res;
    }
}
