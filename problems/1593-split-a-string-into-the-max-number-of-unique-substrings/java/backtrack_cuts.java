class Solution {
    private final Set<String> used = new HashSet<>();
    private int best = 0;

    public int maxUniqueSplit(String s) {
        cut(s, 0);
        return best;
    }

    private void cut(String s, int start) {
        if (used.size() + (s.length() - start) <= best) {
            return; // even one piece per remaining letter cannot beat the best
        }
        if (start == s.length()) {
            best = used.size();
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            String piece = s.substring(start, end);
            if (used.add(piece)) { // only pieces not used yet
                cut(s, end);
                used.remove(piece); // undo, try a longer piece
            }
        }
    }
}
