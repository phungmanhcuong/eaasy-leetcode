class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));
        if (dead.contains("0000") || dead.contains(target)) {
            return -1;
        }
        if (target.equals("0000")) {
            return 0;
        }
        Set<String> front = new HashSet<>(); // the frontier being expanded
        Set<String> other = new HashSet<>(); // the frontier of the opposite search
        front.add("0000");
        other.add(target);
        Set<String> seen = new HashSet<>(dead);
        seen.add("0000");
        seen.add(target);
        int turns = 0;
        while (!front.isEmpty()) {
            if (front.size() > other.size()) { // always grow the smaller side
                Set<String> t = front;
                front = other;
                other = t;
            }
            turns++;
            Set<String> next = new HashSet<>();
            for (String cur : front) {
                char[] wheels = cur.toCharArray();
                for (int w = 0; w < 4; w++) {
                    char saved = wheels[w];
                    for (int step = -1; step <= 1; step += 2) {
                        wheels[w] = (char) ('0' + (saved - '0' + step + 10) % 10);
                        String state = new String(wheels);
                        if (other.contains(state)) {
                            return turns; // the two searches meet
                        }
                        if (seen.add(state)) {
                            next.add(state);
                        }
                    }
                    wheels[w] = saved;
                }
            }
            front = next;
        }
        return -1;
    }
}
