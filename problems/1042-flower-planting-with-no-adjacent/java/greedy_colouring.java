class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
        List<List<Integer>> neighbours = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            neighbours.add(new ArrayList<>());
        }
        for (int[] p : paths) {
            neighbours.get(p[0] - 1).add(p[1] - 1);
            neighbours.get(p[1] - 1).add(p[0] - 1);
        }
        int[] flower = new int[n]; // 0 = not planted yet
        for (int garden = 0; garden < n; garden++) {
            boolean[] taken = new boolean[5];
            for (int other : neighbours.get(garden)) {
                taken[flower[other]] = true;
            }
            for (int type = 1; type <= 4; type++) {
                if (!taken[type]) { // at most three neighbours: one of the four types is free
                    flower[garden] = type;
                    break;
                }
            }
        }
        return flower;
    }
}
