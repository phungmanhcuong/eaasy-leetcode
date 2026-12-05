class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> unused = new HashSet<>(Arrays.asList(bank)); // valid genes not reached yet
        if (!unused.contains(endGene)) {
            return -1;
        }
        char[] letters = {'A', 'C', 'G', 'T'};
        Deque<String> queue = new ArrayDeque<>();
        queue.add(startGene);
        unused.remove(startGene);
        int steps = 0;
        while (!queue.isEmpty()) {
            steps++;
            for (int size = queue.size(); size > 0; size--) {
                char[] gene = queue.poll().toCharArray();
                for (int i = 0; i < gene.length; i++) {
                    char old = gene[i];
                    for (char c : letters) {
                        if (c == old) {
                            continue;
                        }
                        gene[i] = c;
                        String next = new String(gene);
                        if (unused.remove(next)) { // a valid gene reached for the first time
                            if (next.equals(endGene)) {
                                return steps;
                            }
                            queue.add(next);
                        }
                    }
                    gene[i] = old;
                }
            }
        }
        return -1;
    }
}
