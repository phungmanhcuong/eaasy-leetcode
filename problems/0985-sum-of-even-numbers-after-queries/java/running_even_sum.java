class Solution {
    public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
        int[] a = nums.clone();
        int evenSum = 0;
        for (int x : a) {
            if (x % 2 == 0) {
                evenSum += x;
            }
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int value = queries[q][0];
            int index = queries[q][1];
            if (a[index] % 2 == 0) {
                evenSum -= a[index]; // the old value leaves the sum
            }
            a[index] += value;
            if (a[index] % 2 == 0) {
                evenSum += a[index]; // the new value enters it; (-3) % 2 is -1 in Java, still "not 0"
            }
            res[q] = evenSum;
        }
        return res;
    }
}
