//SIMPLE INHERITANCE
class A
{
    int roll,marks;
    String name;
    void input()
    {
        System.out.println("enter roll name,marks");
    }

}
class B extends A
{
    void disp(){
        roll=1;
        name="Ankita";
        marks=100;
        System.out.println(roll+ " " +name+ " " +marks);
    }
    public static void main(String[] g) {
        B r=new B();
        r.input();
        r.disp();
    }
}

