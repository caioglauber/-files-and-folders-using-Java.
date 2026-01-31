 package program;

import entities.Product;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class aplication {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>();

        // // Entering manually the file path (file already exists with data)
        System.out.println("Enter file path: ");
        String sourceFileStr = sc.nextLine();

        File sourceFile = new File(sourceFileStr);
        String sourceFolderStr = sourceFile.getParent();

        // // Creating a new directory folder
        boolean success = new File(sourceFolderStr + "\\out").mkdir();

        // Creating a new CSV file to write the new information
        String targetFileStr = sourceFolderStr + "\\out\\summary.csv";

        // Reading the source file
        try (BufferedReader br = new BufferedReader(new FileReader(sourceFileStr))) {

            String itemCsv = br.readLine();

            while (itemCsv != null) {
                String[] fields = itemCsv.split(",");
                String name = fields[0];
                double price = Double.parseDouble(fields[1]);
                int qtd = Integer.parseInt(fields[2]);

                Product p = new Product(name, price, qtd);
                list.add(p);

                itemCsv = br.readLine();
            }

            // Writing the processed data into the new CSV file
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetFileStr))) {

                for (Product p : list) {
                    bw.write(p.getNome() + "," + String.format("%.2f", p.total()));
                    bw.newLine();
                }
                System.out.println(targetFileStr + " - Created");

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();

    }
}
