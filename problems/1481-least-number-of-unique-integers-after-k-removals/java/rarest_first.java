class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : arr) {
            count.merge(x, 1, Integer::sum);
        }
        List<Integer> sizes = new ArrayList<>(count.values());
        Collections.sort(sizes); // rarest numbers first
        int left = sizes.size();
        for (int s : sizes) {
            if (k < s) {
                break; // cannot remove this whole group
            }
            k -= s;
            left--;
        }
        return left;
    }
}
