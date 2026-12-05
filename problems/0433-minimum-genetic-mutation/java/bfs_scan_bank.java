class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        boolean[] used = new boolean[bank.length];
        Deque<String> queue = new ArrayDeque<>();
        queue.add(startGene);
        int steps = 0;
        while (!queue.isEmpty()) {
            steps++;
            for (int size = queue.size(); size > 0; size--) {
                String gene = queue.poll();
                for (int k = 0; k < bank.length; k++) {
                    if (!used[k] && differByOne(gene, bank[k])) {
                        if (bank[k].equals(endGene)) {
                            return steps;
                        }
                        used[k] = true;
                        queue.add(bank[k]);
                    }
                }
            }
        }
        return -1;
    }

    private boolean differByOne(String a, String b) {
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i) && ++diff > 1) {
                return false;
            }
        }
        return diff == 1;
    }
}
