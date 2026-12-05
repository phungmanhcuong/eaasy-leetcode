class Solution {
    public int maxSelectedElements(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        Map<Integer, Integer> longest = new HashMap<>(); // longest run of consecutive values ending at v
        int best = 0;
        for (int x : a) {
            int up = longest.getOrDefault(x, 0) + 1; // use x as x + 1
            int stay = longest.getOrDefault(x - 1, 0) + 1; // use x as x
            longest.put(x + 1, Math.max(longest.getOrDefault(x + 1, 0), up));
            longest.put(x, Math.max(longest.getOrDefault(x, 0), stay));
            best = Math.max(best, Math.max(up, stay));
        }
        return best;
    }
}
