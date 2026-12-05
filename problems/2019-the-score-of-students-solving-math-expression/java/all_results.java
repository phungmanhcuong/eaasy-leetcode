class Solution {
    public int scoreOfStudents(String s, int[] answers) {
        int k = s.length() / 2 + 1; // numbers are single digits
        int correct = 0;
        int term = s.charAt(0) - '0';
        for (int i = 1; i < s.length(); i += 2) { // multiplication before addition
            int d = s.charAt(i + 1) - '0';
            if (s.charAt(i) == '*') {
                term *= d;
            } else {
                correct += term;
                term = d;
            }
        }
        correct += term;
        List<Set<Integer>>[] can = new List[k]; // can[i].get(j): results for numbers i..j, any bracketing
        for (int i = 0; i < k; i++) {
            can[i] = new ArrayList<>();
            for (int j = 0; j < k; j++) {
                can[i].add(new HashSet<>());
            }
            can[i].get(i).add(s.charAt(2 * i) - '0');
        }
        for (int len = 2; len <= k; len++) {
            for (int i = 0; i + len - 1 < k; i++) {
                int j = i + len - 1;
                Set<Integer> out = can[i].get(j);
                for (int m = i; m < j; m++) { // the last operator applied sits after number m
                    char op = s.charAt(2 * m + 1);
                    for (int a : can[i].get(m)) {
                        for (int b : can[m + 1].get(j)) {
                            int v = op == '+' ? a + b : a * b;
                            if (v <= 1000) { // answers are at most 1000, and values only grow
                                out.add(v);
                            }
                        }
                    }
                }
            }
        }
        Set<Integer> wrongButPossible = can[0].get(k - 1);
        int points = 0;
        for (int ans : answers) {
            if (ans == correct) {
                points += 5;
            } else if (wrongButPossible.contains(ans)) {
                points += 2;
            }
        }
        return points;
    }
}
