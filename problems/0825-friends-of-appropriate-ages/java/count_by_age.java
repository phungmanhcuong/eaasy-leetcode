class Solution {
    public int numFriendRequests(int[] ages) {
        int[] count = new int[121];
        for (int a : ages) {
            count[a]++;
        }
        int requests = 0;
        for (int x = 1; x <= 120; x++) { // the sender's age
            for (int y = 1; y <= x; y++) { // the receiver is never older (rule 2)
                if (y * 2 <= x + 14) {
                    continue; // rule 1: y <= 0.5 * x + 7, written without fractions
                }
                // rule 3 (y > 100 and x < 100) can never hold together with y <= x
                requests += count[x] * count[y];
                if (x == y) {
                    requests -= count[x]; // nobody sends a request to themselves
                }
            }
        }
        return requests;
    }
}
