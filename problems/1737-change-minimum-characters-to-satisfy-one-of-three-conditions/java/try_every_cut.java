class Solution {
    public int minCharacters(String a, String b) {
        int[] ca = new int[26];
        int[] cb = new int[26];
        for (char c : a.toCharArray()) {
            ca[c - 'a']++;
        }
        for (char c : b.toCharArray()) {
            cb[c - 'a']++;
        }
        int m = a.length();
        int n = b.length();
        int best = Integer.MAX_VALUE;
        for (int x = 0; x < 26; x++) { // condition 3: both strings become all letter x
            best = Math.min(best, m - ca[x] + n - cb[x]);
        }
        int aUpTo = 0; // letters of a that are <= the cut
        int bUpTo = 0;
        for (int cut = 0; cut < 25; cut++) { // a uses letters <= cut, b uses letters > cut (or the reverse)
            aUpTo += ca[cut];
            bUpTo += cb[cut];
            best = Math.min(best, (m - aUpTo) + bUpTo); // condition 1: everything in a below everything in b
            best = Math.min(best, aUpTo + (n - bUpTo)); // condition 2: everything in b below everything in a
        }
        return best;
    }
}
