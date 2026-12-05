class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, List<String>> adj = new HashMap<>(); // e-mail -> e-mails known to belong to the same person
        Map<String, String> nameOf = new HashMap<>();
        for (List<String> account : accounts) {
            String first = account.get(1);
            for (int j = 1; j < account.size(); j++) {
                String email = account.get(j);
                nameOf.put(email, account.get(0));
                adj.computeIfAbsent(email, k -> new ArrayList<>());
                // a star around the account's first e-mail connects all of them with few edges
                adj.get(first).add(email);
                adj.get(email).add(first);
            }
        }
        List<List<String>> res = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (String start : adj.keySet()) {
            if (!seen.add(start)) {
                continue;
            }
            List<String> component = new ArrayList<>();
            Deque<String> stack = new ArrayDeque<>();
            stack.push(start);
            while (!stack.isEmpty()) {
                String email = stack.pop();
                component.add(email);
                for (String other : adj.get(email)) {
                    if (seen.add(other)) {
                        stack.push(other);
                    }
                }
            }
            Collections.sort(component);
            component.add(0, nameOf.get(start));
            res.add(component);
        }
        return res;
    }
}
