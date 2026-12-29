package generic;

class Box<T>{
    private T value;

    public void setValue(T value){
        this.value = value;
    }
    public T getValue(){
        return value;
    }
    public void display(){
        System.out.println("value:"+ value);
    }
}
public class GenericClass {
    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>();
        b1.setValue(100);
        b1.display();

        Box<String> b2 = new Box<>();
        b2.setValue("Java");
        b2.display();

        Box<Double> b3 = new Box<>();
        b3.setValue(99.99);
        b3.display();
    }
}
