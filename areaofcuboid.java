class Cuboid
{
    double l;
    double b;
    Cuboid(double l ,double b)
    {
        this.l=l;
        this.b=b;
    }
}
class Area extends Cuboid 
{
   Area(double l,double b,double w)
   {
       super(l, b);
       double area = 2 * (l*b+b*w+w*l);
       System.out.println(area);
   }
}
public class areaofcuboid {
    public static void main(String[] args) {
        Area ob1 = new Area(7, 8, 5);
    }
}
