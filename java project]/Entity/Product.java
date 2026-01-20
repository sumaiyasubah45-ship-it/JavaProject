package Entity;

import java.io.*;
import javax.swing.*;

public class Product
{
    private String name;
    private String type;
    private String code;
    private String gender;
    private String size;
    private String fabric;
    private String color;
    private String price;
    private int quantity;

    private File file;
    private FileWriter fwriter;

    public Product() { }

    public Product(String name, String type, String code, String gender,
                   String size, String fabric, String color,
                   String price, int quantity)
    {
        this.name = name;
        this.type = type;
        this.code = code;
        this.gender = gender;
        this.size = size;
        this.fabric = fabric;
        this.color = color;
        this.price = price;
        this.quantity = quantity;
    }

    public void insertProduct()
    {
        try
        {
            file = new File("./Data/productdata.txt");

            if (!file.exists())
            {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            fwriter = new FileWriter(file, true);

            fwriter.write("========================================\n");
            fwriter.write("Name          : " + name + "\n");
            fwriter.write("Product Type  : " + type + "\n");
            fwriter.write("Product Code  : " + code + "\n");
            fwriter.write("Gender        : " + gender + "\n");
            fwriter.write("Size          : " + size + "\n");
            fwriter.write("Fabric        : " + fabric + "\n");
            fwriter.write("Color         : " + color + "\n");
            fwriter.write("Price         : " + price + "\n");
            fwriter.write("Quantity      : " + quantity + "\n");
            fwriter.write("========================================\n\n");

            fwriter.flush();
            fwriter.close();
        }
        catch (IOException ioe)
        {
            ioe.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error writing product data");
        }
    }
}
