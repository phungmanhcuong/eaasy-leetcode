class Solution {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        int m = req_skills.length;
        Map<String, Integer> bit = new HashMap<>();
        for (int i = 0; i < m; i++) {
            bit.put(req_skills[i], i);
        }
        // team[mask]: a smallest team (as a bit mask of people, at most 60) covering exactly the skills in mask
        long[] team = new long[1 << m];
        boolean[] reachable = new boolean[1 << m];
        reachable[0] = true;
        for (int p = 0; p < people.size(); p++) {
            int skills = 0;
            for (String s : people.get(p)) {
                skills |= 1 << bit.get(s);
            }
            if (skills == 0) {
                continue;
            }
            for (int mask = 0; mask < (1 << m); mask++) {
                if (!reachable[mask]) {
                    continue;
                }
                int next = mask | skills;
                if (!reachable[next] || Long.bitCount(team[next]) > Long.bitCount(team[mask]) + 1) {
                    reachable[next] = true;
                    team[next] = team[mask] | (1L << p);
                }
            }
        }
        long best = team[(1 << m) - 1];
        int[] res = new int[Long.bitCount(best)];
        int idx = 0;
        for (int p = 0; p < people.size(); p++) {
            if ((best >> p & 1) == 1) {
                res[idx++] = p;
            }
        }
        return res;
    }
}
