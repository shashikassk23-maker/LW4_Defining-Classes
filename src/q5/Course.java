package q5;

class Lecturer {

    String lecturerName;
    String courseTeaching;
}

class Student {

    String studentName;
    String degreeName;
    String courseFollowing;
}

public class Course {

    String courseName;
    String courseCode;

    Lecturer lecturer;

    public static void main(String[] args) {

        Lecturer lec = new Lecturer();

        lec.lecturerName = "Mr.Perera";
        lec.courseTeaching = "OOP";

        Course c = new Course();

        c.courseName = "OOP";
        c.courseCode = "ICT101";
        c.lecturer = lec;

        Student s = new Student();

        s.studentName = "Nimal";
        s.degreeName = "BSc IT";
        s.courseFollowing = "OOP";

        System.out.println("Course Name: "
                + c.courseName);

        System.out.println("Course Code: "
                + c.courseCode);

        System.out.println("Lecturer Name: "
                + c.lecturer.lecturerName);

        System.out.println("Student Name: "
                + s.studentName);
    }
}