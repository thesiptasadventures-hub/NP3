public class animal {
    private String nome;
    private String tipo;
    private int idade;
    public Animal(String nome,String tipo, String idade){
        this.nome = nome;
        this.tipo = tipo;
        this.idade = idade;
    }
    public void animais()
    {
        System.out.println("Animal adicionado");
    }

    public String getNome(){
        return nome;
    }
    public String getTipo(){
        return tipo;
    }
    public int getIdade(){
        return idade;
    }
}
