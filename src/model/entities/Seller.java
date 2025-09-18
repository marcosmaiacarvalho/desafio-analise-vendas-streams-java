package model.entities;

import java.util.Objects;

/**
 * Representa um vendedor, identificado pelo nome. A classe é imutável.
 */
public class Seller {

	private final String name;

	public Seller(String name) {
		this.name = name;
	}

	// Contrato hashCode e equals baseado no nome, essencial para o
	// funcionamento correto do Collectors.groupingBy com Seller como chave.
	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seller other = (Seller) obj;
		return Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return name;
	}

	public String getName() {
		return name;
	}
}