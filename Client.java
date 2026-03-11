import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            // Lookup using port 1100
            Hello obj = (Hello) Naming.lookup("rmi://localhost:1100/Hello");

            System.out.println(obj.printMsg());
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}