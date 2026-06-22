public enum Direction {

    NORTH(0) {
        @Override
        public void move() {
            System.out.println("Heading towrds NORTH direction");
        }
    },
    SOUTH(180) {
        @Override
        public void move() {
            System.out.println("Heading towrds SOUTH direction");
        }
    },
    EAST(90) {
        @Override
        public void move() {
            System.out.println("Heading towrds EAST direction");
        }
    },
    WEST(270) {
        @Override
        public void move() {
            System.out.println("Heading towrds WEST direction");
        }
    };

    private int degrees;

    private Direction(int degrees) {
        this.degrees = degrees;
    }

    public int getDegrees(){
        return this.degrees;
    }

    public abstract void move();

}
