# Lab-Assignment-8-Composite-Design-Pattern

## Overview

This system models New Era University's structure using the **Composite Design Pattern**. It lets you treat individual people (teachers, students) and groups (colleges, departments) through one shared interface — so the same methods work on any unit, from a single student up to the whole university.

## Requirements

- **Hierarchy** — A College can contain Departments, Teachers, Students, and other Colleges. A Department can contain Teachers and Students.
- **Student count** — Any unit reports its total student count, including all nested sub-units.
- **Display** — Any unit can print a formatted, indented summary of everything it contains.
- **Budget** — Each unit calculates its own budget using these rules:

| Unit | Budget Rule |
|---|---|
| Teacher | `+ salary` |
| Student | `− tuition fee` |
| Department | Sum of teacher salaries − sum of student tuition fees |
| College | Sum of all child budgets, recursively |

## UML Class Diagram

![Composite UMl](uml-placeholder.png)
