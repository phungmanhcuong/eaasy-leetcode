class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        for (int i = 0; i < n - 1; i++) {
            int want = target - numbers[i];
            int lo = i + 1; // the partner lies to the right of i
            int hi = n - 1;
            while (lo <= hi) {
                int mid = (lo + hi) >>> 1;
                if (numbers[mid] == want) {
                    return new int[] {i + 1, mid + 1};
                }
                if (numbers[mid] < want) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }
        return new int[0];
    }
}
