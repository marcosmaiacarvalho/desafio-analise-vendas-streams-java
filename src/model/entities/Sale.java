package model.entities;

/**
 * Representa um registo de venda. A classe é imutável para garantir a
 * integridade dos dados.
 */
public class Sale {

	private final Integer month;
	private final Integer year;
	private final Integer items;
	private final Double total;

	// Composição: Uma Venda possui um Vendedor.
	private final Seller seller;

	public Sale(Integer month, Integer year, Seller seller, Integer items, Double total) {
		this.month = month;
		this.year = year;
		this.seller = seller;
		this.items = items;
		this.total = total;
	}

	public Double averagePrice() {
		return total / items;
	}

	@Override
	public String toString() {
		return String.format("%d/%d, %s, %d, %.2f, pm = %.2f", month, year, seller, items, total, averagePrice());
	}

	public Double getTotal() {
		return total;
	}

	public Seller getSeller() {
		return seller;
	}
}