class Solution {
    public String finalString(String s) {
        Deque<Character> dq = new ArrayDeque<>();
        boolean reversed = false;
        for (char c : s.toCharArray()) {
            if (c == 'i') {
                reversed = !reversed; // no real reversal, just a flag
            } else if (reversed) {
                dq.addFirst(c); // while reversed, the "end" is the front
            } else {
                dq.addLast(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Character> it = reversed ? dq.descendingIterator() : dq.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }
}
