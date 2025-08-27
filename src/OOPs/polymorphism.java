package OOPs;
class Students{
    String name;
    int age;

    //Polymorphism- this is compile time polymorphism
    //each polymorphic fn like printInfo should have some differentiating factors like diff return type or diff arguments
    public void printInfo(String name){
        System.out.println(name);
    }
    public void printInfo(int age){
        System.out.println(age);
    }
    public void printInfo(String name,int age){
        System.out.println(name+" "+age);
    }
}
public class polymorphism{
    public static void main(String[] args) {
        Students s1 = new Students();
        s1.name = "aman";
        s1.age = 24;

        s1.printInfo(s1.name);
        s1.printInfo(s1.age);
        s1.printInfo(s1.name,s1.age);
    }
}