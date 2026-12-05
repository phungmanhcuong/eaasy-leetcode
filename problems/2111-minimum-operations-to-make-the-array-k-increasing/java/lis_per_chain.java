class Solution {
    public int kIncreasing(int[] arr, int k) {
        int changes = 0;
        for (int s = 0; s < k; s++) {
            List<Integer> tails = new ArrayList<>(); // tails[l]: the smallest end of a kept run of length l + 1
            int len = 0;
            for (int i = s; i < arr.length; i += k) {
                len++;
                int lo = 0;
                int hi = tails.size();
                while (lo < hi) { // the first tail bigger than arr[i] (equal values may follow each other)
                    int mid = (lo + hi) / 2;
                    if (tails.get(mid) <= arr[i]) {
                        lo = mid + 1;
                    } else {
                        hi = mid;
                    }
                }
                if (lo == tails.size()) {
                    tails.add(arr[i]);
                } else {
                    tails.set(lo, arr[i]);
                }
            }
            changes += len - tails.size(); // everything outside the longest kept run must change
        }
        return changes;
    }
}
