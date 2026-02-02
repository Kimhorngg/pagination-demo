package inherittesting;

public class Room {
    private int numberOfBed;

    public Room(int numberOfBed) {
        this.numberOfBed = numberOfBed;
    }

    public int getNumberOfBed() {
        return numberOfBed;
    }

    public void setNumberOfBed(int numberOfBed) {
        this.numberOfBed = numberOfBed;
    }

    @Override
    public String toString() {
        return "Room{" +
                "numberOfBed=" + numberOfBed +
                '}';
    }
}
