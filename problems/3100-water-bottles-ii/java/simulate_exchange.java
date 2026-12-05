class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int drunk = numBottles;
        int empty = numBottles;
        while (empty >= numExchange) {
            empty -= numExchange; // trade
            numExchange++; // the next trade costs one more
            drunk++; // drink the new bottle
            empty++;
        }
        return drunk;
    }
}
