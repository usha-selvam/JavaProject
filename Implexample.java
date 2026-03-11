import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

// Implementation class
public class Implexample extends UnicastRemoteObject implements Hello {

    protected Implexample() throws RemoteException {
        super();
    }

    @Override
    public String printMsg() throws RemoteException {
        String msg = "This is an example RMI program";
        System.out.println(msg); // Server console
        return msg;               // Client console
    }
}