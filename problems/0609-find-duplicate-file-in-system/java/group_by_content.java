class Solution {
    public List<List<String>> findDuplicate(String[] paths) {
        Map<String, List<String>> byContent = new HashMap<>(); // content -> full paths of the files holding it
        for (String entry : paths) {
            String[] parts = entry.split(" ");
            String dir = parts[0];
            for (int i = 1; i < parts.length; i++) {
                int open = parts[i].indexOf('(');
                String name = parts[i].substring(0, open);
                String content = parts[i].substring(open + 1, parts[i].length() - 1);
                byContent.computeIfAbsent(content, k -> new ArrayList<>()).add(dir + "/" + name);
            }
        }
        List<List<String>> res = new ArrayList<>();
        for (List<String> group : byContent.values()) {
            if (group.size() > 1) { // only content that occurs in at least two files
                res.add(group);
            }
        }
        return res;
    }
}
