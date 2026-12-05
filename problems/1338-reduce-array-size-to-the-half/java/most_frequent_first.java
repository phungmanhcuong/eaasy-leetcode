class Solution {
    public int minSetSize(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : arr) {
            count.merge(x, 1, Integer::sum);
        }
        List<Integer> sizes = new ArrayList<>(count.values());
        sizes.sort(Collections.reverseOrder()); // the most frequent values remove the most elements
        int removed = 0;
        int chosen = 0;
        for (int s : sizes) {
            removed += s;
            chosen++;
            if (2 * removed >= arr.length) {
                break;
            }
        }
        return chosen;
    }
}
