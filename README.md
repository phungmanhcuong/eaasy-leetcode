<h1 align="center">eaasy-leetcode</h1>

<p align="center"><em>LeetCode solutions in Java and Python, each one explained from the background up and judged by LeetCode itself.</em></p>

<p align="center">
  <a href="https://github.com/phungmanhcuong/eaasy-leetcode/actions/workflows/tests.yml"><img src="https://github.com/phungmanhcuong/eaasy-leetcode/actions/workflows/tests.yml/badge.svg" alt="tests"></a>
  <a href="docs/progress.md"><img src="https://img.shields.io/badge/solved-3169%20of%203169-2A6DB2" alt="solved"></a>
  <img src="https://img.shields.io/badge/java-17-E76F00?logo=openjdk&logoColor=white" alt="Java 17">
  <img src="https://img.shields.io/badge/python-3.10%20%7C%203.13-3776AB?logo=python&logoColor=white" alt="Python 3.10 | 3.13">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-Apache--2.0-blue" alt="License: Apache-2.0"></a>
</p>

---

Every problem has its own folder. It holds the solution files exactly as they are pasted into LeetCode, the cases
they are tested with, and a page that explains the problem the way a good teacher would: the background first, then
each approach with the reason it is correct, its cost and when to choose it, and at the end the general form the
problem is one instance of.

<!-- solved -->3169<!-- /solved --> of the <!-- scope -->3,169<!-- /scope --> free algorithm problems are solved so far;
<!-- judged -->165<!-- /judged --> have every approach accepted by LeetCode in both languages.
[Progress and what is missing](docs/progress.md).

## Highlights

| | |
|---|---|
| 🧠 **Background first** | Each page starts with the idea behind the problem, before any code |
| 🔀 **Several approaches** | From the simple reference version to the best one, each with *why it is correct* and *when to choose it* |
| 🧩 **The general form** | Every page ends with the family the problem belongs to and how the same code solves its relatives |
| ☕🐍 **Java and Python** | The same approaches in both languages, under the same file names |
| 📋 **The file is the submission** | Solution files are pasted into LeetCode unchanged: no package line, no test code |
| ✅ **Tested twice** | Shared JSON cases run locally and in CI; LeetCode's own verdict is stored next to each file |
| 🗂️ **Found three ways** | By [number](docs/problems.md), by [topic](docs/by-topic.md), by [pattern](docs/by-pattern.md) |
| 🧭 **A method, not only answers** | [How to solve a problem](docs/approach.md) in six steps, and [problem families](docs/families.md): 11 kinds of question, the words that point to each, and problems that are the same in another form |
| 🧪 **Recipes with planted bugs** | [20 recipes](docs/recipes.md), one tested solution each; a typical bug was planted in each and the page names the cases that caught it |
| 📚 **Techniques and templates** | [33 technique pages](patterns/README.md) in plain words, each listing its problems, and [16 tested templates](lib/README.md) in both languages |
| 🪶 **Nothing to install** | The runners use only the Java and Python standard libraries |

## A 30-second example

Problem 1, Two Sum. The solution is a file you can paste into LeetCode:

<!-- file: problems/0001-two-sum/python/hash_map.py -->
```python
class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        seen = {}  # value -> index of the values seen so far
        for i, x in enumerate(nums):
            if target - x in seen:
                return [seen[target - x], i]
            seen[x] = i
        return []  # the task promises one answer, so this line is not reached
```

The cases it must pass are data, shared by Java and Python:

```json
{
  "check": "any_order",
  "cases": [
    {"name": "example 1", "args": [[2, 7, 11, 15], 9], "expected": [0, 1]},
    {"name": "half of target appears once", "args": [[3, 2, 4, 9], 6], "expected": [1, 2]}
  ]
}
```

Run them:

```console
$ python3 tools/run.py 1
java: 1 problems, 3 files, 21 cases, 0 failed (0.6 s)
python: 1 problems, 3 files, 21 cases, 0 failed (0.0 s)
```

And the [problem page](problems/0001-two-sum/README.md) explains why a hash map is the answer, what the other two
approaches cost, and how the same idea solves 3Sum and Subarray Sum Equals K.

## What a problem page contains

| Section | What it answers |
|---|---|
| The task | What is asked, in one paragraph and in our own words (the statement is linked, not copied) |
| Background | Which idea or data structure the problem is about, and why it applies |
| Approaches | For each: the idea, why it is correct, time and space, when to choose it, the code in both languages |
| The general form | The family of problems this is one member of, and what changes between members |
| Edge cases | The inputs that break a nearly-right solution; each is a case in `cases.json` |
| Related problems | Where to go next |

## Layout

```text
problems/0001-two-sum/
├── README.md        generated page: header, verdicts, notes and code together
├── notes.md         the explanation (written by hand)
├── meta.json        number, title, difficulty, topics, patterns, signature, approaches
├── cases.json       cases shared by both languages
├── judged.json      LeetCode's verdict per file
├── java/hash_map.java
└── python/hash_map.py
docs/                getting started, how it works, the cases format, generated indexes
tools/               runners, page generator, problem list
```

## Documentation

- [Getting started](docs/getting-started.md): run the solutions, read a page, add a problem.
- [How to solve a problem](docs/approach.md): restate, read the limits, brute force, find the repeated work, prove
  it, break it.
- [Problem families](docs/families.md): match a new problem to a solved one by its question, its key words, or its
  disguise.
- [Recipes](docs/recipes.md): 20 common techniques as tested code, each with the bug it is easy to make.
- [How it works](docs/how-it-works.md): the runners, the checks, the judge.
- [The cases format](docs/cases-format.md): every key of `cases.json` and `meta.json`.
- [Techniques](patterns/README.md): the reusable ideas, explained once, with the problems that use each.
- [Templates](lib/README.md): tested building blocks (union-find, Dijkstra, Fenwick tree, KMP, ...) in Java and Python.
- Indexes: [by number](docs/problems.md) · [by topic](docs/by-topic.md) · [by pattern](docs/by-pattern.md) ·
  [progress](docs/progress.md).

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md). Security: [SECURITY.md](SECURITY.md). Licence: [Apache-2.0](LICENSE).
