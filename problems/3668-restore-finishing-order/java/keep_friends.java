class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        Set<Integer> isFriend = new HashSet<>();
        for (int f : friends) {
            isFriend.add(f);
        }
        int[] res = new int[friends.length];
        int k = 0;
        for (int id : order) {
            if (isFriend.contains(id)) {
                res[k++] = id; // in finishing order
            }
        }
        return res;
    }
}
