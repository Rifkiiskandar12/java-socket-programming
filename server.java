import java.io.*;
import java.net.*;
import java.util.Scanner;

public class server {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(6666);
            System.out.println("Server siap... Menunggu Client terhubung...");
            Socket s = ss.accept();
            System.out.println("Client terhubung! Ketik 'bye' untuk berhenti.");

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            Scanner sc = new Scanner(System.in); // Untuk membaca input keyboard

            String pesanMasuk, pesanKeluar;

            while (true) {

                // 1. Baca pesan dari Client
                if ((pesanMasuk = in.readLine()) != null) {
                    if (pesanMasuk.equalsIgnoreCase("bye")) break;
                    System.out.println("Client: " + pesanMasuk);
                }

                // 2. Ketik dan kirim balasan ke Client
                System.out.print("Server (saya): ");
                pesanKeluar = sc.nextLine();
                out.println(pesanKeluar);
                
                if (pesanKeluar.equalsIgnoreCase("bye")) break;
            }

            s.close();
            ss.close();
            System.out.println("Koneksi ditutup.");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

