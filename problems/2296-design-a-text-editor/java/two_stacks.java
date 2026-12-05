class TextEditor {
    private final StringBuilder left = new StringBuilder(); // text before the cursor
    private final StringBuilder right = new StringBuilder(); // text after the cursor, stored backwards

    public TextEditor() {
    }

    public void addText(String text) {
        left.append(text);
    }

    public int deleteText(int k) {
        int d = Math.min(k, left.length());
        left.setLength(left.length() - d);
        return d;
    }

    public String cursorLeft(int k) {
        for (int i = 0; i < k && left.length() > 0; i++) {
            right.append(left.charAt(left.length() - 1)); // move one letter across the cursor
            left.setLength(left.length() - 1);
        }
        return lastTen();
    }

    public String cursorRight(int k) {
        for (int i = 0; i < k && right.length() > 0; i++) {
            left.append(right.charAt(right.length() - 1));
            right.setLength(right.length() - 1);
        }
        return lastTen();
    }

    private String lastTen() {
        return left.substring(Math.max(0, left.length() - 10)); // up to 10 letters left of the cursor
    }
}
