class Solution {
    public boolean isValidSerialization(String preorder) {
        Deque<String> stack = new ArrayDeque<>();
        for (String token : preorder.split(",")) {
            stack.push(token);
            // a node followed by two null children is a finished subtree: it acts like a single '#'
            while (stack.size() >= 3 && stack.peek().equals("#")) {
                String first = stack.pop();
                if (!stack.peek().equals("#")) {
                    stack.push(first);
                    break;
                }
                String second = stack.pop();
                if (stack.peek().equals("#")) { // three '#' in a row: nothing to reduce
                    stack.push(second);
                    stack.push(first);
                    break;
                }
                stack.pop(); // the node
                stack.push("#");
            }
        }
        return stack.size() == 1 && stack.peek().equals("#");
    }
}
