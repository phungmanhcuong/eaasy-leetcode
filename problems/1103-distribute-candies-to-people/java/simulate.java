class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int[] res = new int[num_people];
        int gift = 1; // the size of the next gift
        for (int i = 0; candies > 0; i = (i + 1) % num_people) {
            int given = Math.min(gift, candies); // the last person gets what is left
            res[i] += given;
            candies -= given;
            gift++;
        }
        return res;
    }
}
