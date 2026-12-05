class Solution {
    public int minCost(String colors, int[] neededTime) {
        int total = 0;
        int i = 0;
        while (i < colors.length()) {
            int j = i;
            int sum = 0;
            int max = 0;
            while (j < colors.length() && colors.charAt(j) == colors.charAt(i)) { // one run of one colour
                sum += neededTime[j];
                max = Math.max(max, neededTime[j]);
                j++;
            }
            total += sum - max; // keep the slowest one, remove the rest
            i = j;
        }
        return total;
    }
}
