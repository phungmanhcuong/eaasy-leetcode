class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int n = garbage.length;
        int[] reach = new int[n]; // reach[i]: driving time from house 0 to house i
        for (int i = 1; i < n; i++) {
            reach[i] = reach[i - 1] + travel[i - 1];
        }
        int total = 0;
        int[] last = new int[128]; // the last house with each kind of garbage
        for (int i = 0; i < n; i++) {
            total += garbage[i].length(); // one minute per bag
            for (char c : garbage[i].toCharArray()) {
                last[c] = i;
            }
        }
        return total + reach[last['M']] + reach[last['P']] + reach[last['G']];
    }
}
