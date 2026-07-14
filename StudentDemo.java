class Student{
    String name;
    int age;
    String gender;

    String clg_name;
    String course;
    int sem;
    String usn;

    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(gender);
        System.out.println(clg_name);
        System.out.println(course);
        System.out.println(sem);
        System.out.println(usn);
    }
}

class StudentDemo{
    public static void main(String[] args){
        Student s1 = new Student();

        s1.name = "Puneeth";
        s1.age = 23;
        s1.gender = "male";
        s1.clg_name = "SJBIT";
        s1.course = "MCA";
        s1.sem = 2;
        s1.usn = "1JB25MC038";

        s1.display();
    }
}