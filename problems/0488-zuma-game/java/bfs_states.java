class Solution {
    public int findMinStep(String board, String hand) {
        char[] h = hand.toCharArray();
        Arrays.sort(h); // the order of the hand does not matter: sort it so equal hands look equal
        String start = new String(h);
        Deque<String[]> queue = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();
        queue.add(new String[] {board, start});
        seen.add(board + "#" + start);
        int steps = 0;
        while (!queue.isEmpty()) {
            steps++;
            for (int size = queue.size(); size > 0; size--) {
                String[] state = queue.poll();
                String b = state[0];
                String hd = state[1];
                for (int j = 0; j < hd.length(); j++) {
                    if (j > 0 && hd.charAt(j) == hd.charAt(j - 1)) {
                        continue; // the same colour was already tried from this hand
                    }
                    char ball = hd.charAt(j);
                    String restHand = hd.substring(0, j) + hd.substring(j + 1);
                    for (int i = 0; i <= b.length(); i++) {
                        if (i > 0 && b.charAt(i - 1) == ball) {
                            continue; // inserting after an equal ball gives the same board as inserting before it
                        }
                        boolean joins = i < b.length() && b.charAt(i) == ball; // next to a ball of its colour
                        boolean splits = i > 0 && i < b.length() && b.charAt(i - 1) == b.charAt(i)
                                && b.charAt(i) != ball; // between two equal balls of another colour
                        if (!joins && !splits) {
                            continue;
                        }
                        String next = collapse(b.substring(0, i) + ball + b.substring(i));
                        if (next.isEmpty()) {
                            return steps;
                        }
                        if (seen.add(next + "#" + restHand)) {
                            queue.add(new String[] {next, restHand});
                        }
                    }
                }
            }
        }
        return -1;
    }

    /** Removes groups of three or more equal balls until none is left. */
    private String collapse(String s) {
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i < s.length(); ) {
                int j = i;
                while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                    j++;
                }
                if (j - i >= 3) {
                    s = s.substring(0, i) + s.substring(j);
                    changed = true;
                    break; // start again: the two sides may now form a new group
                }
                i = j;
            }
        }
        return s;
    }
}
