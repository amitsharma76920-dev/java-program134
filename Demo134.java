class A
{
    A()
    {
        String name = "amit";
        int roll = 81808;
        float per = 89.40f;
        String college = "iist";

        for(int i = 1; i <= 5; i++)
        {
            System.out.println(name);
            System.out.println(roll++);
            System.out.println(college);
            System.out.println(per++);
        }
    }

    static void show()
    {
        String name = "amit";
        int roll = 81808;
        float per = 89.40f;
        String college = "iist";

        for(int i = 1; i <= 5; i++)
        {
            System.out.println(name);
            System.out.println(roll++);
            System.out.println(college);
            System.out.println(per++);
        }
    }
}

class Demo134
{
    public static void main(String ar[])
    {
        A a1 = new A();
        a1.show();
		A b1 =new A();
    }
}