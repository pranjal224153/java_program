package OOPs;
import java.util.*;
//types of access modifiers-
//public, private, protected, default

class Account{
    public String name;   //can be accesses across diff class or package
    int age;  //default can be used only in this package
    protected String email; //accessible to current package and only subclasses of other paackages
    private String password;    //can only be access by account class i.e. the class where it is defined

    //getters and setters- for changing the private modifiers
    public String getPassword(){
        return this.password;
    }
    public void setPassword(String pass){
        this.password=pass;
    }
}
public class accessModifiers {
    public static void main(String[] args) {
        Account account1=new Account();
        account1.name="Modi";
        account1.age=50;
        account1.email="modi.224153@gmail.com";

//        account1.password="abcd"; this is incorrect since can't be access in main fn
        account1.setPassword("abcd");
        System.out.println(account1.getPassword());;
        }
}


