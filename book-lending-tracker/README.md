# My Bookshelf — Book Lending Tracker

A small Java console project to manage my own bookshelf. Friends often borrow my books and I forget who took which book — this tracker keeps that record, with the borrower's name and the return due date.

## Features

- Add a book to the shelf
- Show all books with status (available, or who has it and the due date)
- Search by title or author
- Lend a book with borrower name and due date, and return it
- Show overdue books (due date before today)
- Sort books by title

## Concepts used

- Classes and objects
- Encapsulation
- `ArrayList`
- Loops and conditionals
- Menu-driven input
- `java.time.LocalDate` for due dates
- Sorting with `Comparator`

## How to run

```bash
javac Main.java Book.java
java Main
```
