class Solution {
    public String removeDigit(String number, char digit) {
        String best = "";
        for (int i = 0; i < number.length(); i++) {
            if (number.charAt(i) == digit) {
                String candidate = number.substring(0, i) + number.substring(i + 1);
                if (candidate.compareTo(best) > 0) { // same length, so text order = number order
                    best = candidate;
                }
            }
        }
        return best;
    }
}
