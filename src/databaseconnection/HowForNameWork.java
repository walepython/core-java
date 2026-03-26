package databaseconnection;


class TestName{

    static {
        System.out.println("static block code");
    }

    // instance block
    {
        System.out.println("Instance block code");
    }
}
public class HowForNameWork {
    public static void main(String[] args) throws Exception {

        //new TestName();
        Class.forName("databaseconnection.TestName");
    }
}

