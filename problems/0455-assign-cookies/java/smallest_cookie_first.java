class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int[] greed = g.clone();
        int[] cookies = s.clone();
        Arrays.sort(greed);
        Arrays.sort(cookies);
        int child = 0; // children before this index are content
        for (int j = 0; j < cookies.length && child < greed.length; j++) {
            if (cookies[j] >= greed[child]) {
                child++; // the smallest remaining cookie that is big enough goes to the least greedy child
            }
            // otherwise this cookie is too small for every remaining child: skip it
        }
        return child;
    }
}
