class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder sb = new StringBuilder();
        int k = part.length();
        for (char c : s.toCharArray()) {
            sb.append(c);
            if (sb.length() >= k && sb.substring(sb.length() - k).equals(part)) {
                sb.setLength(sb.length() - k); // removing it may join new letters into another `part`
            }
        }
        return sb.toString();
    }
}
