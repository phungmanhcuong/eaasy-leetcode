class Solution {
    private final Set<String> found = new HashSet<>();

    public int numTilePossibilities(String tiles) {
        build(tiles.toCharArray(), new boolean[tiles.length()], new StringBuilder());
        return found.size();
    }

    private void build(char[] tiles, boolean[] used, StringBuilder current) {
        if (current.length() > 0) {
            found.add(current.toString()); // duplicates collapse in the set
        }
        for (int i = 0; i < tiles.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            current.append(tiles[i]);
            build(tiles, used, current);
            current.deleteCharAt(current.length() - 1);
            used[i] = false;
        }
    }
}
