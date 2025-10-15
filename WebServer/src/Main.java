import java.io.*;
import java.net.*;

public class Main {

    public static void main(String[] args) {

        try (ServerSocket sunucu = new ServerSocket(1989)) {
            System.out.println("Sunucu 1989 portunda başlatıldı.");

            while (true) {

                Socket istemci = sunucu.accept();

                BufferedReader girdi = new BufferedReader(new InputStreamReader(istemci.getInputStream()));
                PrintWriter cikti = new PrintWriter(istemci.getOutputStream());

                String istekSatiri = girdi.readLine();
                System.out.println("Gelen istek: " + istekSatiri);

                 String htmlIcerik = """
                        <html>
                        <head>
                            <title>Benim Web Sunucum</title>
                            <style>
                                body {
                                    background-color:white;
                                    font-family: Arial, sans-serif;
                                    padding: 20px;
                                    color: black;
                                }
                                h1 {
                                    color:blue;
                                    font-size: 36px;
                                }
                                h2 {
                                    color: blue;
                                    font-size: 28px;
                                }
                                p {
                                    font-size: 18px;
                                    line-height: 1.6;
                                }
                            </style>
                        </head>
                        <body>
                            <h1>Ad Soyad: Fatma Sude Gök</h1>
                            <h2>Öğrenci No: 1230505048</h2>
                            <p>
                                Merhaba, ben Sude. Yazılım mühendisliği 3. sınıf öğrencisiyim.
                                Java konusuna özel bir ilgim var.
                                Boş zamanlarımda yeni teknolojileri öğrenmeyi severim.
                            </p>
                        </body>
                        </html>
                        """;

                cikti.println("HTTP/1.1 200 OK");
                cikti.println("Content-Type: text/html; charset=UTF-8");
                cikti.println("Content-Length: " + htmlIcerik.getBytes().length);
                cikti.println();
                cikti.println(htmlIcerik);
                cikti.flush();

                // Bağlantıyı kapat
                istemci.close();
            }

        } catch (IOException exception) {
            System.out.println("Sunucu başlatılamadı: " + exception.getMessage());
        }
    }
}
