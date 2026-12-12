enum Laptop{
    Macbook(2000), XPS(2200), Surface, Thinkpad(3000);

    private int price;

    private Laptop(){
//        price = 500;
    }

    private Laptop(int price){
        this.price = price;
        System.out.println("in Laptop" + this.name());
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}


public class enumClass{
//        Laptop lap = Laptop.Macbook;
//    	System.out.println(lap+ " : "+lap.getPrice());
    public static void main(String[] args){
        for(Laptop lap : Laptop.values())
        {
            System.out.println(lap+" : "+lap.getPrice());
        }
    }

}