/** Stand-in for LeetCode's NestedInteger: holds either one integer or a list of NestedInteger. */
class NestedInteger {
    private Integer value;
    private List<NestedInteger> list;

    public NestedInteger() {
        list = new ArrayList<>();
    }

    public NestedInteger(int value) {
        this.value = value;
    }

    public boolean isInteger() {
        return value != null;
    }

    public Integer getInteger() {
        return value;
    }

    public void setInteger(int value) {
        this.value = value;
        this.list = null;
    }

    public void add(NestedInteger ni) {
        if (list == null) {
            list = new ArrayList<>();
            value = null;
        }
        list.add(ni);
    }

    public List<NestedInteger> getList() {
        return list == null ? new ArrayList<>() : list;
    }
}
