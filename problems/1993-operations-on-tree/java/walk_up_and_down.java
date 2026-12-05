class LockingTree {
    private final int[] parent;
    private final int[] lockedBy; // 0: not locked; otherwise the user
    private final List<List<Integer>> children = new ArrayList<>();

    public LockingTree(int[] parent) {
        this.parent = parent;
        lockedBy = new int[parent.length];
        for (int i = 0; i < parent.length; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < parent.length; i++) {
            children.get(parent[i]).add(i);
        }
    }

    public boolean lock(int num, int user) {
        if (lockedBy[num] != 0) {
            return false;
        }
        lockedBy[num] = user;
        return true;
    }

    public boolean unlock(int num, int user) {
        if (lockedBy[num] != user) {
            return false; // only the user who locked it can unlock it
        }
        lockedBy[num] = 0;
        return true;
    }

    public boolean upgrade(int num, int user) {
        for (int v = num; v != -1; v = parent[v]) {
            if (lockedBy[v] != 0) {
                return false; // the node itself or an ancestor is locked
            }
        }
        boolean found = false; // unlock every locked descendant
        Deque<Integer> stack = new ArrayDeque<>(children.get(num));
        while (!stack.isEmpty()) {
            int v = stack.pop();
            if (lockedBy[v] != 0) {
                lockedBy[v] = 0;
                found = true;
            }
            stack.addAll(children.get(v));
        }
        if (!found) {
            return false; // needs at least one locked descendant (nothing was changed)
        }
        lockedBy[num] = user;
        return true;
    }
}
