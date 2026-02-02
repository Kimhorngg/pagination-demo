class man{
    void eat(){
        System.out.println("Man can eat");
    }
}

class women extends man{
    void speak(){
        System.out.println("Women can speak");
    }
}


public class people {
    public static void main(String[] args){
        women obj = new women();
        obj.speak();
        obj.eat();
    }
}
