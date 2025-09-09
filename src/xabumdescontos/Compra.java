package xabumdescontos;

public class Compra {
	
	private int codigo;
	private String cpf;
	private double valorTotal;
	private double frete;
	
	public Compra(int codigo, String cpf, double valorTotal, double frete) {
		this.codigo = codigo;
		this.cpf = cpf;
		this.valorTotal = valorTotal;
		this.frete = frete;
	}

	public int getCodigo() {
		return codigo;
	}

	public String getCpf() {
		return cpf;
	}

	public double getValorTotal() {
		return valorTotal;
	}

	public double getFrete() {
		return frete;
	}

	public void setValorTotal(double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public void setFrete(double frete) {
		this.frete = frete;
	}
	
	public void calculaFrete(double desconto) {
		if (this.frete - desconto < 0) setFrete(0);
		
		this.frete -= desconto;
	}
	
	public void calculaValorTotal(double desconto) {
		if (this.valorTotal - desconto < 0) setValorTotal(0);
		
		this.valorTotal -= desconto;
	}
}
