package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import model.entities.Sale;
import model.entities.Seller;

public class Program {

	public static void main(String[] args) {

		// Valida se o caminho do arquivo foi passado como argumento.
		if (args.length == 0) {
			System.out.println("Erro: Forneça o caminho do arquivo como um argumento do programa.");
			return;
		}
		
		// Garante o uso do ponto (.) como separador decimal.
		Locale.setDefault(Locale.US);

		String filePath = args[0];
		List<Sale> sales = new ArrayList<>();

		// Bloco try-with-resources para garantir o fecho automático do arquivo.
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

			String line = br.readLine();
			while (line != null) {
				sales.add(createSale(line));
				line = br.readLine();
			}

		} catch (IOException e) {
			System.out.println("Erro: " + e.getMessage());
		}

		Map<Seller, Double> totalSalesPerSellers = getTotalSalesPerSellers(sales);

		showReport(totalSalesPerSellers);
	}
	
	private static Sale createSale(String line) {
		String[] fields = line.split(",");
		int month = Integer.parseInt(fields[0]);
		int year = Integer.parseInt(fields[1]);
		Seller seller = new Seller(fields[2]);
		int items = Integer.parseInt(fields[3]);
		double total = Double.parseDouble(fields[4]);

		return new Sale(month, year, seller, items, total);
	}

	// Agrupa as vendas por vendedor (objeto Seller) e soma o total de cada um.
	private static Map<Seller, Double> getTotalSalesPerSellers(List<Sale> sales) {
		return sales.stream().
				collect(Collectors.groupingBy(Sale::getSeller, 
						Collectors.summingDouble(Sale::getTotal)));
	}

	// Ordena o resultado em ordem decrescente de valor total vendido antes de imprimir.
	private static void showReport(Map<Seller, Double> totalSalesPerSellers) {
		totalSalesPerSellers.entrySet().stream()
			.sorted((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()))
			.forEach(entry -> System.out.printf("%s - $ %.2f %n", entry.getKey(), entry.getValue()));
	}
}
