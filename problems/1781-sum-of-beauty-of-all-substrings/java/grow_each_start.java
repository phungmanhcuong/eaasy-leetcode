class Solution {
    public int beautySum(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] count = new int[26];
            for (int j = i; j < s.length(); j++) { // the substring s[i..j], one letter longer each time
                count[s.charAt(j) - 'a']++;
                int most = 0;
                int least = Integer.MAX_VALUE;
                for (int c : count) {
                    if (c > 0) {
                        most = Math.max(most, c);
                        least = Math.min(least, c);
                    }
                }
                total += most - least;
            }
        }
        return total;
    }
}
