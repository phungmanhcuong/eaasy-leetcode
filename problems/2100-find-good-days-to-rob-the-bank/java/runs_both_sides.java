class Solution {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        int n = security.length;
        int[] down = new int[n]; // days in a row before i where the count did not go up
        int[] up = new int[n]; // days in a row after i where the count did not go down
        for (int i = 1; i < n; i++) {
            down[i] = security[i] <= security[i - 1] ? down[i - 1] + 1 : 0;
        }
        for (int i = n - 2; i >= 0; i--) {
            up[i] = security[i] <= security[i + 1] ? up[i + 1] + 1 : 0;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (down[i] >= time && up[i] >= time) {
                res.add(i);
            }
        }
        return res;
    }
}
