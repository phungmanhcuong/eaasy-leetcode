class Solution {
    public int minOperations(int[] target, int[] arr) {
        Map<Integer, Integer> pos = new HashMap<>(); // target values are all different
        for (int i = 0; i < target.length; i++) {
            pos.put(target[i], i);
        }
        int[] tails = new int[arr.length]; // tails[len]: smallest last position of an increasing run of length len + 1
        int size = 0;
        for (int x : arr) {
            Integer p = pos.get(x);
            if (p == null) {
                continue; // not in target: never useful
            }
            int lo = 0;
            int hi = size;
            while (lo < hi) { // first tail >= p (strictly increasing runs)
                int mid = (lo + hi) / 2;
                if (tails[mid] < p) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = p;
            if (lo == size) {
                size++;
            }
        }
        return target.length - size; // insert every target number not already in the kept subsequence
    }
}
