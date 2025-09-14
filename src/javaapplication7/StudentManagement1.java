 
//lets dive in, shall we
package javaapplication7;

import javax.swing.*;
import java.util.*;

public class StudentManagement1 {
    
    //first method here is to calculate the average mark of the class
    public static double calculateAverage(ArrayList<Integer> marks) {
        
    int sum = 0;// to accumulate all marks
    double average;
    
    //we loop through the student marks, add them into sum then...
    for (int mark : marks) {
        sum += mark;
    }
    /*calculate the average
    the double in brackets is to turn at least sum into double so we get answers like 64.2.
    return is not void, it is average which is double, this shall be in method calling too
    */ 
    average = (double)sum/ marks.size();
    return average;
}
    
    //second method is to get the highest mark amongst the students
    public static int highestMark(ArrayList<Integer> marks) {
        
        //0 here is the first index, so we starting from the first student entered
    int highest = marks.get(0); 
    /*we loop through student marks checking a mark higher than that of the first student 
    and so on until the loop ends. if we find it, it will be set as the highest mark
    */
    for (int mark : marks) {
        if (mark > highest) {
            highest = mark;
        }
    }
    //then return not void but int highest
    return highest;
}
    //main method start and here student names and their marks are stored and other methods called
    public static void main(String[] args) {
        
        /*a number of students is not know so the user will be asked to enter number of students,
          can be as much as you want
        */
        String input1 = JOptionPane.showInputDialog("enter number of students ");
        int sizee = Integer.parseInt(input1);
        
        String names;
        int marks;
        
        //my 2 arraylists for names and marks
        ArrayList<String> studentNames = new ArrayList<String>();
        ArrayList<Integer> studentMarks = new ArrayList<Integer>();
        
        //this loop allow us to store names and marks of 5 students
        for(int i=0; i<sizee; i++){
            
            names = JOptionPane.showInputDialog("enter student "+(i+1)+":");
            studentNames.add(names);
        
            //with the help of index, marks of first student will be next to the 1st student
            String input = JOptionPane.showInputDialog("enter marks for "+ names);
            marks = Integer.parseInt(input);
            studentMarks.add(marks);
        }
        //to out print, yusss we'll get names and marks then output will be there
        //i'm tired, do you know that?
        String output = "students:\n";
        for(int i=0; i<studentNames.size();i++){
            output += studentNames.get(i)+"-"+studentMarks.get(i)+"\n";
        }
        //beautiful output of my 5 students
        JOptionPane.showMessageDialog(null, output);
        
        //called the calculateAverage method, i told u the return is double and we caught it
        double average = calculateAverage(studentMarks);
        JOptionPane.showMessageDialog(null, "Average mark: " + average);
        
        //called the highestMark method, also caught highest int
        int highest = highestMark(studentMarks);
        JOptionPane.showMessageDialog(null, "Highest mark: " + highest);
        
        //with this string i'll be asked to search for any name i want
        String displayName = JOptionPane.showInputDialog("search for a student");
        int index = studentNames.indexOf(displayName);
        if(index != -1){
            //the name should be found for the program to outprint it with its marks
            JOptionPane.showMessageDialog(null,"name " + studentNames.get(index) +"-" +studentMarks.get(index));
            
        }else{
            //but if the name is not found on my list i'll be told so
            JOptionPane.showMessageDialog(null, "not found");
        }
        
        //i'm asked to remove the student i want
        String removeName = JOptionPane.showInputDialog("which student do u want to remove ");
        
        //if the name i mentioned is found, it will be removed and the list will be updated
        if(studentNames.remove(removeName)){
            JOptionPane.showMessageDialog(null, "updated student names:\n" + studentNames + studentMarks);
        }else{
            //if the name i mentioned is not found, i'll be told
            JOptionPane.showMessageDialog(null, "name not found");
        }
    }   
    
    //end of my student management system
}