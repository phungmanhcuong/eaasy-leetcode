class Solution {
    public int countLargestGroup(int n) {
        int[] size = new int[37]; // digit sums of numbers up to 10^4 are at most 36
        for (int x = 1; x <= n; x++) {
            int s = 0;
            for (int v = x; v > 0; v /= 10) {
                s += v % 10;
            }
            size[s]++;
        }
        int largest = 0;
        int groups = 0;
        for (int s : size) {
            if (s > largest) {
                largest = s;
                groups = 1;
            } else if (s == largest && s > 0) {
                groups++;
            }
        }
        return groups;
    }
}
