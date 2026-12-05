class Solution {
    public boolean canRemoveAll(int[] types, int[] colors, int[] groupSize) {
        int n = types.length;
        int[] runType = new int[n];
        int[] runColor = new int[n];
        int[] runLen = new int[n];
        int top = 0; // runs of equal (type, colour) on the stack
        for (int i = 0; i < n; i++) {
            if (top > 0 && runType[top - 1] == types[i] && runColor[top - 1] == colors[i]) {
                runLen[top - 1]++;
            } else {
                runType[top] = types[i];
                runColor[top] = colors[i];
                runLen[top] = 1;
                top++;
            }
            if (runLen[top - 1] == groupSize[types[i]]) {
                top--; // a full group: remove it, so its neighbours meet
            }
        }
        return top == 0;
    }
}
