class Solution {
    public int threeSumMulti(int[] arr, int target) {
        final int mod = 1_000_000_007;
        int[] before = new int[101]; // how often each value occurs at indices smaller than j
        long total = 0;
        for (int j = 0; j < arr.length; j++) {
            for (int k = j + 1; k < arr.length; k++) {
                int need = target - arr[j] - arr[k];
                if (need >= 0 && need <= 100) {
                    total += before[need]; // every earlier index i with that value forms a triple i < j < k
                }
            }
            before[arr[j]]++;
        }
        return (int) (total % mod);
    }
}
