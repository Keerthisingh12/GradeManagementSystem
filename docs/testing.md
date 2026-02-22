# Testing

This section describes the tests performed to ensure that the Grade Management System works correctly. Each test checks one feature of the program.

## Test 1 – Adding a Student (Valid Input)

Action: Choose option 1 and enter valid student details.

Example Input:  
Name: Arjun Sharma  
Mathematics: 85  
Science: 78  
English: 88  
Computer: 92  
History: 80  

Expected Result:  
The system accepts the input and confirms that the student was added successfully.

## Test 2 – Adding Another Student

Action: Choose option 1 again and enter another student.

Example Input:  
Name: Meera Singh  
Mathematics: 91  
Science: 87  
English: 90  
Computer: 95  
History: 89  

Expected Result:  
The system stores the student and shows a success message.

## Test 3 – Invalid Name

Action: Try to add a student with numbers or symbols in the name.

Example Input:  
Name: Arjun123  

Expected Result:  
The system shows a validation message and asks for a correct name.

## Test 4 – Invalid Marks (Out of Range)

Action: Enter marks greater than 100 or less than 0.

Example Input:  
Mathematics: 150  

Expected Result:  
The system rejects the input and asks for marks between 0 and 100.

## Test 5 – Invalid Marks (Non-numeric)

Action: Enter text instead of a number for marks.

Example Input:  
Science: abc  

Expected Result:  
The system asks the user to enter a valid numeric mark.

## Test 6 – Viewing Students

Action: Choose option 2 to view all students.

Expected Result:  
The system displays all stored students in a table with subject marks and average.

## Test 7 – Searching for an Existing Student

Action: Choose option 3 and enter a student name that exists.

Example Input:  
Name: Arjun Sharma  

Expected Result:  
The system displays the student’s details, average marks, and grade.

## Test 8 – Searching for a Non-existing Student

Action: Choose option 3 and enter a name that is not stored.

Example Input:  
Name: Rahul  

Expected Result:  
The system displays a message saying the student was not found.

## Test 9 – Calculating Averages

Action: Choose option 4.

Expected Result:  
The system shows each student’s average marks and grade.


## Test 10 – Finding Top Performers

Action: Choose option 5.

Expected Result:  
Students are displayed in order of highest to lowest average marks.

## Test 11 – Generating Performance Report

Action: Choose option 6.

Expected Result:  
The system shows a report including total students, subject averages, ranked performers, and grade distribution.

## Test 12 – Exiting the Program

Action: Choose option 7 to exit.

Expected Result:  
The program closes and saves student data automatically. When the program is opened again, previously saved data is loaded.