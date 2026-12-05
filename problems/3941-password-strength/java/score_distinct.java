class Solution {
    public int passwordStrength(String password) {
        boolean[] seen = new boolean[128];
        int score = 0;
        for (char c : password.toCharArray()) {
            if (seen[c]) {
                continue; // each character counts once
            }
            seen[c] = true;
            if (Character.isLowerCase(c)) {
                score += 1;
            } else if (Character.isUpperCase(c)) {
                score += 2;
            } else if (Character.isDigit(c)) {
                score += 3;
            } else {
                score += 5; // one of !@#$
            }
        }
        return score;
    }
}
