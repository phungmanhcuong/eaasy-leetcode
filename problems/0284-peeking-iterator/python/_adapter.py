def run(args):
    """args: [values of the underlying iterator, operations]. Returns the result of every operation."""
    nums, ops = args
    it = PeekingIterator(Iterator(nums))
    out = []
    for op in ops:
        if op == "next":
            out.append(it.next())
        elif op == "peek":
            out.append(it.peek())
        else:
            out.append(it.hasNext())
    return out
