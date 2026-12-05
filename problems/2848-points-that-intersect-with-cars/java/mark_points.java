class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
        boolean[] covered = new boolean[102];
        for (List<Integer> car : nums) {
            for (int p = car.get(0); p <= car.get(1); p++) {
                covered[p] = true;
            }
        }
        int count = 0;
        for (boolean c : covered) {
            if (c) {
                count++;
            }
        }
        return count;
    }
}
