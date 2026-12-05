class Solution {
    private int[] parent;

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        Map<String, Integer> owner = new HashMap<>(); // e-mail -> first account that listed it
        for (int i = 0; i < n; i++) {
            List<String> account = accounts.get(i);
            for (int j = 1; j < account.size(); j++) {
                Integer first = owner.putIfAbsent(account.get(j), i);
                if (first != null) {
                    parent[find(i)] = find(first); // a shared e-mail: the same person
                }
            }
        }
        Map<Integer, TreeSet<String>> groups = new HashMap<>(); // root account -> its e-mails, sorted
        for (Map.Entry<String, Integer> e : owner.entrySet()) {
            groups.computeIfAbsent(find(e.getValue()), k -> new TreeSet<>()).add(e.getKey());
        }
        List<List<String>> res = new ArrayList<>();
        for (Map.Entry<Integer, TreeSet<String>> g : groups.entrySet()) {
            List<String> merged = new ArrayList<>();
            merged.add(accounts.get(g.getKey()).get(0)); // the name
            merged.addAll(g.getValue());
            res.add(merged);
        }
        return res;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
