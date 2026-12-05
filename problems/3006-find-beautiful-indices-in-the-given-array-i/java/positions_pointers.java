class Solution {
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        List<Integer> pa = starts(s, a);
        List<Integer> pb = starts(s, b);
        List<Integer> res = new ArrayList<>();
        int j = 0;
        for (int i : pa) {
            while (j < pb.size() && pb.get(j) < i - k) {
                j++; // too far to the left for this i (and every later i)
            }
            if (j < pb.size() && pb.get(j) <= i + k) {
                res.add(i);
            }
        }
        return res;
    }

    private List<Integer> starts(String s, String p) {
        List<Integer> res = new ArrayList<>();
        for (int i = s.indexOf(p); i >= 0; i = s.indexOf(p, i + 1)) {
            res.add(i);
        }
        return res;
    }
}
