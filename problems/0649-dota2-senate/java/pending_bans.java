class Solution {
    public String predictPartyVictory(String senate) {
        List<Character> alive = new ArrayList<>();
        for (char c : senate.toCharArray()) {
            alive.add(c);
        }
        int banR = 0; // bans already issued against Radiant senators who have not been reached yet
        int banD = 0;
        while (true) {
            List<Character> next = new ArrayList<>();
            for (char c : alive) {
                if (c == 'R') {
                    if (banR > 0) {
                        banR--; // this senator loses the right to act
                    } else {
                        banD++; // acts: bans the next Dire senator in turn order
                        next.add(c);
                    }
                } else {
                    if (banD > 0) {
                        banD--;
                    } else {
                        banR++;
                        next.add(c);
                    }
                }
            }
            if (!next.contains('R')) {
                return "Dire";
            }
            if (!next.contains('D')) {
                return "Radiant";
            }
            alive = next;
        }
    }
}
