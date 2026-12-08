package BasicCodingQuestion.oops;

class Box{
    int l , w;
    Box(){
        this(0);
    }
    Box(int s){
        this(s,s);
    }
    Box(int l,int w){
        this.l = l;
        this.w = w;
    }
    void display(){
        System.out.println("Length: " + l + ", Width: " + w);
    }
}

public class ConstructorOverload {
    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(10);
        Box b3 = new Box(10,20);

        b1.display();
        b2.display();
        b3.display();
    }
}
