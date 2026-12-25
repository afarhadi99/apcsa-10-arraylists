# AP CSA — Assignment 10: ArrayLists
**Growing lists, wrapper classes, traversals, and removing without skipping. Sessions 56-60.**

Yeshivah of Flatbush · AP Computer Science A · 2026-27

---

## How to work

1. **Fork** this repo to your own account (Fork button, top right).
2. Open your fork in a **Codespace** (green Code button > Codespaces tab > Create codespace on main).
3. Do the exercise in class, then the homework. **Commit with a real message** and push.
4. Submit the URL of **your fork** (it must have your username in it) in Google Classroom.
5. Stop your Codespace when you are done.

## Exercises

| Session | File | Type | Name |
|---|---|---|---|
| S56 | `src/GroceryList.java` | Classwork | GroceryList |
| S56 | `src/PlaylistBasics.java` | Homework | PlaylistBasics |
| S57 | `src/PlaylistManager.java` | Classwork | PlaylistManager |
| S57 | `src/TaskQueue.java` | Homework | TaskQueue |
| S58 | `src/ScoreBook.java` | Classwork | ScoreBook |
| S58 | `src/WrapperPractice.java` | Homework | WrapperPractice |
| S59 | `src/ScoreAnalyzer.java` | Classwork | ScoreAnalyzer: FRQ 3 practice |
| S59 | `src/FilterPractice.java` | Homework | FilterPractice |
| S60 | `exercises/Code-Review-3.md` | Classwork | Peer Code Review #3 |
| S60 | `exercises/Unit6-Review.md` | Homework | Unit 6 Review |

## Traps to watch for

- **size(), get(i), add(e)** for lists. **length, [i]** for arrays.
- **Removing shifts everything after it.** Loop backward when you remove.
- **Compare Integer objects with equals,** not ==.
- **remove(1) removes index 1.** remove(Integer.valueOf(1)) removes the value 1.

Slides for every session are in the [apcsa-slides](https://github.com/afarhadi99/apcsa-slides) repo.
