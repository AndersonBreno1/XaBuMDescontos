package xabumdescontos;

import java.util.*;

public class Usuario implements Comparable<Usuario> {
	
	private String nome;
	private String cpf;
	private List<Cupom> cupons;
	private int contaCupons;

	public String getNome() {
		return nome;
	}

	public void setContaCupons(int contaCupons) {
		this.contaCupons = contaCupons;
	}

	public Usuario(String nome, String cpf) {
		this.nome = nome;
		this.cpf = cpf;
		this.cupons = new ArrayList<>();
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(cpf);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(cpf, other.cpf);
	}
	
	public String getCpf() {
		return cpf;
	}
	
	public void atribuiCupom(Cupom cupom) {
		this.cupons.add(cupom);
		this.contaCupons++;
	}
	
	public Cupom getCupom(int id) {
		return this.cupons.get(id);
	}
	
	public int getContaCupons() {
		return contaCupons;
	}

	@Override
	public String toString() {
		return nome + " - " + cpf;
	}

	public void aplicaDesconto(Compra minhaCompra, int indexCupom) {
		getCupom(indexCupom).aplicaDesconto(minhaCompra);
		cupons.remove(indexCupom);
	}
	
	public String[] listarCupons() {
		List<String> out = new ArrayList<>();
		
		out.add(toString());
		out.add(detalhaCupons());
		
		for (Cupom c : cupons) {
			out.add(c.formataCupom());
		}
		
		return emArray(out);
	}

	private String[] emArray(List<String> lista) {
		String[] out = new String[lista.size()];
		int idx = 0;
		
		for (String elem : lista) {
			out[idx++] = elem; 
		}
		
		return out;
	}

	private String detalhaCupons() {
		return contaCupons + " cupons - " + cupons.size() + " cupons ativos";
	}

	@Override
	public int compareTo(Usuario o) {
		return nome.compareTo(o.getNome());
	}
	
	
}
