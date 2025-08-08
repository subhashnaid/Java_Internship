import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class FileEncryptor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file path to process: ");
        String inputFile = sc.nextLine();

        System.out.print("Enter output file path: ");
        String outputFile = sc.nextLine();

        System.out.print("Enter secret key (integer): ");
        int key = sc.nextInt();

        System.out.print("Do you want to Encrypt or Decrypt? (E/D): ");
        char choice = sc.next().toUpperCase().charAt(0);

        try {
            FileInputStream fis = new FileInputStream(inputFile);
            FileOutputStream fos = new FileOutputStream(outputFile);

            int ch;
            while ((ch = fis.read()) != -1) {
                fos.write(ch ^ key);  // XOR operation for both encryption & decryption
            }

            fis.close();
            fos.close();

            if (choice == 'E') {
                System.out.println("✅ File encrypted successfully.");
            } else {
                System.out.println("✅ File decrypted successfully.");
            }

        } catch (IOException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        sc.close();
    }
}
