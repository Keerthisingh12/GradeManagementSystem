# Grade Management System

## Project Overview
The Grade Management System is a simple Java console application used to manage student marks and performance.  
It allows the user to add student details, store marks for multiple subjects, calculate averages and grades, search  students, and generate performance reports.
The program automatically saves data to a file so that records are not lost after closing the application.

## Features
- Add student marks with input validation
- View all students in table format
- Search student by name
- Calculate average and grade
- Find top performing students
- Generate performance report
- Automatic saving of data on exit

## Subjects Used
- Mathematics
- Science
- English
- Computer
- History

## Technologies Used
- Java (Core Java)
- Arrays and ArrayList
- File handling 

## Project Structure
- src/ → contains all Java source files  
- data/ → stores the saved student records  
- docs/ → documentation files and screenshots  
- examples/ → sample student data  
- README.md → project description  

## How to Run

1. Open the project in your IDE or terminal  
2. Go to the src folder  

   cd src

3. Compile the program  

   javac *.java

4. Run the program  

   java GradeManagementSystem

## Grading System

Average marks are calculated from all subjects.

- 90 and above → Grade A  
- 80–89 → Grade B  
- 70–79 → Grade C  
- 60–69 → Grade D  
- Below 60 → Grade F  

## Data Storage
All student data is saved automatically in:

data/students.txt

The program loads this file when it starts.

## Author
Keerthi G Singh