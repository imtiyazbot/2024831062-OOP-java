
import java.time.LocalDateTime;

class Student {

    int ID;
    String Name;
    String Program;

    Student(int ID, String Name, String Program) {
        this.ID = ID;
        this.Name = Name;
        this.Program = Program;
    }

    void display() {
        System.out.println("Student ID: " + ID);
        System.out.println("Name: " + Name);
        System.out.println("Program: " + Program);
    }
}

class Instructor {

    int ID;
    String Name;
    String Department;
    String Title;

    Instructor(int ID, String Name, String Department, String Title) {
        this.ID = ID;
        this.Name = Name;
        this.Department = Department;
        this.Title = Title;
    }

    void display() {
        System.out.println("Instructor ID: " + ID);
        System.out.println("Name: " + Name);
        System.out.println("Department: " + Department);
        System.out.println("Title: " + Title);
    }
}

class Course {

    int ID;
    String Syllabus;
    String Title;
    String Credits;
    String Prerequisite;

    Course(int ID, String Syllabus, String Title, String Credits, String Prerequisite) {
        this.ID = ID;
        this.Syllabus = Syllabus;
        this.Title = Title;
        this.Credits = Credits;
        this.Prerequisite = Prerequisite;
    }

    void display() {
        System.out.println("Course ID: " + ID);
        System.out.println("Syllabus: " + Syllabus);
        System.out.println("Title: " + Title);
        System.out.println("Credits: " + Credits);
        System.out.println("Prerequisite: " + Prerequisite);
    }
}

class CourseOffering {

    Student student;
    Instructor instructor;
    Course course;

    LocalDateTime Time;
    int SectionNo;
    int RoomId;
    int Year;
    char Semester;

    CourseOffering(Student student, Instructor instructor, Course course,
                   LocalDateTime Time, int SectionNo, int RoomId,
                   int Year, char Semester) {

        this.student = student;
        this.instructor = instructor;
        this.course = course;
        this.Time = Time;
        this.SectionNo = SectionNo;
        this.RoomId = RoomId;
        this.Year = Year;
        this.Semester = Semester;
    }

    void display() {

        System.out.println("Student: " + student.Name);
        System.out.println("Instructor: " + instructor.Name);
        System.out.println("Course: " + course.Title);
        System.out.println("Time: " + Time);
        System.out.println("Section No: " + SectionNo);
        System.out.println("Room ID: " + RoomId);
        System.out.println("Year: " + Year);
        System.out.println("Semester: " + Semester);
    }
}

public class courseoffer {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Emon", "Software Engineering");

        Instructor i1 = new Instructor(201, "Rahman", "CSE", "Professor");

        Course c1 = new Course(301, "Java OOP", "Object Oriented Programming",
                               "3", "Basic Programming");

        CourseOffering co1 = new CourseOffering(
            s1, i1, c1,
            LocalDateTime.of(2026, 12, 7, 10, 30),
            1, 501, 2026, 'F'
        );

        System.out.println("STUDENT DETAILS");
        s1.display();

        System.out.println("\nINSTRUCTOR DETAILS");
        i1.display();

        System.out.println("\nCOURSE DETAILS");
        c1.display();

        System.out.println("\nCOURSE OFFERING DETAILS");
        co1.display();
    }
}
