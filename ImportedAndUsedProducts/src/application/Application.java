package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

public class Application {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		ArrayList<Product> products = new ArrayList<>();
		
		System.out.print("Enter number of products: ");
		int n = sc.nextInt();
		
		for (int i = 0; i < n; i++) {
			System.out.println("Product #" + i + " data: ");
			System.out.print("Common, used or imported(c/u/i)? ");
			char c = sc.next().charAt(0);
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Price: ");
			double price = sc.nextDouble();
			if(c == 'i') {
				System.out.print("Custos fee: ");
				double customsfee = sc.nextDouble();
				products.add(new ImportedProduct(name, price, customsfee));
			}else if(c == 'u') {
				System.out.print("Manufacturedate (DD/MM/YYYY): ");
				LocalDate date = LocalDate.parse(sc.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
				products.add(new UsedProduct(name, price, date));
			}else {
				products.add(new Product(name, price));
			}
		}
		
		System.out.println("PRICE TAGS: ");
		
		for (Product product: products) {
			System.out.println(product.priceTag());
		}
	}

}
