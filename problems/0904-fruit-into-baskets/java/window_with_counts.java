class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> count = new HashMap<>(); // fruit type -> occurrences inside the window
        int best = 0;
        int left = 0;
        for (int right = 0; right < fruits.length; right++) {
            count.merge(fruits[right], 1, Integer::sum);
            while (count.size() > 2) { // three types: give up trees from the left
                int f = fruits[left++];
                if (count.merge(f, -1, Integer::sum) == 0) {
                    count.remove(f);
                }
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
