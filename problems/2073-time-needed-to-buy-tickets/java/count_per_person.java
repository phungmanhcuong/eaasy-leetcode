class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int time = 0;
        for (int i = 0; i < tickets.length; i++) {
            // people up to k get a turn in person k's last round too; people after k do not
            int rounds = i <= k ? tickets[k] : tickets[k] - 1;
            time += Math.min(tickets[i], rounds);
        }
        return time;
    }
}
