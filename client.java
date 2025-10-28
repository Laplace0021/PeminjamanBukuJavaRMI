import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class client{
    public static void main (String[] args){
        try{
            Registry registry = LocateRegistry.getRegistry("localhost",1099);
            pinjam service = (pinjam) registry.lookup("pinjam");
            Scanner input = new Scanner(System.in);
            System.out.print("Masukkan judul buku yang ingin dipinjam: ");
            String judulBuku = input.nextLine();
            System.out.print("Masukkan tanggal pengembalian (dd-mm-yyyy): ");
            String tanggalPengembalian = input.nextLine();
            String response = service.pinjamBuku(judulBuku ,tanggalPengembalian);
            System.out.println(response);
        } catch (Exception e){
            e.printStackTrace();    
        }
    }
}