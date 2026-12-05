class Solution {
    public boolean areNumbersAscending(String s) {
        int prev = 0;
        for (String token : s.split(" ")) {
            if (Character.isDigit(token.charAt(0))) {
                int v = Integer.parseInt(token);
                if (v <= prev) {
                    return false; // must be strictly increasing
                }
                prev = v;
            }
        }
        return true;
    }
}
