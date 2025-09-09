package xabumdescontos;

public class DescontoFixo implements Cupom {
	
	private double percentualDesconto;
	private double maxDesconto;
	
	public DescontoFixo(double percentualDesconto, double maxDesconto) {
		this.percentualDesconto = percentualDesconto;
		this.maxDesconto = maxDesconto;
	}

	public double getPercentualDesconto() {
		return percentualDesconto;
	}

	public double getMaxDesconto() {
		return maxDesconto;
	}

	@Override
	public String formataCupom() {
		return "Desconto Fixo de " + percentualDesconto + "%, até no máximo R$ " + maxDesconto;
	}

	@Override
	public void aplicaDesconto(Compra minhaCompra) {
		double desconto = Math.max(minhaCompra.getValorTotal() * percentualDesconto, maxDesconto);
		
		minhaCompra.calculaValorTotal(desconto);;
	}
	
	
}
