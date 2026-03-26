package OOPpackage.InnerClassDemo;


class Medical{

    public void method1(){
        System.out.println("heloo method1");
    }

    class Nurse{

        public void my_nurse(){
            System.out.println("hello nurse method");
        }
    }

    // member class can inherit member class
    class Lab extends Nurse{

        public void lab(){
            System.out.println("yes am a member class that inherite member class");
        }
    }
    static class Ward{

        public void my_ward(){
            System.out.println("hello ward method");
        }
    }

    // member class can inherit static class but static class can not inherit member class
    class Lab1 extends Ward{

        public void lab1(){
            System.out.println("yes am a member class that inherit static class");
        }
    }
    //  static class can not inherit member class
    /*static class Lab2 extends lab1{

    }*/

    // static class can inherit static class
    static  class Appointment extends Ward{

        public void My_doctor(){
            System.out.println("hello doctor method");
        }

        static void admin(){
            System.out.println("this is an admin method");
        }
    }
}
class Reception extends Medical.Appointment{

}


public class InheritInner {

    public static void main(String[] args) {

        Medical md = new Medical();
        Medical.Nurse  obj = md.new Nurse();

        //Medical.Lab1  obj = md.new Lab1();

        obj.my_nurse();
        Medical.Appointment.admin();
        Medical.Appointment apt = new Medical.Appointment();
        //apt.My_doctor();
        //apt.my_ward();

        Reception re = new Reception();
        re.My_doctor();

        Reception.admin();

    }
}
