# Contributing

Thanks for helping. The most useful things to send are a failing case for an existing solution, a clearer
explanation, or a problem that is still [missing](docs/progress.md).

## Set up

```bash
git clone https://github.com/phungmanhcuong/eaasy-leetcode && cd eaasy-leetcode
```

You need Java 17 or newer and Python 3.10 or newer. There is nothing to install: the tools use the standard
libraries only.

## Check your change

```bash
python3 tools/run.py              # every solution against its cases, Java and Python
python3 tools/run.py 15 146       # only some problems
python3 tools/gen_docs.py         # rebuild the generated pages
python3 tools/gen_docs.py --check # what CI runs: stale pages, broken links
```

## Rules for changes

- **A case first.** A fix comes with a case in `cases.json` that fails without it.
- **The committed file is the judged file.** A solution file holds exactly what is pasted into LeetCode: no
  `package` line, no imports that LeetCode does not need, no test code.
- **Java and Python together.** Each approach exists in both languages under the same file name.
- **Explain, do not paste.** `notes.md` says what the background is, why the approach is correct, what it costs and
  when to choose it. The statement itself is linked, never copied.
- **No generated file by hand.** `problems/*/README.md` and the index pages in `docs/` are written by
  `tools/gen_docs.py`.

## Adding a problem

```bash
python3 tools/new_problem.py 42   # creates problems/0042-trapping-rain-water/ with meta.json
```

Then add `cases.json`, `notes.md`, the solution files under `java/` and `python/`, and list the approaches in
`meta.json`. The format of each file is in [docs/cases-format.md](docs/cases-format.md).
