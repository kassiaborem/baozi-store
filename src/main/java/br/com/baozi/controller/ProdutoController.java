package br.com.baozi.controller;
import br.com.baozi.model.*;
import br.com.baozi.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
@RestController @RequestMapping("/api/produtos")
public class ProdutoController {
 private final ProdutoRepository repo;
  public ProdutoController(ProdutoRepository repo){this.repo=repo;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Produto criar(@RequestBody Produto body) { if(body.getNome()==null || body.getNome().isBlank() || body.getPreco()==null || body.getPreco().signum()<=0 || body.getEstoque()==null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST); return repo.save(body); }
 @GetMapping public List<Produto> listar() {return repo.findAll();}
 @GetMapping("/{id}") public Produto consultar(@PathVariable Long id) {return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void apagar(@PathVariable Long id) {consultar(id); try {repo.deleteById(id);repo.flush();} catch(DataIntegrityViolationException ex) {throw new ResponseStatusException(HttpStatus.CONFLICT,"Registro vinculado a pedido");}}
}