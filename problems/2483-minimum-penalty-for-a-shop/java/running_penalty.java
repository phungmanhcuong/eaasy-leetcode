class Solution {
    public int bestClosingTime(String customers) {
        int penalty = 0; // relative to closing at hour 0
        int best = 0;
        int bestHour = 0;
        for (int i = 0; i < customers.length(); i++) {
            penalty += customers.charAt(i) == 'Y' ? -1 : 1; // staying open through hour i
            if (penalty < best) { // strictly better: keeps the earliest hour on ties
                best = penalty;
                bestHour = i + 1;
            }
        }
        return bestHour;
    }
}
