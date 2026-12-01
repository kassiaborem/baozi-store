package br.com.baozi.controller;
import br.com.baozi.model.*;
import br.com.baozi.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
@RestController @RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteRepository repo;
  public ClienteController(ClienteRepository repo){this.repo=repo;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Cliente criar(@RequestBody Cliente body) { if(body.getNome()==null || body.getNome().isBlank() || body.getClienteDesde()==null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST); return repo.save(body); }
 @GetMapping public List<Cliente> listar() {return repo.findAll();}
 @GetMapping("/{id}") public Cliente consultar(@PathVariable Long id) {return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void apagar(@PathVariable Long id) {consultar(id); try {repo.deleteById(id);repo.flush();} catch(DataIntegrityViolationException ex) {throw new ResponseStatusException(HttpStatus.CONFLICT,"Registro vinculado a pedido");}}
}