# Java String Important Interview Questions & Practice

A structured interview revision guide and practice collection covering core **Java `String`** problems from the `com.pratice` package.

## Repository Files Overview
- `Anagram.java` — Checks whether two strings contain the exact same characters with the same frequency.
- `Firstuniqueword.java` — Finds the first non-repeating / unique word in a string or word list.
- `Frequencycharacter.java` — Counts how many times each character appears in a string.
- `LargestOfWord.java` — Finds the longest word in a sentence or string array.
- `Main.java` — Entry/runner or helper class used during practice.
- `ReverseString.java` — Reverses a string (character-by-character or word-wise).
- `StringComparsion.java` — Compares strings (`==` vs `.equals()` / `.equalsIgnoreCase()` / `compareTo()`).
- `StringDemo.java` — Demonstrates core `String` methods, immutability, and behavior.

---

## Quick Interview Patterns (How to Approach Questions)

### 1. Anagram Check (`Anagram.java`)
- **Problem:** Two strings are anagrams if they have the same characters in any order (e.g., `"listen"` and `"silent"`).
- **Approach:** Normalize case (`toLowerCase()`), convert to `char[]` (`toCharArray()`), sort both arrays (`Arrays.sort()`), and compare with `Arrays.equals()`.
- **Watch Out For:** Case differences (`Listen` vs `silent`), spaces/punctuation if sentences are given, and length mismatch.

### 2. Character Frequency (`Frequencycharacter.java`)
- **Problem:** Count occurrences of characters in a string (or compress repeated adjacent characters).
- **Approach:** Track counts using a frequency array, `HashMap<Character, Integer>`, or adjacent character comparison with a counter.
- **Watch Out For:** Lowercase vs uppercase handling and making sure the last group/character is not missed.

### 3. First Unique Word (`Firstuniqueword.java`)
- **Problem:** Find the first word that appears only once in a given input.
- **Approach:** Split text into words (`split("\\s+")`), record word counts in order (`LinkedHashMap` or frequency count), and return the first word with count `1`.
- **Watch Out For:** Case sensitivity (`The` vs `the`) and punctuation attached to words.

### 4. Largest Word (`LargestOfWord.java`)
- **Problem:** Find the word with the maximum length in a sentence.
- **Approach:** Split the sentence by spaces, iterate through words, and update `largest` whenever `word.length() > largest.length()`.
- **Watch Out For:** Empty strings or multiple words tied for the maximum length.

### 5. Reverse String (`ReverseString.java`)
- **Problem:** Reverse characters in a string or reverse word order.
- **Approach:** Loop backward from `str.length() - 1` down to `0` (or use `StringBuilder.reverse()`).
- **Watch Out For:** Off-by-one index errors (`length() - 1`, not `length()`).

### 6. String Comparison & Basics (`StringComparsion.java`, `StringDemo.java`)
- **Key Concept:** `==` checks **reference (memory address)**, whereas `.equals()` checks **actual character content**. Strings in Java are **immutable** (operations like `toLowerCase()` or `concat()` return a new `String` unless reassigned).

---

## How to Run
1. Open the project in [Eclipse IDE](https://www.cse.sc.edu/~shephejj/csce145/HowToSubmitCode.html?utm_source=chatgpt.com).
2. Open any file under `src/com.pratice` and run it as a **Java Application**.
