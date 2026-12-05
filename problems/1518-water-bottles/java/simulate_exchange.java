class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int drunk = numBottles;
        int empty = numBottles;
        while (empty >= numExchange) {
            int fresh = empty / numExchange; // trade empties for full bottles
            drunk += fresh;
            empty = empty % numExchange + fresh; // leftover empties plus the ones just drunk
        }
        return drunk;
    }
}
