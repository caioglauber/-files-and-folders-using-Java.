# File and Directory Manipulation in Java

This project demonstrates how to work with files and directories in Java using the `java.io` package.

The program reads data from a CSV file, processes the information, and generates a new CSV file with summarized results in a new directory.

---

## Features

- Reads a CSV file using `BufferedReader`
- Creates a new directory automatically
- Writes a new CSV file using `BufferedWriter`
- Uses object-oriented programming with a `Product` class
- Handles exceptions with `try-with-resources`

---

## Input File Format

The input file must be a CSV file with the following format:

```csv
ProductName,Price,Quantity
TV,1000.00,2
Mouse,50.00,3
