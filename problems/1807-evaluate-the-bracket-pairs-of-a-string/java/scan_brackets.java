class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> value = new HashMap<>();
        for (List<String> kv : knowledge) {
            value.put(kv.get(0), kv.get(1));
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '(') {
                int close = s.indexOf(')', i);
                sb.append(value.getOrDefault(s.substring(i + 1, close), "?")); // unknown keys become ?
                i = close + 1;
            } else {
                sb.append(s.charAt(i++));
            }
        }
        return sb.toString();
    }
}
