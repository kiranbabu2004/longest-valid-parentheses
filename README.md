# Longest Valid Parentheses

A Java 8 solution to find the length of the longest well-formed parentheses
substring in a string containing only `(` and `)`.

## Problem

Given a string `s` containing only opening and closing parentheses, return the
length of its longest valid (well-formed) contiguous substring.

### Examples

| Input | Output |
| --- | ---: |
| `(()` | `2` |
| `)()())` | `4` |
| empty string | `0` |

## Algorithm

The solution stores character indices in a stack. It starts with `-1` as a
sentinel index, representing the position immediately before the current
candidate substring.

- On `(`, push its index.
- On `)`, pop the stack. If it becomes empty, push the current index as the
  boundary for future substrings.
- Otherwise, the valid substring ending at the current character has length
  `current index - stack top`. Track the maximum length.

The sentinel and boundary indices allow the same calculation to handle nested
groups, adjacent valid substrings, and unmatched parentheses.

## Implementation

- **Language:** Java 8
- **Entry point:** `Main.java`
- **Input:** One whitespace-delimited string from standard input. Empty input is
  treated as an empty string.
- **Output:** The integer result only.
- **Approach:** Index stack implemented with `ArrayDeque<Integer>`.

## Complexity

- **Time:** `O(n)`, where `n` is the input length.
- **Space:** `O(n)` in the worst case.

## Run

Compile and run from this directory:

```sh
javac Main.java
java Main
```

Enter the input string and submit end-of-input (Ctrl+D on Linux/macOS, or
Ctrl+Z then Enter on Windows).

Alternatively, pipe input into the program:

```sh
echo ")()())" | java Main
```

### Sample

```text
Input:
)()())

Output:
4
```

## Test cases

| # | Input | Expected output |
| ---: | --- | ---: |
| 1 | `(()` | `2` |
| 2 | `)()())` | `4` |
| 3 | empty input | `0` |
| 4 | `(()())` | `6` |
| 5 | `((((` | `0` |
| 6 | `))))` | `0` |
| 7 | `()(())` | `6` |
| 8 | `()()()` | `6` |
| 9 | `)()(()))` | `6` |

The implementation also supports the maximum input length of 30,000 characters.
