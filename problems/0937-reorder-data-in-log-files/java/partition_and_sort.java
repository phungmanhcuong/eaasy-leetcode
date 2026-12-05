class Solution {
    public String[] reorderLogFiles(String[] logs) {
        List<String> letters = new ArrayList<>();
        List<String> digits = new ArrayList<>();
        for (String log : logs) {
            char first = log.charAt(log.indexOf(' ') + 1); // first character after the identifier
            if (Character.isDigit(first)) {
                digits.add(log);
            } else {
                letters.add(log);
            }
        }
        letters.sort((a, b) -> {
            int sa = a.indexOf(' ');
            int sb = b.indexOf(' ');
            int byContent = a.substring(sa + 1).compareTo(b.substring(sb + 1));
            return byContent != 0 ? byContent : a.substring(0, sa).compareTo(b.substring(0, sb));
        });
        letters.addAll(digits); // digit-logs keep their original order
        return letters.toArray(new String[0]);
    }
}
