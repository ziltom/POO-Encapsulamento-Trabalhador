public class Trabalhador {

    private String nome;
    private String sobrenome;
    private float salario;

    public Trabalhador(String nome, String sobrenome, float salario){
        this.nome=nome;
        this.sobrenome=sobrenome;
        this.salario=salario;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome=nome;
    }

    public String getSobrenome(){
        return sobrenome;
    }

    public void setSobrenome(String sobrenome){
        this.sobrenome=sobrenome;
    }

    public float getSalario(){
        return salario;
    }

    public void setSalario(float salario){
        this.salario=salario;
    }

    public void forneceAumento(){
        salario += salario * 0.10;
    }

    public String toString(){
        return nome + " " + sobrenome +  " vai receber " + salario + " reais";
    }

}
