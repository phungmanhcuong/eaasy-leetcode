class Solution {
    public String getHint(String secret, String guess) {
        int bulls = 0;
        int[] inSecret = new int[10]; // unmatched digits of the secret
        int[] inGuess = new int[10]; // unmatched digits of the guess
        for (int i = 0; i < secret.length(); i++) {
            char s = secret.charAt(i);
            char g = guess.charAt(i);
            if (s == g) {
                bulls++;
            } else {
                inSecret[s - '0']++;
                inGuess[g - '0']++;
            }
        }
        int cows = 0;
        for (int d = 0; d < 10; d++) {
            cows += Math.min(inSecret[d], inGuess[d]); // each unmatched secret digit pairs with one guess digit
        }
        return bulls + "A" + cows + "B";
    }
}
