class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String, Integer> index = new HashMap<>(); // reversed word -> its index
        for (int i = 0; i < words.length; i++) {
            index.put(new StringBuilder(words[i]).reverse().toString(), i);
        }
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            for (int cut = 0; cut <= w.length(); cut++) {
                // w = left + right
                if (isPalindrome(w, 0, cut - 1)) {
                    // left is a palindrome: a word equal to reverse(right) can stand in FRONT of w
                    Integer j = index.get(w.substring(cut));
                    if (j != null && j != i) {
                        res.add(List.of(j, i));
                    }
                }
                if (cut < w.length() && isPalindrome(w, cut, w.length() - 1)) {
                    // right is a palindrome: a word equal to reverse(left) can stand BEHIND w
                    // (cut == length is left out: that whole-word match is found from the partner's side)
                    Integer j = index.get(w.substring(0, cut));
                    if (j != null && j != i) {
                        res.add(List.of(i, j));
                    }
                }
            }
        }
        return res;
    }

    private boolean isPalindrome(String s, int lo, int hi) {
        while (lo < hi) {
            if (s.charAt(lo++) != s.charAt(hi--)) {
                return false;
            }
        }
        return true;
    }
}
