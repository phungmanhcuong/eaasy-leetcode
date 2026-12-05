class Solution {
    public List<String> removeSubfolders(String[] folder) {
        String[] sorted = folder.clone();
        Arrays.sort(sorted); // a parent sorts directly before all of its sub-folders
        List<String> res = new ArrayList<>();
        String last = null; // the most recently kept folder
        for (String f : sorted) {
            if (last == null || !f.startsWith(last + "/")) {
                res.add(f);
                last = f;
            }
        }
        return res;
    }
}
