package OOPpackage.interfacepackage;

// type of interface
// 1. Normal Interface: this is the type that has more than one abstract method
// 2. Single Abstract Method(sam) or functional interface: this is the type that has only one abstract method
// 3. Marker Interface: this is the type that has no abstract method.(example is serializable)


class  Status{

    public void showstat(){

        System.out.println("in status class method ");
    }
}

interface MyWriter{

    int c = 6;

    void show();
    void show1();

}

@FunctionalInterface
interface MyWriterNew{

    void newshow();
    //void show(); // this can not accept more than 1 method because is a single or functional interface
}

class Tesla implements MyWriter{

    @Override
    public void show(){
        System.out.println();
    }

    @Override
    public void show1(){
        System.out.println();
    }
}


class MyPen extends Status implements MyWriter{

    public void show(){
        System.out.println("this is a pen");
    }

    @Override
    public void show1(){

    }
}

class MyPencil implements MyWriter,MyWriterNew{

    public void show(){
        System.out.println("this is a pencil");
    }

    @Override
    public void show1(){

    }
    public void newshow(){
        System.out.println("this is a pencil in NewShow method");
    }

}

interface  NewIterface extends MyWriter{


}

class MyKit{

    public void display(MyWriter w){

        w.show();
    }
}


public class InterfaceDemo {

    public static void main(String[] args) {

       // MyWriter mpen = new MyWriter();
        MyKit k = new MyKit();

        MyWriter mpen = new MyPen();
//        Status mpen1 = new MyPen();
//        MyPen mpen1 = new MyPen();
        MyPencil mp = new MyPencil();
        k.display(mp);
        mpen.show();

    }
}
