package xabumdescontos;

import java.util.*;

public class XabumDescontosController {
	
	private Map<String, Usuario> usuarios;
	private List<Cupom> cupons;
	
	public XabumDescontosController() {
		this.usuarios = new HashMap<>();
		this.cupons = new ArrayList<>();
	}
	
	public String adicionaUsuario(String nome, String cpf) {
		validaParametro(nome);
		validaParametro(cpf);
		existeUsuario(cpf);
		
		this.usuarios.put(cpf, new Usuario(nome, cpf));
		
		return "Usuario adicionado";
	}
	
	private void existeUsuario(String cpf) {
		if (temUsuario(cpf)) throw new IllegalArgumentException("Usuario já existe");
	}

	private boolean temUsuario(String cpf) {
		return this.usuarios.containsKey(cpf);
	}

	private void validaParametro(String param) {
		if (param == null) throw new NullPointerException("Parâmetro nulo.");
		if ("".equals(param)) throw new IllegalArgumentException("Parâmetro vazio.");
	}

	public Usuario getUsuario(String cpf) {
		return this.usuarios.get(cpf);
	}
	
	public String criaCupomFreteGratis(double maxDesconto) {
		this.cupons.add(new FreteGratis(maxDesconto));
		
		return "Cupom adicionado";
	}
	
	public String criaCupomFreteGratis() {
		this.cupons.add(new FreteGratis(0));
		
		return "Cupom adicionado";
	}
	
	public String criaCupomDescontoFixo(double percentualDesconto, double maxDesconto) {
		this.cupons.add(new DescontoFixo(percentualDesconto, maxDesconto));
		
		return "Cupom adicionado";
	}
	
	public String criaCupomDescontoProgressivo() {
		this.cupons.add(new DescontoProgressivo());
		
		return "Cupom adicionado";
	}
	
	public String addCupomUsuario(String cpf, int indexCupom) {
		getUsuario(cpf).atribuiCupom(getCupom(indexCupom));
		
		return "Cupom atribuido";
	}
	
	public String aplicarDescontoCompra(Compra minhaCompra, int indexCupomUsuario) {
		getUsuario(minhaCompra.getCpf()).aplicaDesconto(minhaCompra, indexCupomUsuario);
		
		return "Desconto aplicado";
	}
	
	public String[] listarUsuariosPorNome() {
		List<Usuario> usuariosLista = new ArrayList<>(usuarios.values());
		Collections.sort(usuariosLista);
		
		return emArray(usuariosLista);
	}
	
	public String[] listarUsuariosPorCuponsTotais() {
		List<Usuario> usuariosLista = new ArrayList<>(usuarios.values());
		Collections.sort(usuariosLista, new ComparadorUsuarioPorCupom());
		
		return emArray(usuariosLista);
	}

	private String[] emArray(List<Usuario> lista) {
		String[] out = new String[lista.size()];
		int idx = 0;
		
		for (Usuario u : lista) {
			out[idx++] = u.toString(); 
		}
		
		return out;
	}

	private Cupom getCupom(int indexCupom) {
		return this.cupons.get(indexCupom);
	}
}
