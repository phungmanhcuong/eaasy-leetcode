class Solution {
    public int earliestFullBloom(int[] plantTime, int[] growTime) {
        int n = plantTime.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> growTime[b] - growTime[a]); // slowest growers first
        int planted = 0; // the day planting of the current seed is finished
        int bloom = 0;
        for (int i : order) {
            planted += plantTime[i];
            bloom = Math.max(bloom, planted + growTime[i]);
        }
        return bloom;
    }
}
