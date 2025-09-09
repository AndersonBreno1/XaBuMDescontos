package xabumdescontos;

import java.util.Comparator;

public class ComparadorUsuarioPorCupom implements Comparator<Usuario>{

	@Override
	public int compare(Usuario o1, Usuario o2) {
		return o2.getContaCupons() - o1.getContaCupons();
	}

}
