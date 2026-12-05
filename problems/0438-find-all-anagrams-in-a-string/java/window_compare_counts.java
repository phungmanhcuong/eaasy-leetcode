class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int m = p.length();
        if (s.length() < m) {
            return res;
        }
        int[] need = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < m; i++) {
            need[p.charAt(i) - 'a']++;
            window[s.charAt(i) - 'a']++;
        }
        if (Arrays.equals(need, window)) {
            res.add(0);
        }
        for (int right = m; right < s.length(); right++) {
            window[s.charAt(right) - 'a']++;
            window[s.charAt(right - m) - 'a']--;
            if (Arrays.equals(need, window)) {
                res.add(right - m + 1);
            }
        }
        return res;
    }
}
