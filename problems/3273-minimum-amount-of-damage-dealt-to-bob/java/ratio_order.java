class Solution {
    public long minDamage(int power, int[] damage, int[] health) {
        int n = damage.length;
        Integer[] order = new Integer[n];
        long[] time = new long[n];
        long totalDamage = 0;
        for (int i = 0; i < n; i++) {
            order[i] = i;
            time[i] = (health[i] + power - 1) / power; // seconds to kill enemy i
            totalDamage += damage[i];
        }
        // i before j when time[i] / damage[i] < time[j] / damage[j]
        Arrays.sort(order, (a, b) -> Long.compare(time[a] * damage[b], time[b] * damage[a]));
        long result = 0;
        for (int i : order) {
            result += totalDamage * time[i]; // everyone still alive hits Bob while we kill i
            totalDamage -= damage[i];
        }
        return result;
    }
}
