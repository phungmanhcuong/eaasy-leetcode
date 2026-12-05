# Changelog

All notable changes to this project are documented here. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [Unreleased]

### Added
- The structure: one folder per problem with solution files in Java and Python exactly as LeetCode takes them, shared
  cases in `cases.json`, and an explanation in `notes.md` (background, each approach, the general form).
- Runners for both languages with no dependencies (`tools/run.py`), a page generator with a staleness and link check
  (`tools/gen_docs.py`), and GitHub Actions.
- The first 10 problems, one of each input shape: 1, 2, 4, 15, 20, 26, 94, 104, 146, 189.

### Removed
- The empty Maven skeleton (`pom.xml`, `Main.java`).
