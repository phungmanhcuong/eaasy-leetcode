class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> res = new ArrayList<>();
        int n = s.length();
        if (n <= 10) {
            return res;
        }
        int[] code = new int[128];
        code['C'] = 1;
        code['G'] = 2;
        code['T'] = 3; // 'A' is 0: two bits per letter
        int mask = (1 << 20) - 1; // 10 letters = 20 bits
        Set<Integer> seen = new HashSet<>();
        Set<Integer> reported = new HashSet<>();
        int window = 0;
        for (int i = 0; i < n; i++) {
            window = ((window << 2) | code[s.charAt(i)]) & mask; // push the new letter in, drop the oldest
            if (i >= 9 && !seen.add(window) && reported.add(window)) { // seen before, not reported yet
                res.add(s.substring(i - 9, i + 1));
            }
        }
        return res;
    }
}
