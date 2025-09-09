package xabumdescontos;

public class FreteGratis implements Cupom {
	
	private double maxDesconto;

	public FreteGratis(double maxDesconto) {
		this.maxDesconto = maxDesconto;
	}

	public double getMaxDesconto() {
		return maxDesconto;
	}

	@Override
	public String formataCupom() {
		if (maxDesconto == 0) return "Frete Grátis";
		
		return "Desconto de até R$ " + maxDesconto + " no Frete";
	}

	@Override
	public void aplicaDesconto(Compra minhaCompra) {
		if (maxDesconto == 0) minhaCompra.setFrete(maxDesconto);
		
		minhaCompra.calculaFrete(maxDesconto);
	}
	
	
}
