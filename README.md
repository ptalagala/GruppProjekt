# Library Project

A Java console application for managing a small library. Users can create an account or log in, borrow and return books, view their borrowed books and account information, and add or remove available book copies.

## How it works

- On startup, the application creates a catalogue with a set of example books and loads user accounts from `database.json`.
- Users log in with their customer ID and password, or create an account and receive a customer ID.
- After logging in, a numbered menu provides account removal, borrowing and returning books, viewing borrowed books or user information, and adding or removing books.
- Account data is stored as JSON in `database.json`. 

## Requirements

- Java Development Kit (JDK) 25 or later
- Apache Maven

The project uses Maven to download its dependencies and build the application.

## Build and run

Run these commands from the project directory (the directory containing `pom.xml` and `run.sh`):

```sh
chmod u+x run.sh
./run.sh
```

`chmod u+x run.sh` gives the script permission to execute at user level. It only needs to be done once per checkout. If the script is already executable, you can skip that command.

The script builds and installs the project with Maven, generates the Javadocs, then starts the console application. You can also run it without changing its permissions:

```sh
bash run.sh
```

The script reads and writes `database.json` relative to the current working directory, so run it from the project directory.
