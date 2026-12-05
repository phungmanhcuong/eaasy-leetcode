class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        String[] sorted = products.clone();
        Arrays.sort(sorted);
        List<List<String>> res = new ArrayList<>();
        String prefix = "";
        for (char c : searchWord.toCharArray()) {
            prefix += c;
            int lo = 0;
            int hi = sorted.length; // first product that is >= prefix
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (sorted[mid].compareTo(prefix) < 0) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            List<String> suggestions = new ArrayList<>();
            for (int i = lo; i < sorted.length && i < lo + 3 && sorted[i].startsWith(prefix); i++) {
                suggestions.add(sorted[i]); // products with this prefix sit together, in order
            }
            res.add(suggestions);
        }
        return res;
    }
}
