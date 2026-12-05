class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int card : deck) {
            count.merge(card, 1, Integer::sum);
        }
        int smallest = Collections.min(count.values());
        for (int x = 2; x <= smallest; x++) {
            boolean ok = true;
            for (int c : count.values()) {
                if (c % x != 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }
}
