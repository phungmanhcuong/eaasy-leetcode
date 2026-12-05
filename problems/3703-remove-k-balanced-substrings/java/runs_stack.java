class Solution {
    public String removeSubstring(String s, int k) {
        List<int[]> runs = new ArrayList<>(); // {character, count}
        for (char c : s.toCharArray()) {
            if (!runs.isEmpty() && runs.get(runs.size() - 1)[0] == c) {
                runs.get(runs.size() - 1)[1]++;
            } else {
                runs.add(new int[] {c, 1});
            }
            int t = runs.size() - 1;
            if (c == ')' && runs.get(t)[1] == k && t > 0 && runs.get(t - 1)[0] == '(' && runs.get(t - 1)[1] >= k) {
                runs.remove(t); // remove k '(' followed by k ')'
                int[] open = runs.get(t - 1);
                open[1] -= k;
                if (open[1] == 0) {
                    runs.remove(t - 1);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int[] run : runs) {
            for (int i = 0; i < run[1]; i++) {
                sb.append((char) run[0]);
            }
        }
        return sb.toString();
    }
}
