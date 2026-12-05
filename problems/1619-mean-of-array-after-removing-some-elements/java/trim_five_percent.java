class Solution {
    public double trimMean(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int cut = a.length / 20; // 5% from each end (the length is a multiple of 20)
        double sum = 0;
        for (int i = cut; i < a.length - cut; i++) {
            sum += a[i];
        }
        return sum / (a.length - 2 * cut);
    }
}
