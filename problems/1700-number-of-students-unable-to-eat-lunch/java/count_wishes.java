class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] want = new int[2]; // how many students want each kind
        for (int s : students) {
            want[s]++;
        }
        for (int i = 0; i < sandwiches.length; i++) {
            if (want[sandwiches[i]] == 0) {
                return sandwiches.length - i; // nobody left wants the top sandwich: everyone left is stuck
            }
            want[sandwiches[i]]--; // the queue keeps turning until someone takes it
        }
        return 0;
    }
}
