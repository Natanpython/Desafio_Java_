package entities;

public class Order {
  private String name;
  private Double altura;
  private Double peso;

  public Order(String name, Double altura, Double peso){
    this.name = name;
    this.altura = altura;
    this.peso = peso;
  }

  public String getName(){
    return this.name;
  }
  public Double getAltura(){
    return this.altura;
  }
  public Double getPeso(){
    return this.peso;
  }

  public void setName(String name){
    this.name = name;
  }
  public void setAltura(Double altura){
    this.altura = altura;
  }
  public void setPeso(Double peso){
    this.peso = peso;
  }
}
