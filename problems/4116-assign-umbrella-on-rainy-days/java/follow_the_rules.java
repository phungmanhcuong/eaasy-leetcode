class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] res = new String[n];
        int alice = 0;
        int bob = 0;
        for (int i = 0; i < n; i++) {
            boolean aliceNeeds = i + 1 < n && rain[i] == 1 && rain[i + 1] == 1;
            boolean bobNeeds = rain[i] == 1;
            if (aliceNeeds && (!bobNeeds || alice <= bob)) { // both: fewer so far, Alice on a tie
                res[i] = "Alice";
                alice++;
            } else if (bobNeeds) {
                res[i] = "Bob";
                bob++;
            } else {
                res[i] = "None";
            }
        }
        return res;
    }
}
