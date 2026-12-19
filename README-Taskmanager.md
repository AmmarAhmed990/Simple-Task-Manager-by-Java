# Procedural Task Manager

A console-based task manager written in Java using a procedural style (no classes or objects, only methods and arrays). It was built as a university project.

## Features

- Register and log in with a username and password
- Add tasks with a description, due date, priority and an assigned user
- Mark tasks as complete
- View tasks filtered by priority, due date, assigned user or status
- Search tasks by keyword
- Log out

## How it works

All data is kept in memory in parallel arrays, so it is lost when the program exits.

| Limit | Value |
|-------|-------|
| Max users | 10 |
| Max tasks | 50 |

Each task has:

- Description
- Due date (`YYYY-MM-DD`)
- Priority (1 = high, 2 = medium, 3 = low)
- Assigned user
- Completion status

The project also practices basic `String` and `Character` methods, such as `toUpperCase`, `charAt`, `isUpperCase` and `isDigit`.

## Run

Requires JDK 8 or later.

```bash
javac AmmarRayanProject.java
java AmmarRayanProject
```

If you compile from the project root, use the `ammar.project` package path instead:

```bash
javac ammar/project/AmmarRayanProject.java
java ammar.project.AmmarRayanProject
```

## Menu

Before login:

```
1. Register
2. Login
0. Exit
```

After login:

```
1. Add Task
2. Mark Task as Complete
3. View Tasks
4. Search Tasks
5. Logout
0. Exit
```

## Known limitations

- No persistent storage (no file or database)
- Passwords are stored as plain text
- Search matches whole words only
- Non-numeric input at a number prompt crashes the program
- Date validation only checks the format shape, not real dates

## Authors

Ammar and a friend, 2024.
