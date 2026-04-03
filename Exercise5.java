package lab08;

import java.util.*;

public class Exercise5 {
    public static void main(String[] args) {
        Map<String,Double> students = new HashMap<>();
        students.put("Nihad", 3.96);
        students.put("Murad", 3.06);
        students.put("Nazim", 2.5);
        students.put("Lala", 4.00);
        students.put("Narmin", 1.50);
        students.put("Malik", 4.00);
        
        //c.finding max gpa
        double maxGpa = Collections.max(students.values());

        List<String> topStudents = new ArrayList<>();
        for (String name : students.keySet()){
            if (students.get(name).equals(maxGpa)){
                topStudents.add(name);
            }
        }
        System.out.println("Top students: " + topStudents);

        //d. finding average

        double sum = 0;

        for(double gpa: students.values()){
            sum+=gpa;
        }
        double average = sum/students.size();
        double averageRound = Math.round(average*100.0)/100.0;
        System.out.println("Average GPA is " + averageRound +".");

        
        //e. n of students with less than avg gpa
        int number = 0;
        for (double gpa : students.values()){
            if(gpa<average){
                number++;
            }
        }
        System.out.println("The number of students with less than average GPA is "
                             + number + ".");


    }

    
}
