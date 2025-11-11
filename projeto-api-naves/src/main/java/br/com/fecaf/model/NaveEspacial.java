package br.com.fecaf.model;

public class NaveEspacial {
    private Long id;
    private String nome;
    private String tipo;
    private String fabricante;
    private int anoLancamento;
    private int capacidadePassageiros;
    private double velocidadeMaxima; // km/s
    private String combustivel;
    private String missao;
    private String status;
    private double custoOperacional; // Milhões de USD

    public NaveEspacial() {}

    // --- Getters e Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }

    public int getCapacidadePassageiros() { return capacidadePassageiros; }
    public void setCapacidadePassageiros(int capacidadePassageiros) { this.capacidadePassageiros = capacidadePassageiros; }

    public double getVelocidadeMaxima() { return velocidadeMaxima; }
    public void setVelocidadeMaxima(double velocidadeMaxima) { this.velocidadeMaxima = velocidadeMaxima; }

    public String getCombustivel() { return combustivel; }
    public void setCombustivel(String combustivel) { this.combustivel = combustivel; }

    public String getMissao() { return missao; }
    public void setMissao(String missao) { this.missao = missao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getCustoOperacional() { return custoOperacional; }
    public void setCustoOperacional(double custoOperacional) { this.custoOperacional = custoOperacional; }

    // --- Método toString() ---

    @Override
    public String toString() {
        return "NaveEspacial{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", tipo='" + tipo + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}