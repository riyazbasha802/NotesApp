Notes Manager
A simple console-based Java app that lets users add, view, and manage notes using plain .txt files. Built with FileReader, FileWriter, and BufferedReader, this app is ideal for practicing Java file handling and exception management concepts.

🚀 Features
✍️ Write notes and save them to a file (notes.txt)

📜 Read and display all saved notes

🧹 Overwrite all existing notes (with user confirmation)

🔒 Safe file operations using try-with-resources

🧠 Hands-on practice with Java’s File I/O and exception handling

📂 Project Structure
text
📁 your-project-directory/
├── NotesApp.java        // Main application file
└── notes.txt            // Created after first note is saved
💻 How to Run
✅ Prerequisites: JDK installed (Java 8 or higher) and terminal access

Clone or Download this Repo

Compile the Java file

bash
javac NotesApp.java
Run the App

bash
java NotesApp
The program presents a simple menu:

text
== Notes App ==
1. Add Note
2. Show Notes
3. Overwrite Notes
4. Exit
Choose an option (1-4):
🧠 Learning Objectives
🔸 How to write and read files in Java

🔸 Understanding append vs overwrite in file output

🔸 Exception handling (IOException, FileNotFoundException)

🔸 Using BufferedReader efficiently

🔸 Practice with Scanner for user input

📘 Key Concepts Covered
Concept	Implementation
FileWriter	writeNote() method
FileReader	readNotes() method
BufferedReader	Line-by-line reading of notes
try-with-resources	Automatic resource closing
Exception handling	Safe reading/writing with user-friendly error messages
