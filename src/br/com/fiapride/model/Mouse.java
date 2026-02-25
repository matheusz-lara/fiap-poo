package br.com.fiapride.model;

public class Mouse {
	public int dpi;
	public String modoConexao;
	public boolean clique;
	public int eixoX;
	public int eixoY;
	public int eixoXInicial;
	public int eixoYInicial;

	public int[] mexerCursor(int dpi, String modoConexao,int eixoX,int eixoY,int eixoXInicial, int eixoYInicial) {
		int eixoXFinal;
		int eixoYFinal;
		int[] coordenadas = {0,0};
		
		if (modoConexao != null) {
			eixoXFinal = dpi*(eixoXInicial + eixoX);
			eixoYFinal = dpi*(eixoYInicial + eixoY);
			coordenadas[0] = eixoXFinal;
			coordenadas[1] = eixoYFinal;

			System.out.println("Seu cursor está na posição:" + "("+ eixoXFinal + ";" + eixoYFinal + ")");
			return coordenadas;
		}else {
			System.out.println("Seu mouse não está conectado! Conecte e tente novamente.");
			
		}return coordenadas;

	}

}