# How it works

## One folder, four kinds of file

| File | Written by | Purpose |
|---|---|---|
| `java/*.java`, `python/*.py` | hand | One approach per file, exactly as it is pasted into LeetCode |
| `cases.json` | hand | The cases, shared by both languages |
| `notes.md`, `meta.json` | hand | The explanation and the facts about the problem |
| `README.md`, `judged.json` | tools | The page you read; LeetCode's verdicts |

How the files feed the pages, the tests and the judge:

```mermaid
flowchart LR
    notes[notes.md] --> gen[tools/gen_docs.py]
    meta[meta.json] --> gen
    sol[java/ and python/ solutions] --> gen
    judged[judged.json] --> gen
    recipes[docs/data/recipes.json] --> gen
    gen --> pages[problem README.md, docs/*.md, patterns/*.md]
    cases[cases.json] --> run[tools/run.py]
    sol --> run
    run --> result[pass / FAIL lines]
    sol --> lc[LeetCode judge] --> judged
    recipes --> check[tools/check_recipes.py] --> caught[docs/data/recipes-caught.json] --> gen
```

Keeping the solution file identical to the submission is the main rule. Nothing is copied, wrapped or renamed
between the test and the judge, so what was tested is what was accepted.

## The runners

`tools/run.py` builds a list of jobs (one per solution file), hands it to a harness per language, and compares the
answers itself. Because the comparison is in one place, Java and Python are held to exactly the same cases.

```text
cases.json ─┐
meta.json ──┼─> run.py ──jobs──> Harness.java   ──answers──┐
solution ───┘            └─────> py_harness.py ──answers──┴─> run.py compares, prints FAIL lines
```

**Java.** `tools/harness/Harness.java` compiles each file in memory with the JDK's own compiler, adds what LeetCode
provides (`java.util.*`, `ListNode`, `TreeNode`), and loads it in its own class loader, so hundreds of classes named
`Solution` live side by side. Arguments are converted from JSON by looking at the method's parameter types.

**Python.** `tools/harness/py_harness.py` executes each file in a fresh namespace that holds what LeetCode provides
(`List`, `Optional`, `collections`, `heapq`, `ListNode`, `TreeNode`, …).

Both run each case with a time limit, give every case its own copy of the arguments, and report an exception or a
timeout as a failed case, not as a crash of the run.

## The checks

| Check | Command | Fails when |
|---|---|---|
| Solutions | `python3 tools/run.py` | a case gives a wrong answer, an exception or a timeout; a file does not compile |
| Pages | `python3 tools/gen_docs.py --check` | a generated page is stale, a link is broken, a code block in the README differs from its file |

GitHub Actions runs both on every push.

## The judge

Local cases show that a solution handles the inputs we thought of. LeetCode's judge has many more, including the
large ones that separate O(n) from O(n²). So each file is also submitted to LeetCode, and the verdict is stored in
`judged.json` and shown on the problem page (✅ with the runtime, or the failing status).

A problem counts as **judged** when every approach is accepted in both languages. An approach marked
`"judge": "slow"` in `meta.json` is a reference version that is known to exceed the time limit; it is kept for
teaching and for local comparison and is not counted.

> [!NOTE]
> Runtimes reported by LeetCode vary from run to run and are shown only as a rough guide.

## What is not covered

Paid-only problems (their statements are not public) and the categories that have no Java or Python function to
write (Database, Shell, Concurrency, JavaScript, pandas). The numbers are on the [progress page](progress.md).
