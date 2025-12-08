# Feature Request: Text Character Analysis

We need a small utility that analyzes a text provided by a user and returns a readable summary of character usage.
## Business Requirements

The system should accept a text input and generate a report showing how many times each individual character appears in the text.

The report should start with the original text on the first line.

For each unique character, the report must contain a line in the following format:

> character - count 

Characters must appear in the report in the exact order of their first appearance in the original text.

## Input Validation Rules

* If the input is null, the system must reject the request and inform the caller with a clear exception.
* If the input is empty or contains only whitespace, the system should return the input without modifications.

## Performance Expectations

If the same input text is analyzed more than once, the system should reuse previously calculated results instead of recalculating them. (in memory cache implementation)

## Examples
### 1. hello
```java
hello
"h" - 1
"e" - 1
"l" - 2
"o" - 1
```

### 2. Java
```java
Java
"J" - 1
"a" - 2
"v" - 1
```
