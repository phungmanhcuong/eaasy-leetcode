class Solution {
    public int minGenerations(int[][] points, int[] target) {
        boolean[] have = new boolean[343]; // point (x, y, z) -> x * 49 + y * 7 + z
        List<Integer> list = new ArrayList<>();
        for (int[] p : points) {
            int code = p[0] * 49 + p[1] * 7 + p[2];
            if (!have[code]) {
                have[code] = true;
                list.add(code);
            }
        }
        int goal = target[0] * 49 + target[1] * 7 + target[2];
        for (int gen = 0; ; gen++) {
            if (have[goal]) {
                return gen;
            }
            List<Integer> made = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) { // two different points
                    int a = list.get(i);
                    int b = list.get(j);
                    int x = (a / 49 + b / 49) / 2;
                    int y = (a / 7 % 7 + b / 7 % 7) / 2;
                    int z = (a % 7 + b % 7) / 2; // all values are >= 0, so / rounds down
                    int c = x * 49 + y * 7 + z;
                    if (!have[c]) {
                        have[c] = true;
                        made.add(c);
                    }
                }
            }
            if (made.isEmpty()) {
                return -1; // nothing new: the target can never appear
            }
            list.addAll(made); // the new generation is available from now on
        }
    }
}
