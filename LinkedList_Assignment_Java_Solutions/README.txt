DATA STRUCTURES - LINKED LIST ASSIGNMENT SOLUTIONS
===================================================

This ZIP contains Java solutions for all 9 questions in the uploaded
"Submission of Data Structure - LinkedList.pdf".

FILES
-----
01_StudentSinglyLinkedList.java
02_MovieDoublyLinkedList.java
03_TaskCircularLinkedList.java
04_InventorySinglyLinkedList.java
05_LibraryDoublyLinkedList.java
06_RoundRobinCircularLinkedList.java
07_SocialMediaFriends.java
08_TextEditorUndoRedo.java
09_TicketCircularLinkedList.java

HOW TO COMPILE AND RUN
----------------------
Install JDK. Open a terminal in this folder and compile/run one file:

javac 01_StudentSinglyLinkedList.java
java StudentSinglyLinkedList

Use the matching filename/class name for the other programs.

NOTES
-----
- Positions are 1-based.
- The examples in main() demonstrate the operations; methods can be reused
  with other data.
- Round Robin assumes all processes arrive at time 0. Waiting time is
  turnaround time minus burst time.
- The social-media example stores friend IDs in a Set; connections are
  mutual (adding/removing a connection updates both users).
- The text editor begins with an empty initial state. A new edit after undo
  removes the redo branch, and the history is capped at the requested limit.
