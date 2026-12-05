class Solution {
    public String getHint(String secret, String guess) {
        int bulls = 0;
        int cows = 0;
        int[] balance = new int[10]; // > 0: the secret has unmatched copies waiting; < 0: the guess has
        for (int i = 0; i < secret.length(); i++) {
            int s = secret.charAt(i) - '0';
            int g = guess.charAt(i) - '0';
            if (s == g) {
                bulls++;
                continue;
            }
            if (balance[s] < 0) {
                cows++; // an earlier guess digit was waiting for this secret digit
            }
            if (balance[g] > 0) {
                cows++; // an earlier secret digit was waiting for this guess digit
            }
            balance[s]++;
            balance[g]--;
        }
        return bulls + "A" + cows + "B";
    }
}
