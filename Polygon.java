// Abstract class Polygon
    abstract class Polygon {
        private int side1;
        private int side2;

        // No-arg constructor (default polygon with 0 sides)
        public Polygon() {
            this.side1 = 0;
            this.side2 = 0;
        }

        // Constructor with parameters
        public Polygon(int side1, int side2) {
            this.side1 = side1;
            this.side2 = side2;
        }

        // Getters
        public int getSide1() {
            return side1;
        }

        public int getSide2() {
            return side2;
        }

        // Abstract method
        public abstract void calculateArea();
    }

    // Rectangle class extends Polygon
    class Rectangle extends Polygon {
        public Rectangle(int length, int width) {
            super(length, width);
        }

        @Override
        public void calculateArea() {
            int area = getSide1() * getSide2();
            System.out.println("Rectangle Area: " + area);
        }
    }

    // Triangle class extends Polygon
    class Triangle extends Polygon {
        public Triangle(int base, int height) {
            super(base, height);
        }

        @Override
        public void calculateArea() {
            double area = 0.5 * getSide1() * getSide2();
            System.out.println("Triangle Area: " + area);
        }
    }

    // Decagon class extends Polygon
    class Decagon extends Polygon {
        public Decagon(int side, int apothem) {
            super(side, apothem);
        }

        @Override
        public void calculateArea() {
            // Formula: (5/2) * side * apothem
            double area = 5 * getSide1() * getSide2();
            System.out.println("Decagon Area: " + area);
        }
    }

