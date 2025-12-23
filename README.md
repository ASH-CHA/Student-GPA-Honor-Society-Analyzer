# Student GPA Honor Society Analyzer

## Description

This Java program reads student academic data from a file and determines which students are eligible for an honor society based on their GPA and academic status. The project demonstrates **inheritance, polymorphism, file I/O, static class members, and object-oriented design**.

Students are categorized as either **Undergraduate** or **Graduate**, each with different eligibility rules. A dynamic GPA threshold is calculated from the dataset and used to determine eligibility.

---

## How It Works

1. The program reads student records from a file named **`students.txt`**.

2. Each line of the file contains:

   * Student name
   * Credit hours
   * Quality points
   * Academic status (e.g., Junior, Senior, Masters)

3. For each record:

   * A `Student` object is created.
   * If the student is a **Junior or Senior**, an `Undergraduate` object is created.
   * Otherwise, a `Graduate` object is created.
   * The GPA is calculated using quality points divided by credit hours.

4. After all students are processed:

   * The program calculates a **GPA threshold** using the average GPA:

     ```
     threshold = (average GPA + 4.0) / 2
     ```
   * This threshold is stored as a **static class variable** in `Student`.

5. The program then:

   * Displays the GPA threshold.
   * Prints all students eligible for the honor society based on:

     * GPA above the threshold
     * Undergraduate status (Junior or Senior)
     * Graduate status (Master’s degree)

---

## Program Structure

* **`Project2.java`**

  * Main driver class
  * Reads file input
  * Creates appropriate student objects
  * Calculates GPA threshold
  * Displays eligible students

* **`Student.java`**

  * Base class for all students
  * Stores name, credit hours, and quality points
  * Calculates GPA
  * Contains static GPA threshold

* **`Undergraduate.java`**

  * Extends `Student`
  * Adds academic year (e.g., Junior, Senior)
  * Restricts honor society eligibility to Juniors and Seniors

* **`Graduate.java`**

  * Extends `Student`
  * Adds degree sought (e.g., Masters)
  * Restricts eligibility to students seeking a Master’s degree

* **`students.txt`**

  * Input file containing student data used by the program

---

## How to Run

1. Place all `.java` files and `students.txt` in the same directory.
2. Compile the program:

   ```bash
   javac Project2.java Student.java Undergraduate.java Graduate.java
   ```
3. Run the program:

   ```bash
   java Project2
   ```

---

## Example Output

```
GPA Threshold: 2.89
Students Eligible for Honor Society:
Name: Jones Sally, GPA: 2.26, Year: Senior
Name: Smith,John, GPA: 3.33, Degree Sought: Masters
```

*(Actual output depends on the contents of `students.txt`.)*

---

## Screenshots

1. **students.txt File**

   * Shows the input data used by the program.
   * <img width="298" height="215" alt="Screenshot 2025-12-23 130026" src="https://github.com/user-attachments/assets/9ac2a640-7d0a-4591-82cf-72e52552e304" />

2. **Program Compilation**

   * Terminal showing successful compilation.
   * <img width="387" height="107" alt="Screenshot 2025-12-23 130105" src="https://github.com/user-attachments/assets/2b7f8f0d-7902-454d-825c-77b0068904b2" />

---

## Concepts Demonstrated

* File input using `Scanner`
* Inheritance and method overriding
* Polymorphism
* Static class variables
* Encapsulation
* ArrayLists
* Exception handling (`FileNotFoundException`)
