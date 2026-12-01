package br.com.baozi.controller;
import br.com.baozi.model.*;
import br.com.baozi.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
@RestController @RequestMapping("/api/pedidos")
public class PedidoController {
 private final PedidoRepository repo;
 private final ClienteRepository clientes; private final ProdutoRepository produtos;
 public record Entrada(Long clienteId, Long produtoId, Integer quantidade) {}
 public PedidoController(PedidoRepository repo, ClienteRepository clientes, ProdutoRepository produtos){this.repo=repo;this.clientes=clientes;this.produtos=produtos;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Pedido criar(@RequestBody Entrada body) { if(body.clienteId()==null || body.produtoId()==null || body.quantidade()==null || body.quantidade()<=0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Pedido inválido"); Pedido p=new Pedido(); p.setCliente(clientes.findById(body.clienteId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND))); p.setProduto(produtos.findById(body.produtoId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND))); p.setQuantidade(body.quantidade()); return repo.save(p); }
 @GetMapping public List<Pedido> listar() {return repo.findAll();}
 @GetMapping("/{id}") public Pedido consultar(@PathVariable Long id) {return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void apagar(@PathVariable Long id) {consultar(id); try {repo.deleteById(id);repo.flush();} catch(DataIntegrityViolationException ex) {throw new ResponseStatusException(HttpStatus.CONFLICT,"Registro vinculado a pedido");}}
}