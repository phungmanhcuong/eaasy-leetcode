class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        for (int b : bulbs) {
            on[b] = !on[b];
        }
        List<Integer> res = new ArrayList<>();
        for (int b = 1; b <= 100; b++) {
            if (on[b]) {
                res.add(b);
            }
        }
        return res;
    }
}
