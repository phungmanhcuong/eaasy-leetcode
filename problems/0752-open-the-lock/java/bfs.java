class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> blocked = new HashSet<>(Arrays.asList(deadends)); // deadends, and later every visited state
        if (blocked.contains("0000")) {
            return -1;
        }
        Deque<String> queue = new ArrayDeque<>();
        queue.add("0000");
        blocked.add("0000");
        for (int turns = 0; !queue.isEmpty(); turns++) {
            for (int i = queue.size(); i > 0; i--) {
                String cur = queue.poll();
                if (cur.equals(target)) {
                    return turns;
                }
                char[] wheels = cur.toCharArray();
                for (int w = 0; w < 4; w++) {
                    char saved = wheels[w];
                    for (int step = -1; step <= 1; step += 2) {
                        wheels[w] = (char) ('0' + (saved - '0' + step + 10) % 10); // 9 -> 0 and 0 -> 9 wrap
                        String next = new String(wheels);
                        if (blocked.add(next)) { // not a deadend and not seen before
                            queue.add(next);
                        }
                    }
                    wheels[w] = saved;
                }
            }
        }
        return -1;
    }
}
