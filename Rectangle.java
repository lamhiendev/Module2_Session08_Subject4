public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return this.width * this.height;
    }

    public double getPerimeter() {
        return 2 * (this.width + this.height);
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return String.format("Rectangle(width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f)",
                width, height, getArea(), getPerimeter());
    }
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3.0, 4.0);
        Rectangle r2 = new Rectangle(5.0, 2.0);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        Rectangle[] rects = {r1, r2, r3};

        System.out.println("--- THÔNG TIN CÁC HÌNH CHỮ NHẬT ---");
        for (int i = 0; i < rects.length; i++) {
            System.out.println("Hình " + (i + 1) + ": " + rects[i].toString());
        }

        double maxArea = rects[0].getArea();
        for (Rectangle r : rects) {
            if (r.getArea() > maxArea) {
                maxArea = r.getArea();
            }
        }

        System.out.println("\n--- KẾT QUẢ SO SÁNH ---");
        System.out.println("Diện tích lớn nhất là: " + maxArea);

        int countMax = 0;
        String infoMax = "";

        for (int i = 0; i < rects.length; i++) {
            if (rects[i].getArea() == maxArea) {
                countMax++;
                infoMax += "\n+ Hình " + (i + 1) + ": " + rects[i].toString();
            }
        }

        if (countMax > 1) {
            System.out.println("Thông báo: Có " + countMax + " hình có diện tích lớn nhất bằng nhau:");
        } else {
            System.out.println("Thông tin hình có diện tích lớn nhất:");
        }
        System.out.println(infoMax);
    }
}
