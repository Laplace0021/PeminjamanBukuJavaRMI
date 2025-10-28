import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class peminjaman extends UnicastRemoteObject implements pinjam{ 
    protected peminjaman() throws RemoteException{
        super();
    }

    public String pinjamBuku(String judulBuku, String tanggalPengembalian) throws RemoteException{
        return "Anda berhasil meminjam buku "+ judulBuku + " sampai tanggal "+ tanggalPengembalian;
    }
}