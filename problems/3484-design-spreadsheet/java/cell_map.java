class Spreadsheet {
    private final Map<String, Integer> cells = new HashMap<>(); // only cells that were set

    public Spreadsheet(int rows) {
    }

    public void setCell(String cell, int value) {
        cells.put(cell, value);
    }

    public void resetCell(String cell) {
        cells.remove(cell); // back to 0
    }

    public int getValue(String formula) {
        int plus = formula.indexOf('+');
        return read(formula.substring(1, plus)) + read(formula.substring(plus + 1)); // skip the '='
    }

    private int read(String part) {
        if (Character.isLetter(part.charAt(0))) {
            return cells.getOrDefault(part, 0); // a cell name
        }
        return Integer.parseInt(part); // a number
    }
}
