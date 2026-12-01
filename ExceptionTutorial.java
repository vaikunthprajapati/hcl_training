// /**
//  * practice
//  */
//     class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//   public class practice {
//     public static void main(String[] args) {
//         Node head = new Node(10);
//         head.next = new Node(20);
//         Node temp = null;
//         try{
//             System.out.println(temp.data);
//         }
//         catch(NullPointerException e){
//             System.out.println("Null Pointer Exception Detected");
//         }
//     }
// }



// public class ExceptionTutorial {

//     public static void main(String[] args) {

//         try {
//             // ArithmeticException
//             int a = 10 / 0;

//             // ArrayIndexOutOfBoundsException
//             int[] arr = {1, 2, 3};
//             System.out.println(arr[5]);

//             // NullPointerException
//             String str = null;
//             System.out.println(str.length());

//             // NumberFormatException
//             int num = Integer.parseInt("abc");

//             // StringIndexOutOfBoundsException
//             System.out.println("Java".charAt(10));

//         }

//         catch (ArithmeticException e) {
//             System.out.println(e.getMessage());
//         }

//         catch (ArrayIndexOutOfBoundsException e) {
//             System.out.println(e.getMessage());
//         }

//         catch (NullPointerException e) {
//             System.out.println(e.getMessage());
//         }

//         catch (NumberFormatException e) {
//             System.out.println(e.getMessage());
//         }

//         catch (StringIndexOutOfBoundsException e) {
//             System.out.println(e.getMessage());
//         }

//         catch (ClassCastException e) {
//             System.out.println(e.getMessage());
//         }

//         catch (IllegalArgumentException e) {
//             System.out.println(e.getMessage());
//         }

//         catch (Exception e) {
//             System.out.println("Exception: " + e.getMessage());
//         }

//         catch (Error e) {
//             System.out.println("Error: " + e.getMessage());
//         }

//         finally {
//             System.out.println("Finally block executed!");
//         }
//     }
// }

// import java.io.FileReader;

// public class ExceptionTutorial {

//     public static void main(String[] args) {
//         try{
//             String st = null;
//             System.out.println(st.length());
//         }
//         catch(Exception e){
//             System.out.println("The string has no value");
//         }
//         finally{
//             System.out.println("Program Finished");
//         }
//     }
// }


/**
 * ExceptionTutorial
 */

// import java.io.File;
// import java.io.FileWriter;
// import java.io.IOException;
// public class ExceptionTutorial {

//     public static void main(String[] args) {
//         String str = "Name: Vaikunth, Age: 21";
//         File f1 = new File("Info.txt");
//         // try{
//             // if(f1.createNewFile())
//             if(f1.exists()){
//                 System.out.println("File Created: " + f1.getName());
//                 System.out.println("Absolute path: " + f1.getAbsolutePath());
//                 System.out.println("Path: " + f1.getPath());
//                 System.out.println("Size: " + f1.length());
//             }
//             else{
//                 System.out.println("File Does not exist!");
//             }
//         // }
//         // catch(IOException e){
//         //     System.out.println(e.getMessage());
//         // }
//         File f2 = new File("Details.txt");
//         try{
//             f2.createNewFile();
//             FileWriter f3 = new FileWriter(f2);
//             f3.write(str);
//             // f3.append("\nHello baby how do you do");
//             f3.append("\nLalalalalala!!");
//             f3.close();
//         }
//         catch(IOException e){
//             System.out.println(e.getMessage());
//         }

//     }
// }



// /**
//  * ExceptionTutorial
//  */
// import java.io.File;
// import java.io.FileWriter;
// import java.io.IOException;
// public class ExceptionTutorial {
// import java.io.IOException;

//     public static void main(String[] args) {
//         File f1 = new File("student.txt");
//         if(f1.exists()){
//             System.out.println(f1.getName() + "File exists!");
//         }
//         else{
//             try{
//                 f1.createNewFile();
//             }
//             catch(IOException e){
//                 System.out.println(e.getMessage());
//             }
//         }
//     }
// }

// /**
//  * ExceptionTutorial
//  */
// public class ExceptionTutorial {

//     public static void main(String[] args) {
//         File f1 = new File("student.txt");
//         try{
//             f1.createNewFile();
//             System.out.println(f1.getName());
//             System.out.println(f1.getPath());
//             System.out.println(f1.getAbsolutePath());
//             System.out.println(f1.length());
//         }
//         catch(IOException e){
//             System.out.println(e.getMessage());
//         }
//     }
// }


// /**
//  * ExceptionTutorial
//  */
// public class ExceptionTutorial {

//     public static void main(String[] args) {
//         File f1 = new File("D:\\Vaikunth\\student.txt");
//         try{
//             f1.createNewFile();
//             FileWriter w1 = new FileWriter(f1);
//             w1.write("Welcome to file handeling!");
//             w1.append("\nStored in another folder!");
//             w1.close();
//             System.out.println("Successful");
//         }
//         catch(IOException e){
//             System.out.println(e.getMessage());
//         }
//     }
// }



// import java.io.*;

// public class ExceptionTutorial {

//     public static void main(String[] args) {

//         File f1 = new File("D:\\Project\\Input\\notes.txt");
//         File f2 = new File("D:\\Project\\Output\\copy.txt");

//         try {
//             f1.createNewFile();

//             FileWriter fw = new FileWriter(f1);
//             fw.write("Welcome to Java File Handling!");
//             fw.close();

//             FileReader fr = new FileReader(f1);
//             FileWriter fw2 = new FileWriter(f2);

//             int ch;

//             while ((ch = fr.read()) != -1) {
//                 fw2.write(ch);
//             }

//             fr.close();
//             fw2.close();

//             System.out.println("Original file size: " + f1.length() + " bytes");
//             System.out.println("Copied file size: " + f2.length() + " bytes");

//             System.out.println("File copied successfully!");

//         }
//         catch (IOException e) {
//             System.out.println(e.getMessage());
//         }
//     }
// }
