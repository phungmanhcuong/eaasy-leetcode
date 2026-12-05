class Solution {
    public int minMaxDifference(int num) {
        String s = String.valueOf(num);
        String high = s;
        for (char c : s.toCharArray()) {
            if (c != '9') {
                high = s.replace(c, '9'); // the leftmost digit that can still grow
                break;
            }
        }
        String low = s.replace(s.charAt(0), '0'); // the leading digit drops to 0
        return Integer.parseInt(high) - Integer.parseInt(low);
    }
}
