class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> visits = new HashMap<>();
        for (String entry : cpdomains) {
            int space = entry.indexOf(' ');
            int count = Integer.parseInt(entry.substring(0, space));
            String domain = entry.substring(space + 1);
            visits.merge(domain, count, Integer::sum);
            for (int i = 0; i < domain.length(); i++) {
                if (domain.charAt(i) == '.') {
                    visits.merge(domain.substring(i + 1), count, Integer::sum); // every parent domain
                }
            }
        }
        List<String> res = new ArrayList<>();
        for (Map.Entry<String, Integer> e : visits.entrySet()) {
            res.add(e.getValue() + " " + e.getKey());
        }
        return res;
    }
}
