# Java Full Stack Course — Java Fundamentals

A collection of Java programs written as part of a full stack development course. The files progress from basic syntax all the way through object-oriented programming, data structures, algorithms, and file I/O — covering the core Java concepts you'd encounter in a beginner-to-intermediate curriculum.

---

## Topics Covered

### 1. Basics & Syntax
| File | Description |
|------|-------------|
| `HelloWorld.java` | Entry point — prints a greeting using a separate `Greetings` class |
| `Greetings.java` | Simple class with a `hello()` method |
| `Primitives.java` | String manipulation, splitting sentences, and working with arrays |

### 2. Operators & Control Flow
| File | Description |
|------|-------------|
| `Logic_Operators.java` | Demonstrates `&&`, `\|\|`, `!`, and operator precedence |
| `Grading.java` | if/else chain that converts a numeric score to a letter grade |
| `GradeConverter.java` | switch statement that maps letter grades (A–F) to numeric values |
| `Seasons.java` | switch statement that maps month numbers to seasons |
| `DivisibleNumbers.java` | Finds numbers from 30–60 divisible by 3 or 4 but not both (XOR logic) |

### 3. Loops & Iteration
| File | Description |
|------|-------------|
| `iteration.java` | for loops, while loops, and break statements |
| `MyCollections.java` | Iterating lists with `Iterator`, enhanced for loop, and index-based loop |

### 4. Methods & Math
| File | Description |
|------|-------------|
| `MyMath.java` | Static method to calculate the area of a triangle |
| `MathFunctions.java` | User input to compute `Math.log()` and `Math.sqrt()` |
| `Hexagon.java` | Calculates the area of a regular hexagon using `Math.pow()` and `Math.tan()` |
| `Fut.java` | Calculates future value using compound interest formula |

### 5. Algorithms
| File | Description |
|------|-------------|
| `fibonacciSeries.java` | Generates a Fibonacci sequence up to N terms |
| `PrimeNumber.java` | Checks whether a given number is prime |

### 6. Date & Time
| File | Description |
|------|-------------|
| `Date.java` | Gets the current month using `java.time.LocalDate` |
| `Calendar.java` | Renders a formatted monthly calendar in the terminal using `java.time` |

### 7. Collections & Data Structures
| File | Description |
|------|-------------|
| `Collections.java` | ArrayList creation and sorting with `java.util.Collections.sort()` |
| `MyCollections.java` | Extended ArrayList usage with multiple iteration patterns |
| `Maps.java` | `LinkedHashMap` for storing and retrieving key-value address data |

### 8. Object-Oriented Programming
| File | Description |
|------|-------------|
| `Person.java` | Interface definition with a `getName()` contract |
| `User.java` | Class implementing `Person`, with `name` and `grade` fields |
| `UserService.java` | Service class managing a `HashMap` of `User` objects |
| `TestUserLogin.java` | Tests `User` instantiation and getter methods |
| `mammal.java` | Base class with a private `hairOrFur` field and getter |
| `Lion.java` | Subclass of `mammal` that adds a `roar()` method |
| `TestInheritance.java` | Demonstrates inheritance — `Lion` inherits from `mammal` |

### 9. Applied Mini-Projects
| File | Description |
|------|-------------|
| `Interest_Finder.java` | Menu-driven calculator for simple interest (P, R, T, or SI) |
| `VoucherGenerator.java` | Generates unique random alphanumeric voucher codes using `HashSet` |

### 10. File I/O (CRUD)
| File | Description |
|------|-------------|
| `fileReader.java` | Full CRUD operations on a `Student.txt` file via a console menu |
| `InventoryReader.java` | Full CRUD operations on an `Inventory.txt` file via a console menu |

---

## Concepts at a Glance

- Primitive types, Strings, and Arrays
- Conditional logic (`if/else`, `switch`)
- Loops (`for`, `while`, `break`)
- Static methods and reusable functions
- Java Math library (`Math.sqrt`, `Math.log`, `Math.pow`, `Math.tan`)
- User input via `Scanner` and `BufferedReader`
- `java.time` API (`LocalDate`, `DayOfWeek`, `Month`)
- Collections framework (`ArrayList`, `HashMap`, `LinkedHashMap`, `HashSet`)
- Object-Oriented Programming (classes, interfaces, inheritance, encapsulation)
- File I/O with `Scanner`, `FileWriter`, `BufferedWriter`, and `PrintWriter`

---

## How to Run

Each file is a standalone program with its own `main` method. Compile and run individually:

```bash
javac HelloWorld.java
java HelloWorld
```

Some programs prompt for user input — just follow the on-screen instructions.

---

## Requirements

- Java 8 or higher (uses `java.time` API introduced in Java 8)
