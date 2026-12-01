package br.com.baozi.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 public Long getId(){return id;}
 @ManyToOne(optional=false) @JoinColumn(name="cliente_id",nullable=false)
 private Cliente cliente;
 public Cliente getCliente(){return cliente;}
 public void setCliente(Cliente value){this.cliente=value;}
 @ManyToOne(optional=false) @JoinColumn(name="produto_id",nullable=false)
 private Produto produto;
 public Produto getProduto(){return produto;}
 public void setProduto(Produto value){this.produto=value;}
 @Column(nullable=false)
 private Integer quantidade;
 public Integer getQuantidade(){return quantidade;}
 public void setQuantidade(Integer value){this.quantidade=value;}
}
