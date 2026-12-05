class Solution {
    public int mctFromLeafValues(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>(); // remaining leaves to the left, strictly decreasing
        stack.push(Integer.MAX_VALUE); // sentinel: a wall on the left
        int cost = 0;
        for (int x : arr) {
            while (stack.peek() <= x) {
                int small = stack.pop(); // a local minimum: pair it with its smaller neighbour and drop it
                cost += small * Math.min(stack.peek(), x);
            }
            stack.push(x);
        }
        while (stack.size() > 2) {
            cost += stack.pop() * stack.peek(); // what is left is decreasing: combine from the right
        }
        return cost;
    }
}
