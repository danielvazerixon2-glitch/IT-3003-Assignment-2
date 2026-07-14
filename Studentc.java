import java.util.*;

class Student {
    private int id;
    private String name;

    Student(int id, String name){
        this.id=id;
        this.name=name;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }

    public void setName(String name){
        this.name=name;
    }

    public String toString(){
        return id+" - "+name;
    }
}

public class Studentc {

    static ArrayList<Student> students=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);

    public static void main(String[] args){

        while(true){

            System.out.println("\n1.Add");
            System.out.println("2.View");
            System.out.println("3.Search");
            System.out.println("4.Update");
            System.out.println("5.Delete");
            System.out.println("6.Exit");

            int ch=sc.nextInt();

            switch(ch){

                case 1:addStudent();break;
                case 2:viewStudents();break;
                case 3:searchStudent();break;
                case 4:updateStudent();break;
                case 5:deleteStudent();break;
                case 6:System.exit(0);
            }
        }
    }

    static void addStudent(){
        System.out.print("ID:");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.print("Name:");
        String name=sc.nextLine();

        students.add(new Student(id,name));
    }

    static void viewStudents(){
        for(Student s:students)
            System.out.println(s);
    }

    static void searchStudent(){
        System.out.print("Enter ID:");
        int id=sc.nextInt();

        for(Student s:students){
            if(s.getId()==id){
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found");
    }

    static void updateStudent(){

        System.out.print("ID:");
        int id=sc.nextInt();
        sc.nextLine();

        for(Student s:students){
            if(s.getId()==id){
                System.out.print("New Name:");
                s.setName(sc.nextLine());
                return;
            }
        }

        System.out.println("Not Found");
    }

    static void deleteStudent(){

        System.out.print("ID:");
        int id=sc.nextInt();

        students.removeIf(s->s.getId()==id);
    }
}