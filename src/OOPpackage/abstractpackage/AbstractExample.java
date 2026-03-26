package OOPpackage.abstractpackage;

abstract class Writer{

    public abstract void show();
}

class Pen extends Writer{
    public void show(){
        System.out.println("this is a pen");
    }
}

class Pencil extends Writer{
    public void show(){
        System.out.println("this is a pencil");
    }
}

class Marker extends Writer{
    public void show(){
        System.out.println("this is a marker");
    }
}

class Kit{

    public void display(Writer p){
        p.show();
    }

    /*public void display(Pen p){
        p.show();
    }

    public void display(Pencil p){
        p.show();
    }

    public void display(Marker p){
        p.show();
    }*/

}
public class AbstractExample {

    public static void main(String[] args) {

        Pen p = new Pen();
        Pencil pc = new Pencil();
        Marker mk = new Marker();

        Kit k = new Kit();
        k.display(p);
        k.display(pc);
        k.display(mk);
    }
}
