class A{
    public void show1(){
        System.out.println("in a Show");
    }
//    public void config(){
//        System.out.println("in A config");
//    }

}
class B extends A{
    public void show2(){
        System.out.println("In B show");
    }
}
public class dynamicMethodDispatch {
    public static void main(String a[]){
        A obj = (A) new B();
        obj.show2();
    }
}