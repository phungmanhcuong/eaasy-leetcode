class Solution {
    public int minNumberOfFrogs(String croakOfFrogs) {
        String word = "croak";
        int[] stage = new int[5]; // stage[i]: frogs whose last sound was word[i]
        int active = 0;
        int most = 0;
        for (char ch : croakOfFrogs.toCharArray()) {
            int i = word.indexOf(ch);
            if (i == 0) {
                active++; // a frog starts croaking (possibly one that finished before)
                most = Math.max(most, active);
            } else {
                if (stage[i - 1] == 0) {
                    return -1; // no frog is waiting to make this sound
                }
                stage[i - 1]--;
            }
            if (i == 4) {
                active--; // this frog finished
            } else {
                stage[i]++;
            }
        }
        return active == 0 ? most : -1; // every croak must be complete
    }
}
