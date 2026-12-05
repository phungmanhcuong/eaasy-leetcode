class Solution {
    public int[] countMentions(int numberOfUsers, List<List<String>> events) {
        List<List<String>> sorted = new ArrayList<>(events);
        sorted.sort((a, b) -> {
            int ta = Integer.parseInt(a.get(1));
            int tb = Integer.parseInt(b.get(1));
            if (ta != tb) {
                return Integer.compare(ta, tb);
            }
            return a.get(0).equals("OFFLINE") ? (b.get(0).equals("OFFLINE") ? 0 : -1) : (b.get(0).equals("OFFLINE") ? 1 : 0);
        });
        int[] backOnline = new int[numberOfUsers]; // the time each user is online again
        int[] count = new int[numberOfUsers];
        for (List<String> e : sorted) {
            int t = Integer.parseInt(e.get(1));
            if (e.get(0).equals("OFFLINE")) {
                backOnline[Integer.parseInt(e.get(2))] = t + 60;
                continue;
            }
            for (String token : e.get(2).split(" ")) {
                if (token.equals("ALL")) {
                    for (int u = 0; u < numberOfUsers; u++) {
                        count[u]++;
                    }
                } else if (token.equals("HERE")) {
                    for (int u = 0; u < numberOfUsers; u++) {
                        if (backOnline[u] <= t) { // online now
                            count[u]++;
                        }
                    }
                } else {
                    count[Integer.parseInt(token.substring(2))]++; // "id7" -> user 7
                }
            }
        }
        return count;
    }
}
