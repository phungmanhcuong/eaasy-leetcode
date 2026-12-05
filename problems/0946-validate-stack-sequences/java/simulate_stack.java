class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Deque<Integer> stack = new ArrayDeque<>();
        int next = 0; // index of the next value that has to be popped
        for (int value : pushed) {
            stack.push(value);
            while (!stack.isEmpty() && stack.peek() == popped[next]) {
                stack.pop(); // it has to leave now: later pushes would bury it
                next++;
            }
        }
        return stack.isEmpty();
    }
}
