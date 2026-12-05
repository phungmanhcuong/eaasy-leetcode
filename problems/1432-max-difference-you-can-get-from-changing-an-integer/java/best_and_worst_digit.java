class Solution {
    public int maxDiff(int num) {
        String s = String.valueOf(num);
        // largest: the first digit that is not 9 becomes 9, everywhere
        String high = s;
        for (char c : s.toCharArray()) {
            if (c != '9') {
                high = s.replace(c, '9');
                break;
            }
        }
        // smallest: a leading digit above 1 becomes 1; otherwise a later digit above 1 becomes 0
        String low = s;
        if (s.charAt(0) != '1') {
            low = s.replace(s.charAt(0), '1');
        } else {
            for (char c : s.substring(1).toCharArray()) {
                if (c != '0' && c != '1') { // the 1s cannot change: they include the first digit
                    low = s.replace(c, '0');
                    break;
                }
            }
        }
        return Integer.parseInt(high) - Integer.parseInt(low);
    }
}
