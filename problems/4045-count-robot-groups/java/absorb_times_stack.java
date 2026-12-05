class Solution {
    public int countGroups(int[] position, int[] speed, int distance) {
        int n = position.length;
        // gone[i] = time robot i merges into the group ahead, as a fraction num / den; den = 0 means never
        long[] num = new long[n];
        long[] den = new long[n];
        int[] stack = new int[n]; // robots ahead that may still be fronts, nearest on top
        int top = 0;
        int groups = 0;
        for (int i = n - 1; i >= 0; i--) {
            den[i] = 0;
            while (top > 0) {
                int j = stack[top - 1];
                long gap = (long) position[j] - position[i];
                long cNum;
                long cDen; // when i comes within distance of j (cDen = 0: never)
                if (gap <= distance) {
                    cNum = 0;
                    cDen = 1;
                } else if (speed[i] > speed[j]) {
                    cNum = gap - distance;
                    cDen = (long) speed[i] - speed[j];
                } else {
                    cNum = 0;
                    cDen = 0;
                }
                boolean catches = cDen != 0 && (den[j] == 0 || cNum * den[j] <= num[j] * cDen); // before j vanishes
                if (catches) {
                    num[i] = cNum;
                    den[i] = cDen;
                    break;
                }
                top--; // j vanishes first: from then on the front ahead is the robot below it
            }
            if (den[i] == 0) {
                groups++; // never merges: it leads a final group
            }
            stack[top++] = i;
        }
        return groups;
    }
}
