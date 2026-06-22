public class Enumerations {
    public static void main(String[] args) {
        System.out.println("All Directions : ");
        for (Direction d : Direction.values()) {
            System.out.println(d.name());
        }
        Direction myCurrentDirection = Direction.NORTH;
        System.out.println("myCurrentDirection : " + myCurrentDirection);
        myCurrentDirection.move();
        Direction slectedDirection = Direction.valueOf("NORTH");
        System.out.println("selectedDirection : " + slectedDirection);
        if (myCurrentDirection == slectedDirection) {
            System.out.println("Same direction");
        } else {
            System.out.println("Different direction");
        }
        System.out.println(myCurrentDirection);
    }
}
