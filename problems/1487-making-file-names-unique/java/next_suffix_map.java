class Solution {
    public String[] getFolderNames(String[] names) {
        Map<String, Integer> next = new HashMap<>(); // name -> the next suffix number worth trying
        String[] res = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            String name = names[i];
            String chosen = name;
            if (next.containsKey(name)) {
                int k = next.get(name);
                while (next.containsKey(name + "(" + k + ")")) {
                    k++; // this suffix is already taken
                }
                chosen = name + "(" + k + ")";
                next.put(name, k + 1); // start here next time: lower numbers are all taken
            }
            next.put(chosen, 1);
            res[i] = chosen;
        }
        return res;
    }
}
