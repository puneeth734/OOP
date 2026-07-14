class Engine{
    void start(){
        System.out.println("Engine start");
    }
}
class Car{
    Engine eng = new Engine();
    void carStart(){
        eng.start();
        System.out.println("Car start");
    }
}

class Teacher{
    String name;
    Teacher(String name){
        this.name = name;
    }
}
class Clg{
    Teacher teach;
    Clg(Teacher teach){
        this.teach = teach;
    }

    void showTeacher(){
        System.out.println("Name"+ teach.name);
    }
}

class Library{
    void issuebook(){
        System.out.println("Book issued");
    }
}

class Reader{
    void useLibrary(Library lib){
        lib.issuebook();
    }
}
public class Mianpp {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.carStart();

        Teacher t = new Teacher("Puniii");
        Clg c = new Clg(t);
        c.showTeacher();

        Library lib = new Library();
        Reader r = new Reader();
        r.useLibrary(lib);

    }
}
