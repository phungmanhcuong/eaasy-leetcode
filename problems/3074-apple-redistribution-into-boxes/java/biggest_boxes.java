class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int apples = 0;
        for (int a : apple) {
            apples += a;
        }
        int[] c = capacity.clone();
        Arrays.sort(c);
        int boxes = 0;
        for (int i = c.length - 1; apples > 0; i--) { // biggest box first
            apples -= c[i];
            boxes++;
        }
        return boxes;
    }
}
