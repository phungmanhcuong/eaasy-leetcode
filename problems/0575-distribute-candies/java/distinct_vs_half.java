class Solution {
    public int distributeCandies(int[] candyType) {
        Set<Integer> types = new HashSet<>();
        for (int t : candyType) {
            types.add(t);
        }
        // she may eat n / 2 candies, and cannot eat more different types than exist
        return Math.min(types.size(), candyType.length / 2);
    }
}
