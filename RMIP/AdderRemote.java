import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class AdderRemote extends UnicastRemoteObject implements Adder {

    // Constructor must declare throws RemoteException
    public AdderRemote() throws RemoteException {
        super();
    }

    // Method must declare throws RemoteException
    public int add(int x, int y) throws RemoteException {
        return x + y;
    }
}
