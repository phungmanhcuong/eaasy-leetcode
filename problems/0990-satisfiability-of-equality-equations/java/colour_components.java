class Solution {
    public boolean equationsPossible(String[] equations) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            graph.add(new ArrayList<>());
        }
        for (String eq : equations) {
            if (eq.charAt(1) == '=') {
                int a = eq.charAt(0) - 'a';
                int b = eq.charAt(3) - 'a';
                graph.get(a).add(b);
                graph.get(b).add(a);
            }
        }
        int[] colour = new int[26]; // component label, 0 = not visited
        int label = 0;
        for (int start = 0; start < 26; start++) {
            if (colour[start] != 0) {
                continue;
            }
            label++;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(start);
            colour[start] = label;
            while (!stack.isEmpty()) {
                int u = stack.pop();
                for (int v : graph.get(u)) {
                    if (colour[v] == 0) {
                        colour[v] = label;
                        stack.push(v);
                    }
                }
            }
        }
        for (String eq : equations) {
            if (eq.charAt(1) == '!' && colour[eq.charAt(0) - 'a'] == colour[eq.charAt(3) - 'a']) {
                return false;
            }
        }
        return true;
    }
}
