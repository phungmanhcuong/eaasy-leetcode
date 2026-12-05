class Solution {
    public List<String> removeSubfolders(String[] folder) {
        Set<String> all = new HashSet<>(Arrays.asList(folder));
        List<String> res = new ArrayList<>();
        for (String f : folder) {
            boolean nested = false;
            // every proper prefix that ends just before a slash is a parent path
            for (int i = f.indexOf('/', 1); i > 0 && !nested; i = f.indexOf('/', i + 1)) {
                nested = all.contains(f.substring(0, i));
            }
            if (!nested) {
                res.add(f);
            }
        }
        return res;
    }
}
