package com.kodnest.productmanagementsystem;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        HibernateApp app=new HibernateApp();
        Scanner scan=new Scanner(System.in);
        while(true)
        {
        System.out.println("Press 1 to add product");
        System.out.println("Press 2 to get the product");
        System.out.println("Press 3 to delete the product");
        System.out.println("Press 4 to update the product");
        System.out.println("Any other number for TATA BYE BYE");
        
        int choice=scan.nextInt();
        switch (choice)
        {
            case 1:
                app.addProduct();
                break;

            case 2:
                app.getProductById();
                break;

            case 3:
            	app.deleteProduct();
                break;

            case 4:
                app.updateProduct();
                break;

            default:
                app.resourceCleanUp();
                System.out.println("THANK U FOR USING KODNEST'S PMS TATA BYE SEE U");
                return;

        }


        }
        
    }
    
}
