class Solution {
    public long calculateScore(String s) {
        List<Deque<Integer>> open = new ArrayList<>(); // unmarked indexes for each letter
        for (int c = 0; c < 26; c++) {
            open.add(new ArrayDeque<>());
        }
        long score = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            Deque<Integer> mirror = open.get(25 - c); // 'a' <-> 'z', 'b' <-> 'y', ...
            if (!mirror.isEmpty()) {
                score += i - mirror.pop(); // the closest one to the left
            } else {
                open.get(c).push(i);
            }
        }
        return score;
    }
}
