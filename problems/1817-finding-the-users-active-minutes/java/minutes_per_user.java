class Solution {
    public int[] findingUsersActiveMinutes(int[][] logs, int k) {
        Map<Integer, Set<Integer>> minutes = new HashMap<>(); // user -> distinct minutes they were active
        for (int[] log : logs) {
            minutes.computeIfAbsent(log[0], u -> new HashSet<>()).add(log[1]);
        }
        int[] res = new int[k];
        for (Set<Integer> m : minutes.values()) {
            res[m.size() - 1]++; // res[j] counts users with j + 1 active minutes
        }
        return res;
    }
}
