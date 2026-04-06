

public class Dog{
    private String name;
    
    public Dog(String n){
        this.name = n;
    }
    public void bark(){
        System.out.println(this.name + "bark");
    }
    
    public static void main(String[] args) {
        Dog  mark = new Dog("mark");
        mark.bark();
    }
}