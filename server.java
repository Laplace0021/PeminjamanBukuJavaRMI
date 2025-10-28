import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class server{
    public static void main (String[] args){
        try{
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("pinjam",new peminjaman());
            System.out.println("Server siap...");
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}