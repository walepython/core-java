package OOPpackage.interfacepackage;

@FunctionalInterface
interface MyDemo1{

    void show();
}


public class InterfaceWithLambda {

    public static void main(String[] args) {

        /*MyDemo1 dem = new MyDemo1() {
            public void show(){
                System.out.println("Hello my method in anonymous interface again");
            }
        };
        dem.show();*/

       /* MyDemo1 dem = ()-> System.out.println("Hello my method in anonymous interface again");

        dem.show()*/

        MyDemo1 demo = ()->{
            System.out.println("hello my method in lambda expression");
            System.out.println("hello my method in lambda expression again");
            System.out.println("hello my method in lambda expression again last time");
        };

        demo.show();

        // In summary, before you can implement a lambda expression, the Interface most be a functional Interface
    }
}
