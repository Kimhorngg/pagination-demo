package inherittesting;

import java.util.Arrays;

public class House {

    private double size;

    private Room[] rooms;

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public Room[] getRooms() {
        return rooms;
    }

    public void setRooms(Room[] rooms) {
        this.rooms = rooms;
    }

    @Override
    public String toString() {
        return "House{" +
                "size=" + size +
                ", \nrooms=" + Arrays.toString(rooms) +
                '}';
    }
}
