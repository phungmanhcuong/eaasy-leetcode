class Solution {
    public List<Integer> pathInZigZagTree(int label) {
        LinkedList<Integer> path = new LinkedList<>();
        int levelStart = 1; // first label of the level that contains `label`
        while (levelStart * 2 <= label) {
            levelStart *= 2;
        }
        while (label >= 1) {
            path.addFirst(label);
            int levelEnd = 2 * levelStart - 1;
            int mirrored = levelStart + levelEnd - label; // the label this position has in a plain tree
            label = mirrored / 2; // its parent in the plain tree is the true label one level up
            levelStart /= 2;
        }
        return path;
    }
}
