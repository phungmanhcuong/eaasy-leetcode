class Solution {
    public int minimumSwap(String s1, String s2) {
        int xy = 0; // positions with x in s1 and y in s2
        int yx = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == 'x' && s2.charAt(i) == 'y') {
                xy++;
            } else if (s1.charAt(i) == 'y' && s2.charAt(i) == 'x') {
                yx++;
            }
        }
        if ((xy + yx) % 2 == 1) {
            return -1; // the total numbers of x cannot be split evenly
        }
        // two xy mismatches (or two yx) are fixed by one swap; a remaining xy + yx pair needs two
        return xy / 2 + yx / 2 + 2 * (xy % 2);
    }
}
