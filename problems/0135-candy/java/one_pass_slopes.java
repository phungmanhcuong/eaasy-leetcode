class Solution {
    public int candy(int[] ratings) {
        int total = 1; // the first child
        int up = 0; // length of the current rising run
        int down = 0; // length of the current falling run
        int peak = 0; // length of the rising run that led to the current peak
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                down = 0;
                peak = up;
                total += 1 + up; // one more than the child before
            } else if (ratings[i] == ratings[i - 1]) {
                up = down = peak = 0;
                total += 1; // equal rating: no constraint, the minimum is enough
            } else {
                down++;
                up = 0;
                // the falling run gets 1, 2, ..., down from its end; the peak needs one more
                // once the fall is longer than the rise that led to it
                total += down + (down > peak ? 1 : 0);
            }
        }
        return total;
    }
}
