class A{
    public void show(){
        System.out.println("in a Show");
    }
    public void config(){
        System.out.println("in A config");
    }

}
class B extends A{
    public void show1(){
        System.out.println("In B show");
    }
}
public class methodOverriding {
    public static void main(String a[]){
        B obj = new B();
        obj.show1();
    }
}