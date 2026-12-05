class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] sorted = nums1.clone();
        Arrays.sort(sorted);
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> nums2[a] - nums2[b]); // positions of nums2 from its smallest value up
        int[] res = new int[n];
        boolean[] filled = new boolean[n];
        Deque<Integer> fillers = new ArrayDeque<>(); // numbers that beat nothing they could be matched with
        int j = 0; // the smallest target not beaten yet
        for (int x : sorted) {
            if (x > nums2[order[j]]) {
                res[order[j]] = x; // the smallest number that beats the smallest open target
                filled[order[j]] = true;
                j++;
            } else {
                fillers.add(x);
            }
        }
        for (int i = 0; i < n; i++) {
            if (!filled[i]) {
                res[i] = fillers.poll(); // the remaining positions are losses anyway
            }
        }
        return res;
    }
}
