# Second Largest Unique Number – DSA Solution

## 🧠 Problem Statement
Given an array of integers, return the **second largest unique** number.  
If it doesn’t exist, return **-1**.

### Example
| Input | Output |
|-------|--------|
| [3, 5, 2, 5, 6, 6, 1] | 5 |
| [7, 7, 7] | -1 |

---

## 💡 Approach

We solve the problem in **one pass (O(n))** while keeping track of:

- `largest` → the biggest unique number
- `secondLargest` → the second biggest unique number

### Steps:
1. Initialize `largest` and `secondLargest` as null.
2. Loop through each number:
   - If the number is greater than `largest`, update both.
   - If number is unique and lies between `largest` and `secondLargest`, update secondLargest.
3. After the loop, return `secondLargest` or `-1` if not found.

This avoids sorting and ensures better than O(n²) complexity.

---

## ⏱️ Time & Space Complexity

| Type | Complexity |
|------|------------|
| **Time Complexity** | O(n) – single pass |
| **Space Complexity** | O(1) – constant extra space |

---

## 🧪 Sample Input / Output

### Sample 1
```java
Input: [3, 5, 2, 5, 6, 6, 1]
Output: 5

### Sample 2
Input: [7, 7, 7]
Output: -1
