package xabumdescontos;

public class DescontoProgressivo implements Cupom {

	public DescontoProgressivo() {
	}

	@Override
	public String formataCupom() {
		return "Desconto Progressivo, 1%, 5% ou 10%";
	}

	@Override
	public void aplicaDesconto(Compra minhaCompra) {
		double valorCompra = minhaCompra.getValorTotal();
		double desconto = 0;
		
		if (valorCompra <= 100) {
			desconto = valorCompra * 0.01;
		} else if (valorCompra <= 500) {
			desconto = valorCompra * 0.05;
		} else {
			desconto = valorCompra * 0.1;
		}
		
		minhaCompra.calculaValorTotal(desconto);
	}
	
	
}
