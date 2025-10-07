package gitpackage;

public class Utente {
	private String nome;
	private String genero;
	private int idade;
	private float altura;
	private int peso;
	
	public Utente(String nome, String genero, int idade, float altura, int peso) {
		this.nome = nome;
		this.genero = genero;
		this.idade = idade;
		this.altura = altura;
		this.peso = peso;
	}
	
	public String getNome() {
		return nome;
	}
	
	public String getGenero() {
		return genero;
	}
	
	public int getIdade(){
		return idade;
	}
	
	public float getAltura() {
		return altura;
	}
	
	public int getPeso() {
		return peso;
	}
	
	public void setIdade(int idade) { 
		this.idade = idade; 
	}
	public void setAltura(float altura) { 
		this.altura = altura; 
	}
	public void setPeso(int peso) { 
		this.peso = peso; 
	}
	
	public float calcularIMC() {
		return peso/ (altura * altura);
	}
	
	public void imprimirIMC() {
	    System.out.println("Nome: " + nome);
	    System.out.println("Altura: " + altura + " m");
	    System.out.println("Peso: " + peso + " kg");
	    System.out.printf("IMC: %.2f%n", calcularIMC());
	}
	
	@Override
	public String toString() {
	    return "Utente{" +
	           "nome='" + nome + '\'' +
	           ", genero='" + genero + '\'' +
	           ", idade=" + idade +
	           ", altura=" + altura +
	           ", peso=" + peso +
	           '}';
	}
}
