class Solution {
    public int minNumberOfSemesters(int n, int[][] relations, int k) {
        int[] needs = new int[n]; // needs[c]: bitmask of courses that must come before course c
        for (int[] r : relations) {
            needs[r[1] - 1] |= 1 << (r[0] - 1);
        }
        int full = (1 << n) - 1;
        int[] semesters = new int[1 << n]; // fewest semesters to have taken exactly this set
        Arrays.fill(semesters, Integer.MAX_VALUE);
        semesters[0] = 0;
        for (int taken = 0; taken < full; taken++) {
            if (semesters[taken] == Integer.MAX_VALUE) {
                continue;
            }
            int ready = 0; // courses not taken yet whose prerequisites are all done
            for (int c = 0; c < n; c++) {
                if ((taken >> c & 1) == 0 && (needs[c] & taken) == needs[c]) {
                    ready |= 1 << c;
                }
            }
            if (Integer.bitCount(ready) <= k) {
                // taking everything that is ready is always at least as good
                int next = taken | ready;
                semesters[next] = Math.min(semesters[next], semesters[taken] + 1);
                continue;
            }
            for (int pick = ready; pick > 0; pick = (pick - 1) & ready) { // every subset of the ready courses
                if (Integer.bitCount(pick) == k) { // with more than k ready, a full load is always best
                    int next = taken | pick;
                    semesters[next] = Math.min(semesters[next], semesters[taken] + 1);
                }
            }
        }
        return semesters[full];
    }
}
