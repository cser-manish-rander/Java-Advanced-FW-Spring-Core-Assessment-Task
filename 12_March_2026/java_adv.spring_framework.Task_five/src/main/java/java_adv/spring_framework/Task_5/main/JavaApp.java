package java_adv.spring_framework.Task_5.main;

import java.util.*;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java_adv.spring_framework.Task_5.entity.*;

public class JavaApp {

    static Map<Integer, School> schools = new HashMap<>();
    static int schoolId = 401;
    static int studentId = 101;

    public static void execution() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter schoolName city numberOfStudents");

        ConfigurableApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        String schoolName = sc.next();
        String city = sc.next();
        int numberOfStudents = sc.nextInt();

        List<Student> studentList = new ArrayList<>();

        for (int i = 0; i < numberOfStudents; i++) {

            String studentName = sc.next();
            int grade = sc.nextInt();

            Student s = new Student(studentId++, studentName, grade);
            studentList.add(s);
        }

        School school = new School(schoolId, schoolName, city, studentList);
        schools.put(schoolId, school);

        System.out.println("School added successfully");

        System.out.println("School ID: " + school.getId());
        System.out.println("Name: " + school.getName());
        System.out.println("City: " + school.getCity());

        System.out.println();   // required blank line

        System.out.println("Students:");

        for (Student s : school.getStudents()) {
            System.out.println("  " + s.getName() + " - Grade " + s.getGrade());
        }

        context.close();
        sc.close();
    }
}