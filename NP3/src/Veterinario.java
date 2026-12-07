public class Veterinario {
    private String nome;
    private int idade;
    private animal Animal;
    private String especialistaTipo;
    public Veterinario(String nome,int idade, String especialistaTipo){
        this.nome = nome;
        this.idade = idade;
        this.Animal = Animal;
        this.especialistaTipo = especialistaTipo;
    }
    public void Veterinarios(){
        System.out.println("Veterinário adicionado")
    }
    public void mostraDados(){
        System.out.println("Nome do veterinário: "+ nome);
        System.out.println("Animal sendo examinado: "+ Animal);
    }
    public String getNome(){
        return nome;
    }
    public int getIdade(){
        return idade;
    }
    public String getEspecialistaTipo(){
        return especialistaTipo;
    }
    public animal getAnimal(){
        return Animal;
    }
}
