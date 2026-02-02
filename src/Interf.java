interface Interface { void eat();
}
interface Mammal extends Interface {
    void walk();
}
interface Pet {
    void play();
}
class Doggie implements Mammal, Pet {
    public void eat() {
        System.out.println("I eat breakfast");
    }
    public void walk() {
        System.out.println("Walking");
    }
    public void play() {
        System.out.println("Playing");
    }
}
class main{
    public static void main(String[] args) {
        Doggie doggie = new Doggie();
        doggie.eat();
        doggie.walk();
        doggie.play();
    }
}

