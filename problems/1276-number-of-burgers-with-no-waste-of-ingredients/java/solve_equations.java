class Solution {
    public List<Integer> numOfBurgers(int tomatoSlices, int cheeseSlices) {
        // jumbo: 4 tomato + 1 cheese; small: 2 tomato + 1 cheese
        int twiceJumbo = tomatoSlices - 2 * cheeseSlices; // from 4J + 2S = T and J + S = C
        if (twiceJumbo < 0 || twiceJumbo % 2 != 0) {
            return new ArrayList<>();
        }
        int jumbo = twiceJumbo / 2;
        int small = cheeseSlices - jumbo;
        if (small < 0) {
            return new ArrayList<>();
        }
        return Arrays.asList(jumbo, small);
    }
}
