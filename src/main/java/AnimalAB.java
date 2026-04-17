public abstract class AnimalAB implements AnimalIF {

    protected String nome;
    protected String tipoAnimal;
    protected String habitat;
    protected double altura;
    protected double peso;
    protected int idade;
    protected int qtdComida;
    protected int qtdMovida;
    protected int qtdDormida;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoAnimal() {
        return tipoAnimal;
    }

    public void setTipoAnimal(String tipoAnimal) {
        this.tipoAnimal = tipoAnimal;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getQtdComida() {
        return qtdComida;
    }

    public void setQtdComida(int qtdComida) {
        this.qtdComida = qtdComida;
    }

    public int getQtdMovida() {
        return qtdMovida;
    }

    public void setQtdMovida(int qtdMovida) {
        this.qtdMovida = qtdMovida;
    }

    public int getQtdDormida() {
        return qtdDormida;
    }

    public void setQtdDormida(int qtdDormida) {
        this.qtdDormida = qtdDormida;
    }
}