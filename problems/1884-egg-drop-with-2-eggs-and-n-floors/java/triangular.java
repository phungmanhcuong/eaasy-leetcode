class Solution {
    public int twoEggDrop(int n) {
        int k = 0;
        while (k * (k + 1) / 2 < n) { // k drops can cover k + (k - 1) + ... + 1 floors
            k++;
        }
        return k;
    }
}
