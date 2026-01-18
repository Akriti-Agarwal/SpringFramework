package SpringWork;

public class Alien
{
    private int age;
    public Compute com;

//    public Laptop getLaptop() {
//        return laptop;
//    }
//
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }

    public Compute getCom() {
        return com;
    }

    public void setCom(Compute com) {
        this.com = com;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("age assigned");
        this.age = age;
    }

    public Alien()
    {
        System.out.println("Object created");
    }
public void code()
{
    com.compile();
    System.out.println("am coding");
}
}
