package inherittesting;

public class Main {
    static void main(String[] args) {

        House house = new House();
        house.setSize(300);
        house.setRooms(new Room[]{
                new Room(2),
                new Room(3),
                new Room(4),
                new Room(5)
        });
        System.out.println(house);
    }
}
