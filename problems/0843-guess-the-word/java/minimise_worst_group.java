class Solution {
    public void findSecretWord(String[] words, Master master) {
        List<String> candidates = new ArrayList<>(Arrays.asList(words));
        while (!candidates.isEmpty()) {
            String guess = pick(candidates);
            int reply = master.guess(guess);
            if (reply == guess.length()) {
                return; // found
            }
            List<String> next = new ArrayList<>();
            for (String w : candidates) {
                if (matches(guess, w) == reply) {
                    next.add(w); // the secret must agree with the guess in exactly `reply` positions
                }
            }
            candidates = next;
        }
    }

    /** The candidate for which the largest group of equally-answering candidates is smallest. */
    private String pick(List<String> candidates) {
        String best = candidates.get(0);
        int bestWorst = Integer.MAX_VALUE;
        for (String g : candidates) {
            int[] group = new int[7]; // group[m]: candidates that would make the reply m if they were the secret
            for (String w : candidates) {
                group[matches(g, w)]++;
            }
            int worst = 0;
            for (int m = 0; m < 6; m++) { // a reply of 6 ends the game: it is not a bad case
                worst = Math.max(worst, group[m]);
            }
            if (worst < bestWorst) {
                bestWorst = worst;
                best = g;
            }
        }
        return best;
    }

    private int matches(String a, String b) {
        int m = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == b.charAt(i)) {
                m++;
            }
        }
        return m;
    }
}
