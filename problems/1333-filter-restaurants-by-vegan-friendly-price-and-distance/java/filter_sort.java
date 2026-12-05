class Solution {
    public List<Integer> filterRestaurants(int[][] restaurants, int veganFriendly, int maxPrice, int maxDistance) {
        List<int[]> kept = new ArrayList<>();
        for (int[] r : restaurants) { // [id, rating, veganFriendly, price, distance]
            if ((veganFriendly == 0 || r[2] == 1) && r[3] <= maxPrice && r[4] <= maxDistance) {
                kept.add(r);
            }
        }
        kept.sort((a, b) -> a[1] != b[1] ? b[1] - a[1] : b[0] - a[0]); // best rating first, then larger id
        List<Integer> res = new ArrayList<>();
        for (int[] r : kept) {
            res.add(r[0]);
        }
        return res;
    }
}
