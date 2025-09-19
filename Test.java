class A{
    A(int a)
    {
        
        
        System.out.println("hello ankita"+a);
    }
} 
class B extends A
{
    B()
    {
        super(100);
        System.out.println("how are you!!");
    }
}
class Test{
    public static void main(String[] args) {
        B r=new B();
        

        
    }
}