# Vehicle Rental Service - OOP Semester Project

## Description
This project is a vehicle rental management system developed in Java. It allows users to add, rent, return, modify, and search for various types of vehicles (Cars, Trucks, Motorcycles) using an interactive console menu. The data is persistently saved in text files.

## Prerequisites
- Java Development Kit (JDK) 8 or higher installed on your machine.
- A terminal or command prompt.

## Compilation Instructions
Since the project uses the package `Rental_Service`, you must compile the files from the parent directory (the folder containing the `Rental_Service` folder).

1. Open your terminal or command prompt.
2. Navigate to the directory containing the `Rental_Service` folder.
3. Run the following command to compile all Java files:
   javac Rental_Service/*.java

## Execution Instructions
Once the compilation is successful, you can start the program from the same parent directory.

1. Run the following command:
   java Rental_Service.Main

## Important Notes
- Data files (`backupcar.txt`, `backuptruck.txt`, `backupmotorcycle.txt`, and `data_rental_history.txt`) will be automatically generated in the parent directory during the execution of the program to save the state of the rental office.
- Ensure you have write permissions in the directory where you run the program.