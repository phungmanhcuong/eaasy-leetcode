class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int[] count = new int[limit + 1];
        for (int p : people) {
            count[p]++;
        }
        int light = 1;
        int heavy = limit;
        int boats = 0;
        int left = people.length;
        while (left > 0) {
            while (count[heavy] == 0) {
                heavy--; // the heaviest weight still present
            }
            count[heavy]--;
            left--;
            boats++;
            while (light <= limit && count[light] == 0) {
                light++; // the lightest weight still present
            }
            if (left > 0 && light + heavy <= limit) {
                count[light]--; // a partner for the heaviest
                left--;
            }
        }
        return boats;
    }
}
