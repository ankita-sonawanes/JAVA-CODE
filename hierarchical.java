
class A
{
    int a,b,c;
    void add(){
        a=10;
        b=20;
        c=a+b;
        System.out.println("sum:"+c);
    }
    void sub(){
            a=200;
            b=300;
            c=a-b;
            System.out.println("sub"+c);
        }

    }


class B extends A
{
    void multi()
    {
        a=10;
        b=20;
        c=a*b;
        System.out.println("multiplication"+c);

    }
    void div()
    {
        a=10;
        b=20;
        c=a/b;
        System.out.println("division"+c);
    }


}
class c extends A
{
    void rem(){
        a=10;b=20;
        c=a%b;
        System.out.println("module"+c);
    }

}
class hierarchical
{
    public static void main(String[] args){
        c r=new c();
        B r2=new B();
        r2.add();
        r2.sub();
        r2.multi();
        r2.div();
        r.rem();
        r.add();
        r.sub();
        
    }
    

}