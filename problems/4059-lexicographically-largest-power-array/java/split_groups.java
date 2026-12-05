class Solution {
    public int[] largestPower(int[] nums) {
        List<List<Integer>> groups = new ArrayList<>(); // the order so far: groups in a fixed order, free order inside
        List<Integer> all = new ArrayList<>();
        for (int x : nums) {
            all.add(x);
        }
        groups.add(all);
        int[] power = new int[15];
        for (int i = 0; i < 15; i++) {
            int bit = 14 - i;
            int run = 0;
            for (int g = 0; g < groups.size(); g++) {
                List<Integer> with = new ArrayList<>();
                List<Integer> without = new ArrayList<>();
                for (int x : groups.get(g)) {
                    (((x >> bit) & 1) == 1 ? with : without).add(x);
                }
                run += with.size();
                if (without.isEmpty()) {
                    continue; // the whole group has this bit: the run goes on into the next group
                }
                if (!with.isEmpty()) { // put this bit's numbers first inside the group
                    groups.set(g, with);
                    groups.add(g + 1, without);
                }
                break; // the run stops inside this group
            }
            power[i] = run;
        }
        return power;
    }
}
