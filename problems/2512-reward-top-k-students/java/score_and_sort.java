class Solution {
    public List<Integer> topStudents(String[] positive_feedback, String[] negative_feedback, String[] report,
                                     int[] student_id, int k) {
        Set<String> good = new HashSet<>(Arrays.asList(positive_feedback));
        Set<String> bad = new HashSet<>(Arrays.asList(negative_feedback));
        int n = report.length;
        int[][] scored = new int[n][2]; // {points, id}
        for (int i = 0; i < n; i++) {
            int points = 0;
            for (String w : report[i].split(" ")) {
                if (good.contains(w)) {
                    points += 3;
                } else if (bad.contains(w)) {
                    points -= 1;
                }
            }
            scored[i] = new int[] {points, student_id[i]};
        }
        Arrays.sort(scored, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]); // most points, then smaller id
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            res.add(scored[i][1]);
        }
        return res;
    }
}
