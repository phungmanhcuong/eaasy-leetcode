class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        List<Integer> ones = new ArrayList<>(); // positions of the 1s
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones.add(i);
            }
        }
        String best = "";
        for (int i = 0; i + k <= ones.size(); i++) { // the 1s number i .. i+k-1
            String sub = s.substring(ones.get(i), ones.get(i + k - 1) + 1);
            if (best.isEmpty() || sub.length() < best.length()
                    || (sub.length() == best.length() && sub.compareTo(best) < 0)) {
                best = sub; // shorter first, then alphabetically smaller
            }
        }
        return best;
    }
}
