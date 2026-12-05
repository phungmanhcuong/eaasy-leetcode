class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        boolean[] ok = new boolean[n]; // ok[i]: index i can be reached
        ok[0] = true;
        int inWindow = 0; // reachable indexes in [i - maxJump, i - minJump]
        for (int i = 1; i < n; i++) {
            if (i - minJump >= 0 && ok[i - minJump]) {
                inWindow++; // enters the window
            }
            if (i - maxJump - 1 >= 0 && ok[i - maxJump - 1]) {
                inWindow--; // leaves the window
            }
            ok[i] = s.charAt(i) == '0' && inWindow > 0;
        }
        return ok[n - 1];
    }
}
