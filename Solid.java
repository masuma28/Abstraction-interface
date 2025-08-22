// Abstract class Solid
abstract class Solid {
    private int dimension1;
    private int dimension2;

    // No-arg constructor
    public Solid() {
        this.dimension1 = 0;
        this.dimension2 = 0;
    }

    // Constructor with parameters
    public Solid(int dimension1, int dimension2) {
        this.dimension1 = dimension1;
        this.dimension2 = dimension2;
    }

    // Getters
    public int getDimension1() {
        return dimension1;
    }

    public int getDimension2() {
        return dimension2;
    }

    // Abstract method
    public abstract void calculateVolume();
}

// Cube class
class Cube extends Solid {
    public Cube(int side) {
        super(side, side);
    }

    @Override
    public void calculateVolume() {
        int side = getDimension1();
        int volume = side * side * side;
        System.out.println("Cube Volume: " + volume);
    }
}

// Cuboid class
class Cuboid extends Solid {
    private int height;

    public Cuboid(int length, int width, int height) {
        super(length, width);
        this.height = height;
    }

    @Override
    public void calculateVolume() {
        int volume = getDimension1() * getDimension2() * height;
        System.out.println("Cuboid Volume: " + volume);
    }
}

// Cylinder class
class Cylinder extends Solid {
    private int height;

    public Cylinder(int radius, int height) {
        super(radius, 0);
        this.height = height;
    }

    @Override
    public void calculateVolume() {
        double volume = Math.PI * getDimension1() * getDimension1() * height;
        System.out.println("Cylinder Volume: " + volume);
    }
}