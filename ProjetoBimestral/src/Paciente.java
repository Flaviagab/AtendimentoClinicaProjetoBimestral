public class Paciente {

    private int id;
    String nome;
    int idade;
    String sintoma;

    private static int contador = 0;

    public Paciente(String nome, int idade, String sintoma){
        this.id = ++contador;
        this.nome = nome;
        this.idade = idade;
        this.sintoma = sintoma;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

        public int getIdade() {
        return idade;
    }

    public String getSintoma() {
        return sintoma;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSintoma(String sintoma) {
        this.sintoma = sintoma;
    }

    public String exibirInfo(){
        return "Id: " + id + " | Nome: " + nome + " | Idade: " + idade + " | Sintoma: " + sintoma;
    }

}
