class SQL {
    private final Map<String, Integer> columns = new HashMap<>();
    private final Map<String, Integer> nextId = new HashMap<>(); // ids are never reused
    private final Map<String, TreeMap<Integer, List<String>>> rows = new HashMap<>();

    public SQL(List<String> names, List<Integer> columns) {
        for (int i = 0; i < names.size(); i++) {
            this.columns.put(names.get(i), columns.get(i));
            nextId.put(names.get(i), 1);
            rows.put(names.get(i), new TreeMap<>());
        }
    }

    public boolean ins(String name, List<String> row) {
        if (!columns.containsKey(name) || columns.get(name) != row.size()) {
            return false; // no such table, or the wrong number of columns
        }
        int id = nextId.get(name);
        nextId.put(name, id + 1);
        rows.get(name).put(id, new ArrayList<>(row));
        return true;
    }

    public void rmv(String name, int rowId) {
        if (rows.containsKey(name)) {
            rows.get(name).remove(rowId); // nothing happens if the row is not there
        }
    }

    public String sel(String name, int rowId, int columnId) {
        if (!rows.containsKey(name)) {
            return "<null>";
        }
        List<String> row = rows.get(name).get(rowId);
        if (row == null || columnId < 1 || columnId > row.size()) {
            return "<null>";
        }
        return row.get(columnId - 1); // columns are numbered from 1
    }

    public List<String> exp(String name) {
        List<String> out = new ArrayList<>();
        if (!rows.containsKey(name)) {
            return out;
        }
        for (Map.Entry<Integer, List<String>> e : rows.get(name).entrySet()) { // in increasing id order
            out.add(e.getKey() + "," + String.join(",", e.getValue()));
        }
        return out;
    }
}
