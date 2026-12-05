class Solution {
    public String decodeString(String s) {
        Deque<StringBuilder> texts = new ArrayDeque<>(); // the text built before each open bracket
        Deque<Integer> counts = new ArrayDeque<>(); // the repeat count of each open bracket
        StringBuilder cur = new StringBuilder(); // text of the current level
        int num = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                texts.push(cur); // set the outer text aside and start the inner one
                counts.push(num);
                cur = new StringBuilder();
                num = 0;
            } else if (c == ']') {
                StringBuilder outer = texts.pop();
                int times = counts.pop();
                for (int i = 0; i < times; i++) {
                    outer.append(cur);
                }
                cur = outer; // continue the outer level with the repeated text appended
            } else {
                cur.append(c);
            }
        }
        return cur.toString();
    }
}
