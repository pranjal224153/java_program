package OOPs;
class Pen{//by convention class name has 1st char as capital
    String color;
    String type;

    public void write(){
        System.out.println("Writing something");
    }
    public void printProp(){
        System.out.println(this.color);//"this" keyword refers to obj with which this fn is c/d
        System.out.println(this.type);
    }
    //type3-copy constructor
    Pen(Pen pen1){
        this.color=pen1.color;
        this.type=pen1.type;
    }
    Pen(){

    }
}

class Student{
    String name;
    int age;
    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
// type1- Non Parameterised constructor
//    Student(){
//        System.out.println("constructor called");
//    }

  //  type2 -Parameterised constructor
    Student(String name,int age){
        this.name=name;
        this.age=age;
            }
}


public class  basicsOfOOPs {
    public static void main(String[] args) {
    Pen pen1=new Pen();//object name pen1 has by convention 1st char as small
    //here Pen() is type-1 constructor
    pen1.type="gel";
    pen1.color="black";
    System.out.println(pen1.color);

    Pen pen2=new Pen(pen1);//here Pen(pen1) is type-2 constructor
    System.out.println(pen2.color);

    pen1.write();
    pen1.printProp();

    Student std1=new Student("Pranjal",20);
    Student std2=new Student("Saurabh",20);
    std1.printInfo();
    std2.printInfo();
    }
}
