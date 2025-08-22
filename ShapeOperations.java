// Interface
    interface ShapeOperations {
        double calculatePerimeter();
        double calculateArea();
    }

    // Rectangle implementing ShapeOperations
    class RectangleShape implements ShapeOperations {
        private double length, width;

        public RectangleShape(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        public double calculatePerimeter() {
            return 2 * (length + width);
        }

        @Override
        public double calculateArea() {
            return length * width;
        }
    }

    // Triangle implementing ShapeOperations (Equilateral)
    class TriangleShape implements ShapeOperations {
        private double base, height;

        public TriangleShape(double base, double height) {
            this.base = base;
            this.height = height;
        }

        @Override
        public double calculatePerimeter() {
            // Equilateral triangle
            return 3 * base;
        }

        @Override
        public double calculateArea() {
            return 0.5 * base * height;
        }
    }

    // Circle implementing ShapeOperations
    class CircleShape implements ShapeOperations {
        private double radius;

        public CircleShape(double radius) {
            this.radius = radius;
        }

        @Override
        public double calculatePerimeter() {
            return 2 * Math.PI * radius;
        }

        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }
    }

