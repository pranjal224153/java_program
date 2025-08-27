package OOPs;
class Shape{//base class
    String color;
}
class Triangle extends Shape{//sub or child- inherits properties of shape classs
    public void area(int l,int h){
        System.out.println("Area : "+1/2*l*h);
    }

}
class Equilateral extends Triangle{

}
class Circle extends Shape{
    public void area(int r){
        System.out.println((3.14)*r*r);
    }
}
public class inheritence {
    public static void main(String[] args) {
        Triangle t1=new Triangle();
        t1.color="Red";
    }
}
