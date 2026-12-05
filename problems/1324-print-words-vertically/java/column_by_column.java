class Solution {
    public List<String> printVertically(String s) {
        String[] words = s.split(" ");
        int longest = 0;
        for (String w : words) {
            longest = Math.max(longest, w.length());
        }
        List<String> res = new ArrayList<>();
        for (int col = 0; col < longest; col++) {
            StringBuilder sb = new StringBuilder();
            for (String w : words) {
                sb.append(col < w.length() ? w.charAt(col) : ' '); // pad short words with a space
            }
            int end = sb.length();
            while (end > 0 && sb.charAt(end - 1) == ' ') {
                end--; // no trailing spaces
            }
            res.add(sb.substring(0, end));
        }
        return res;
    }
}
