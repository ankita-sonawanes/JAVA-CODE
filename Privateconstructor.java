class Privateconstuctor
{
    int a; double b ; String c;
    private Privateconstuctor(){
        a=10;
        b=20.40;
        c="ankita";
        System.out.println(a+" "+b+" "+c);

    }
    public static void main(String[] args) {
       Privateconstuctor r=new Privateconstuctor(); 
    }
}