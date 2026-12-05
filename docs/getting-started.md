# Getting started

## 1. Get the code

```bash
git clone https://github.com/phungmanhcuong/eaasy-leetcode && cd eaasy-leetcode
```

You need Java 17 or newer (`java -version`) and Python 3.10 or newer. There is nothing to install.

## 2. Run the solutions

```bash
python3 tools/run.py              # everything
python3 tools/run.py 15           # one problem
python3 tools/run.py --lang java --from 1 --to 200
```

Each line of output is one language:

```console
java: 10 problems, 25 files, 203 cases, 0 failed (0.9 s)
python: 10 problems, 25 files, 203 cases, 0 failed (0.1 s)
```

A failing case names the file, the case and both values:

```console
FAIL 0002-add-two-numbers/java/iterative [final carry only]: expected [0, 1] got [0]
```

## 3. Read a problem

Open `problems/<number>-<name>/README.md`, for example [Two Sum](../problems/0001-two-sum/README.md). Find a problem
by [number](problems.md), [topic](by-topic.md) or [pattern](by-pattern.md).

A good way to use a page:

1. Read **The task** and try the problem yourself.
2. Read **Background**. If the idea is new, stop here and try again.
3. Read the approaches in order. The last lines of each, *Choose it when*, are the part to remember.
4. Read **The general form**, then solve one of the related problems without looking.

## 4. Try your own solution

Put your file next to the others and run the problem:

```text
problems/0001-two-sum/python/mine.py      # class Solution, exactly as on LeetCode
```

```bash
python3 tools/run.py 1
```

Every file in `java/` and `python/` is picked up; no registration is needed. Files whose name starts with `_` are
skipped.

## 5. Add a problem

```bash
python3 tools/new_problem.py 42
```

This creates the folder and `meta.json` (number, title, difficulty, topics and the method signature, from LeetCode's
public problem list). Add `cases.json`, `notes.md` and the solution files, list the approaches in `meta.json`, then:

```bash
python3 tools/run.py 42
python3 tools/gen_docs.py
```

> [!NOTE]
> `README.md` inside a problem folder is generated from `notes.md`, `meta.json` and the solution files. Edit those,
> not the README.

## Next

- [How it works](how-it-works.md): what the runners do and how verdicts are stored.
- [The cases format](cases-format.md): all keys, with examples for lists, trees, design problems and in-place
  problems.
