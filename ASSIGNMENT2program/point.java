package ASSIGNMENT2program;

public class point {
	protected int x, y;

    // Default constructor
    public point() {
        this.x = 0;
        this.y = 0;
    }

    // Parameterized constructor
    public point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Display method
    public void display() {
        System.out.println("Point Coordinates: (" + x + ", " + y + ")");
    }
    class ColorPoint extends point {
        private String color;

        // Default constructor
        public ColorPoint() {
            super();
            this.color = "Black";
        }

        // Parameterized constructor
        public ColorPoint(int x, int y, String color) {
            super(x, y);
            this.color = color;
        }

        // Display method
        public void display() {
            System.out.println("ColorPoint Coordinates: (" + x + ", " + y + "), Color: " + color);
        }
    }
    public class Point3D extends point {
        private int z;

        // Default constructor
        public Point3D() {
            super();
            this.z = 0;
        }

        // Parameterized constructor
        public Point3D(int x, int y, int z) {
            super(x, y);
            this.z = z;
        }

        // Display method
        public void display() {
            System.out.println("Point3D Coordinates: (" + x + ", " + y + ", " + z + ")");
        }
    }
    public class main {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		point p = new point();
        point p2 = new point(10, 20);

       
        ColorPoint cp = new ColorPoint(3, 4, "blue");
        Point3D p3d = new Point3D(7, 14, 21);

        // Display all points
        p.display();
        p2.display();
        cp.display();
        p3d.display();
	}
    }
         

    

	


