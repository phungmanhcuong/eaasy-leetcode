class Solution {
    public boolean isValidSerialization(String preorder) {
        int slots = 1; // places where a node is still expected; at the start: the root
        for (String token : preorder.split(",")) {
            if (slots == 0) {
                return false; // the tree is already complete, yet more tokens follow
            }
            slots--; // this token fills one slot
            if (!token.equals("#")) {
                slots += 2; // a real node opens slots for its two children
            }
        }
        return slots == 0;
    }
}
