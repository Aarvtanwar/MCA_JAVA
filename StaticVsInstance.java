public class StaticVsInstance {
    static int staticVar = 10;
    int instanceVar = 20;

    public static void main(String[] args) {
        StaticVsInstance obj1 = new StaticVsInstance();
        StaticVsInstance obj2 = new StaticVsInstance();

        obj1.staticVar = 30;
        obj2.instanceVar = 40;

        System.out.println("obj2 staticVar: " + obj2.staticVar);
        System.out.println("obj1 instanceVar: " + obj1.instanceVar);
    }
}

