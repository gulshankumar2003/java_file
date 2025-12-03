class Circle{
    double radius;
    Circle(double r){
        radius = r;
    }

    void area(){
        double area= 3.14*radius*radius;
        System.out.println("Area: "+area);

    }
    public static void main(String[] args)
    {
        Circle c1 = new Circle(5.0);
        c1.area();

    }
    
}