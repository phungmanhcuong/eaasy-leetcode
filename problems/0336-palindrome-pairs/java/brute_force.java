class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words.length; j++) {
                if (i != j && isPalindrome(words[i], words[j])) {
                    res.add(List.of(i, j));
                }
            }
        }
        return res;
    }

    /** Is a + b a palindrome? Read the concatenation through a virtual index, without building it. */
    private boolean isPalindrome(String a, String b) {
        int n = a.length() + b.length();
        for (int lo = 0, hi = n - 1; lo < hi; lo++, hi--) {
            char x = lo < a.length() ? a.charAt(lo) : b.charAt(lo - a.length());
            char y = hi < a.length() ? a.charAt(hi) : b.charAt(hi - a.length());
            if (x != y) {
                return false;
            }
        }
        return true;
    }
}
