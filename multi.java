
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
class c extends B
{
    void rem(){
        a=10;b=20;
        c=a%b;
        System.out.println("module"+c);
    }

}
class multi
{
    public static void main(String[] args){
        c r=new c();
        r.add();
        r.sub();
        r.multi();
        r.div();
        r.rem();
        
    }
    

}