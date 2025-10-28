import java.rmi.Remote;
import java.rmi.RemoteException;

public interface pinjam extends Remote{
    String pinjamBuku(String judulBuku, String tanggalPengembalian) throws RemoteException;
}