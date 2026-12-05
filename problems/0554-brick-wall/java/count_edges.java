class Solution {
    public int leastBricks(List<List<Integer>> wall) {
        Map<Integer, Integer> edgesAt = new HashMap<>(); // distance from the left -> rows with a brick edge there
        int most = 0;
        for (List<Integer> row : wall) {
            int pos = 0;
            for (int i = 0; i + 1 < row.size(); i++) { // not the last brick: its right edge is the wall's border
                pos += row.get(i);
                most = Math.max(most, edgesAt.merge(pos, 1, Integer::sum));
            }
        }
        return wall.size() - most; // rows without an edge on the best line are the ones crossed
    }
}
