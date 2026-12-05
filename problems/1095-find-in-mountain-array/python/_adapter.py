def run(args):
    """args: [mountain array, target]. Returns the index found, or a message after more than 100 calls to get."""
    values, target = args
    mountain = MountainArray(values)
    index = Solution().findInMountainArray(target, mountain)
    if mountain.calls > 100:
        return f"too many calls to get: {mountain.calls}"
    return index
