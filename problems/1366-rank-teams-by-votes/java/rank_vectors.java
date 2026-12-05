class Solution {
    public String rankTeams(String[] votes) {
        int positions = votes[0].length();
        int[][] count = new int[26][positions]; // count[team][p]: votes placing the team at position p
        for (String v : votes) {
            for (int p = 0; p < positions; p++) {
                count[v.charAt(p) - 'A'][p]++;
            }
        }
        List<Character> teams = new ArrayList<>();
        for (char c : votes[0].toCharArray()) {
            teams.add(c);
        }
        teams.sort((a, b) -> {
            for (int p = 0; p < positions; p++) {
                if (count[a - 'A'][p] != count[b - 'A'][p]) {
                    return count[b - 'A'][p] - count[a - 'A'][p]; // more votes at this position wins
                }
            }
            return a - b; // still tied: alphabetical
        });
        StringBuilder sb = new StringBuilder();
        for (char c : teams) {
            sb.append(c);
        }
        return sb.toString();
    }
}
