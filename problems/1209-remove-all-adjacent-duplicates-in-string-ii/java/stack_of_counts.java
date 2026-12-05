class Solution {
    public String removeDuplicates(String s, int k) {
        StringBuilder letters = new StringBuilder(); // the surviving text
        Deque<Integer> runs = new ArrayDeque<>(); // length of each run of equal letters in it
        for (char c : s.toCharArray()) {
            int last = letters.length() - 1;
            if (last >= 0 && letters.charAt(last) == c) {
                int run = runs.pop() + 1;
                if (run == k) {
                    letters.setLength(letters.length() - (k - 1)); // the whole group disappears
                } else {
                    runs.push(run);
                    letters.append(c);
                }
            } else {
                runs.push(1);
                letters.append(c);
            }
        }
        return letters.toString();
    }
}
