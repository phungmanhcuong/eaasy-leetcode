class Solution {
    public int[] scoreValidator(String[] events) {
        int score = 0;
        int counter = 0;
        for (String e : events) {
            if (counter == 10) {
                break; // stop at the tenth W
            }
            if (e.equals("W")) {
                counter++;
            } else if (e.equals("WD") || e.equals("NB")) {
                score += 1;
            } else {
                score += Integer.parseInt(e); // "0" to "6"
            }
        }
        return new int[] {score, counter};
    }
}
