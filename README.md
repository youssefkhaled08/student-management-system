# Student Management System

A small student management system written in pure Java, with no frameworks. I built it to check my core Java skills before moving on to Spring Boot.

## What it covers

- OOP and encapsulation (private fields, constructors, getters, `toString`)
- Collections (`HashMap` as an in-memory store)
- Streams and lambdas (filtering students by GPA)
- Custom checked exceptions (`throws` / `try-catch`)
- Method references (`System.out::println`)

## Classes

| Class | Responsibility |
|---|---|
| `Student` | Data class holding `id`, `name` and `gpa` |
| `StudentNotFoundException` | Checked exception thrown when a student id doesn't exist |
| `StudentRepository` | Stores students in a `HashMap` keyed by id, with add / get / get all / honors / delete operations |
| `Main` | Runs every repository method and prints the results |

## How to run

Requirements: JDK 25, Maven.

From IntelliJ: open the project and run `Main`.

From the terminal:

```bash
mvn compile
java -cp target/classes io.github.youssefkhaled08.Main
```

## Sample output

```
All students:
Student{id=1, name='Alice', gpa=3.9}
Student{id=2, name='Bob', gpa=3.2}
Student{id=3, name='Charlie', gpa=3.7}
Student{id=4, name='Dina', gpa=2.8}
Student{id=5, name='Eli', gpa=3.5}

Honors students (GPA >= 3.5):
Student{id=1, name='Alice', gpa=3.9}
Student{id=3, name='Charlie', gpa=3.7}
Student{id=5, name='Eli', gpa=3.5}

Found: Student{id=2, name='Bob', gpa=3.2}
Caught expected error: Student with id 999 not found
```

`HashMap` doesn't guarantee order, so the "All students" list can print in a different order.

## Design decisions

- **`id` is `final` and has no setter.** The id is the `HashMap` key, so changing it after a student is added would leave the student stored under the old key, and lookups by the new id would fail.
- **`StudentNotFoundException` is a checked exception.** The compiler forces every caller of `getStudentById` and `deleteStudent` to handle the missing-student case explicitly.
- **The repository throws, and the caller catches.** The repository detects the missing student; `Main` decides what to do about it.
- **`getAllStudents()` returns a copy.** `map.values()` is a live view of the map, so returning a new `ArrayList` stops callers from changing the repository's data.
- **`deleteStudent` uses the return value of `remove()`.** Removing and checking for existence happen in one map operation instead of two.
