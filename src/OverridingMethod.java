class BigPuppy {
    void moves(){
        System.out.println("Animal is moving.");
    }
}
class SmallPuppy extends BigPuppy{
    @Override void moves(){
        System.out.println("Dog is running.");
    }
    void barks(){
        System.out.println("Dog is barking.");
    }
}


public class OverridingMethod {
    public static void main(String[] args) {
        BigPuppy bigPuppy = new BigPuppy();
        SmallPuppy smallPuppy = new SmallPuppy();
        smallPuppy.moves();
        smallPuppy.barks();
        bigPuppy.moves();
    }

}

