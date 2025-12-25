package com.ares.speed.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "descidas")
public class Descida {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    
    private String trilha;
    private double distancia; // em metros
    private long tempo; // em milissegundos
    private double velocidadeMedia; // km/h
    private double velocidadeMaxima; // km/h
    private LocalDateTime dataHora = LocalDateTime.now();
    private boolean valida = true;
    private String motivoInvalidacao;
    private int pontosGanhos = 0;
    
    // Construtor
    public Descida() {}
    
    public Descida(Usuario usuario, String trilha, double distancia, long tempo) {
        this.usuario = usuario;
        this.trilha = trilha;
        this.distancia = distancia;
        this.tempo = tempo;
        this.velocidadeMedia = calcularVelocidadeMedia();
    }
    
    // Método para calcular velocidade média
    public double calcularVelocidadeMedia() {
        if (tempo == 0) return 0;
        double horas = tempo / 3600000.0; // ms para horas
        double km = distancia / 1000.0; // metros para km
        return horas > 0 ? km / horas : 0;
    }
    
    // Método para validar se não é trapaça
    public boolean validarDescida() {
        if (velocidadeMaxima > 80) { // Limite 80 km/h
            this.valida = false;
            this.motivoInvalidacao = "Velocidade máxima acima do permitido (80 km/h)";
            return false;
        }
        
        if (velocidadeMedia > 60) { // Média máxima 60 km/h
            this.valida = false;
            this.motivoInvalidacao = "Velocidade média suspeita";
            return false;
        }
        
        // Calcular pontos (quanto mais rápido, mais pontos)
        if (valida) {
            this.pontosGanhos = (int)((1000 / (tempo / 1000.0)) * 10); // Fórmula de pontos
        }
        
        return valida;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    
    public String getTrilha() { return trilha; }
    public void setTrilha(String trilha) { this.trilha = trilha; }
    
    public double getDistancia() { return distancia; }
    public void setDistancia(double distancia) { this.distancia = distancia; }
    
    public long getTempo() { return tempo; }
    public void setTempo(long tempo) { 
        this.tempo = tempo; 
        this.velocidadeMedia = calcularVelocidadeMedia();
    }
    
    public double getVelocidadeMedia() { return velocidadeMedia; }
    public void setVelocidadeMedia(double velocidadeMedia) { this.velocidadeMedia = velocidadeMedia; }
    
    public double getVelocidadeMaxima() { return velocidadeMaxima; }
    public void setVelocidadeMaxima(double velocidadeMaxima) { this.velocidadeMaxima = velocidadeMaxima; }
    
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    
    public boolean isValida() { return valida; }
    public void setValida(boolean valida) { this.valida = valida; }
    
    public String getMotivoInvalidacao() { return motivoInvalidacao; }
    public void setMotivoInvalidacao(String motivoInvalidacao) { this.motivoInvalidacao = motivoInvalidacao; }
    
    public int getPontosGanhos() { return pontosGanhos; }
    public void setPontosGanhos(int pontosGanhos) { this.pontosGanhos = pontosGanhos; }
}