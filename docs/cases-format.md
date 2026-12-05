# The cases format

Reference for the two data files of a problem: `cases.json` (what the solutions must answer) and `meta.json` (what
the problem is).

## cases.json

```json
{
  "check": "exact",
  "result": "return",
  "timeout_ms": 10000,
  "cases": [
    {"name": "example 1", "args": [[2, 7, 11, 15], 9], "expected": [0, 1]}
  ]
}
```

### Top-level keys

| Key | Default | Meaning |
|---|---|---|
| `cases` | required | The list of cases |
| `check` | `"exact"` | How the answer is compared with `expected`, see below |
| `result` | from the signature | Which value is the answer, see below |
| `timeout_ms` | `10000` | Time limit for one case |

### Keys of a case

| Key | Meaning |
|---|---|
| `name` | Shown when the case fails. Say what the case is for: `"carry runs past the end"` |
| `args` | The arguments, in the order of the method's parameters |
| `expected` | The answer |
| `accept` | Instead of `expected`: a list of answers, any of which is right |
| `skip` | Approach file names that do not run this case, e.g. `["brute_force"]` for a large input |
| `ops` | Design problems only: the constructor name followed by the method names; `args` then holds one argument list per call and `expected` one value per call (`null` for the constructor and for methods that return nothing) |

### check

| Value | Two answers are equal when |
|---|---|
| `exact` | they are the same JSON value |
| `any_order` | they are lists with the same items in any order |
| `any_order_deep` | as `any_order`, and the inner lists may be in any order too (3Sum, Group Anagrams) |
| `float` | numbers differ by at most 1e-5, absolute or relative; lists are compared item by item |
| `custom` | `check.py` in the problem folder says so: `def check(args, expected, actual) -> bool` |

### result

| Value | The answer is |
|---|---|
| `return` | the return value (the default) |
| `arg:N` | argument `N` after the call, for methods that work in place. This is the default when the method returns nothing |
| `prefix:N` | `{"k": return value, "items": the first k items of argument N}`, for problems like Remove Duplicates from Sorted Array |

### How values are written

| LeetCode type | JSON | Example |
|---|---|---|
| integer, long, double, boolean, string | the JSON value | `7`, `2.5`, `true`, `"abc"` |
| character | a one-character string | `"a"` |
| `T[]`, `list<T>` | a list | `[[1, 2], [3]]` |
| `ListNode` | the list of values, head first | `[2, 4, 3]` |
| `TreeNode` | level order with `null` for a missing child, as LeetCode prints trees | `[1, null, 2, 3]` |

### Examples

A linked list in and out:

```json
{"name": "final carry only", "args": [[5], [5]], "expected": [0, 1]}
```

A design problem:

```json
{"name": "capacity 1",
 "ops": ["LRUCache", "put", "get", "put", "get", "get"],
 "args": [[1], [2, 1], [2], [3, 2], [2], [3]],
 "expected": [null, null, 1, null, -1, 2]}
```

An in-place problem with a returned length (`"result": "prefix:0"` at the top level):

```json
{"name": "all equal", "args": [[2, 2, 2, 2]], "expected": {"k": 1, "items": [2]}}
```

## Problems with special inputs: adapters

A few problems cannot describe their input as plain values: a linked list with a cycle, two lists that share a
tail, nodes with random pointers, a graph, a tree with `next` pointers. For these the problem folder holds two
more kinds of file, one per language:

| File | Purpose |
|---|---|
| `java/_support.java`, `python/_support.py` | The node class LeetCode defines for this problem (for example `Node` with `random`) |
| `java/_adapter.java`, `python/_adapter.py` | Builds the structure from the case's `args`, calls the solution, and returns a plain value |

The adapter is `class Adapter { static Object run(List<Object> args) }` in Java and `def run(args)` in Python. The
value it returns is compared with `expected` like any other answer. Adapters also check what a plain comparison
cannot see, for example that a deep copy shares no node with the original; a violated rule is returned as an
error text, which then fails the comparison.

Example (problem 141, Linked List Cycle): `"args": [[3, 2, 0, -4], 1]` means the values and the index the tail
links back to; the adapter builds the cycle and passes only the head to `hasCycle`.

Files whose name starts with `_` are never treated as solutions.

## meta.json

`tools/new_problem.py` writes everything except `patterns` and `approaches`.

| Key | Meaning |
|---|---|
| `id`, `slug`, `title`, `difficulty`, `topics` | From LeetCode's public problem list |
| `signature` | LeetCode's description of the method: name, parameter types, return type; for a design problem the class, its constructor and methods |
| `patterns` | The reusable ideas the solutions use; they build [the pattern index](by-pattern.md) |
| `approaches` | One entry per approach, best first |

An approach:

```json
{"file": "hash_map", "name": "Hash map, one pass", "time": "O(n)", "space": "O(n)"}
```

| Key | Meaning |
|---|---|
| `file` | File name without extension; `java/<file>.java` and `python/<file>.py` must both exist |
| `name` | Title shown in tables |
| `time`, `space` | Complexity |
| `judge` | Optional. `"slow"`: a reference version that is correct but exceeds LeetCode's time limit; it is tested locally and not counted as an open verdict |

## notes.md

Plain Markdown with these sections, in this order: `## The task`, `## Background`, `## Approaches` (one `###` per
approach, numbered as in `meta.json`), `## The general form`, `## Edge cases`, `## Related problems`.

A line `<!-- code: hash_map -->` is replaced in the generated README by the Java and Python files of that approach.

## judged.json

Written by the judge tool, one entry per solution file:

```json
{"java/hash_map": {"status": "Accepted", "runtime": "2 ms", "memory": "45.1 MB", "date": "2026-12-05"}}
```
