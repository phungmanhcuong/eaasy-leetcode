class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        int k = nums.size();
        List<int[]> all = new ArrayList<>(); // {value, list index}
        for (int i = 0; i < k; i++) {
            for (int v : nums.get(i)) {
                all.add(new int[] {v, i});
            }
        }
        all.sort((a, b) -> Integer.compare(a[0], b[0]));
        int[] inWindow = new int[k]; // how many elements of each list the window holds
        int covered = 0; // lists with at least one element in the window
        int bestLo = 0;
        int bestHi = Integer.MAX_VALUE;
        boolean found = false;
        int left = 0;
        for (int right = 0; right < all.size(); right++) {
            if (inWindow[all.get(right)[1]]++ == 0) {
                covered++;
            }
            while (covered == k) { // every list is represented: record, then shrink from the left
                int lo = all.get(left)[0];
                int hi = all.get(right)[0];
                if (!found || hi - lo < bestHi - bestLo) {
                    bestLo = lo;
                    bestHi = hi;
                    found = true;
                }
                if (--inWindow[all.get(left)[1]] == 0) {
                    covered--;
                }
                left++;
            }
        }
        return new int[] {bestLo, bestHi};
    }
}
