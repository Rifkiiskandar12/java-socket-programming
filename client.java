import java.io.*;
import java.net.*;
import java.util.Scanner;

public class client {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 6666);
            System.out.println("Terhubung ke Server! Ketik 'bye' untuk berhenti.");

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);

            String pesanMasuk, pesanKeluar;

            while (true) {
                // 1. Ketik dan kirim pesan ke Server
                System.out.print("Client (saya): ");
                pesanKeluar = sc.nextLine();
                out.println(pesanKeluar);
                
                if (pesanKeluar.equalsIgnoreCase("bye")) break;

                // 2. Baca balasan dari Server
                if ((pesanMasuk = in.readLine()) != null) {
                    if (pesanMasuk.equalsIgnoreCase("bye")) break;
                    System.out.println("Server: " + pesanMasuk);
                }
            }

            s.close();
            System.out.println("Koneksi ditutup.");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

