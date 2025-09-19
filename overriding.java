class Shape
{
    void draw(){
        System.out.println("canot say shape type");
    }
}
class Square extends Shape
{
    @Override
    
    void draw(){
        super.draw();
        System.out.println("square shape");
    }

}
class overriding
{

    public static void main(String[] args) {
        Shape r=new Square();
        r.draw();
    }
}