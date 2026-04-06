

public class Dog{
    private String name;
    private int age;
    public Dog(String n,int a){
        this.name = n;
        this.age = a;
    }
    public void DogInfo(){
        System.out.println("Dog's first name:" + name);
        System.out.println("Dog's age" + age);
    }
    public void give_me_your_hand(){
        System.out.println(name + "give me your hand");
    }
    
    public static void main(String[] args) {
        Dog  mark = new Dog("mark",3);
        mark.DogInfo();
        mark.give_me_your_hand();
    }
}