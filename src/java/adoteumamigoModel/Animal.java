package adoteumamigoModel;

import java.math.BigDecimal;

public class Animal {
    private int id;
    private int idTutor;
    private String sexo;
    private int idade;
    private String raca;
    private BigDecimal peso;
    private String especie;
    private String descricao;
    private String imagemUrl;
    private String status;
    
    public Animal() {}
    
    public Animal(int idTutor, String sexo, int idade, String raca, 
                  BigDecimal peso, String especie, String descricao, 
                  String imagemUrl, String status) {
        this.idTutor = idTutor;
        this.sexo = sexo;
        this.idade = idade;
        this.raca = raca;
        this.peso = peso;
        this.especie = especie;
        this.descricao = descricao;
        this.imagemUrl = imagemUrl;
        this.status = status;
    }
    

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getIdTutor() { return idTutor; }
    public void setIdTutor(int idTutor) { this.idTutor = idTutor; }
    
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    
    public String getRaca() { return raca; }
    public void setRaca(String raca) { this.raca = raca; }
    
    public BigDecimal getPeso() { return peso; }
    public void setPeso(BigDecimal peso) { this.peso = peso; }
    
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}