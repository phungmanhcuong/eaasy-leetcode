class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int[] greed = g.clone();
        int[] cookies = s.clone();
        Arrays.sort(greed);
        Arrays.sort(cookies);
        int content = 0;
        int j = cookies.length - 1; // the largest cookie left
        for (int i = greed.length - 1; i >= 0 && j >= 0; i--) { // greediest child first
            if (cookies[j] >= greed[i]) {
                content++;
                j--;
            }
            // otherwise no cookie can satisfy this child: move on to a less greedy one
        }
        return content;
    }
}
