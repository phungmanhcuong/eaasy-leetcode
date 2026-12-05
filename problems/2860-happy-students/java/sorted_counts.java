class Solution {
    public int countWays(List<Integer> nums) {
        List<Integer> a = new ArrayList<>(nums);
        Collections.sort(a);
        int n = a.size();
        int ways = 0;
        for (int k = 0; k <= n; k++) { // choose the k smallest
            boolean chosenHappy = k == 0 || a.get(k - 1) < k; // everyone chosen needs fewer than k
            boolean othersHappy = k == n || a.get(k) > k; // everyone left out needs more than k
            if (chosenHappy && othersHappy) {
                ways++;
            }
        }
        return ways;
    }
}
