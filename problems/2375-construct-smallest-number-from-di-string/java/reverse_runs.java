class Solution {
    public String smallestNumber(String pattern) {
        StringBuilder res = new StringBuilder();
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i <= pattern.length(); i++) {
            stack.push(i + 1); // the next smallest number
            if (i == pattern.length() || pattern.charAt(i) == 'I') {
                while (!stack.isEmpty()) {
                    res.append(stack.pop()); // a run of D's comes out reversed
                }
            }
        }
        return res.toString();
    }
}
