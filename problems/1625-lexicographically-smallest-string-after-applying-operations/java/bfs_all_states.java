class Solution {
    public String findLexSmallestString(String s, int a, int b) {
        Set<String> seen = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();
        seen.add(s);
        queue.add(s);
        String best = s;
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            if (cur.compareTo(best) < 0) {
                best = cur;
            }
            char[] added = cur.toCharArray(); // operation 1: add a to every odd position
            for (int i = 1; i < added.length; i += 2) {
                added[i] = (char) ('0' + (added[i] - '0' + a) % 10);
            }
            String rotated = cur.substring(cur.length() - b) + cur.substring(0, cur.length() - b); // operation 2
            for (String next : new String[] {new String(added), rotated}) {
                if (seen.add(next)) {
                    queue.add(next);
                }
            }
        }
        return best;
    }
}
