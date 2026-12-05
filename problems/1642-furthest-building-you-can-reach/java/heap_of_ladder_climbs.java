class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> ladderClimbs = new PriorityQueue<>(); // climbs covered by ladders, smallest on top
        for (int i = 0; i + 1 < heights.length; i++) {
            int climb = heights[i + 1] - heights[i];
            if (climb <= 0) {
                continue; // going down is free
            }
            ladderClimbs.add(climb);
            if (ladderClimbs.size() > ladders) {
                bricks -= ladderClimbs.poll(); // the smallest climb uses bricks instead
                if (bricks < 0) {
                    return i; // cannot reach building i + 1
                }
            }
        }
        return heights.length - 1;
    }
}
