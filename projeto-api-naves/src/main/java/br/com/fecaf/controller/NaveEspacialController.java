package br.com.fecaf.controller;

import br.com.fecaf.model.NaveEspacial;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.annotation.PostConstruct;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/naves")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class NaveEspacialController {

    private List<NaveEspacial> naves = new ArrayList<>();
    private AtomicLong counter = new AtomicLong(0);

    // Carregamento de JSON
    @PostConstruct
    public void carregarJson() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            InputStream inputStream = getClass().getResourceAsStream("/data/naves.json");
            List<NaveEspacial> navesJson = objectMapper.readValue(inputStream, new TypeReference<List<NaveEspacial>>() {});
            this.naves.addAll(navesJson);
            this.naves.stream().mapToLong(NaveEspacial::getId).max().ifPresent(maxId -> counter.set(maxId));
            System.out.println("✅ JSON de naves espaciais carregado: " + this.naves.size() + " naves.");
        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar o JSON de naves: " + e.getMessage());
        }
    }

    // 1. GET (Read All)
    @GetMapping
    public List<NaveEspacial> listarNaves() {
        return naves;
    }

    // 2. GET (Read by ID)
    @GetMapping("/{id}")
    public ResponseEntity<NaveEspacial> buscarPorId(@PathVariable Long id) {
        Optional<NaveEspacial> nave = naves.stream().filter(n -> n.getId().equals(id)).findFirst();
        return nave.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 3. POST (Create)
    @PostMapping
    public ResponseEntity<NaveEspacial> criarNave(@RequestBody NaveEspacial novaNave) {
        Long novoId = counter.incrementAndGet();
        novaNave.setId(novoId);
        naves.add(novaNave);
        return ResponseEntity.status(201).body(novaNave);
    }

    // 4. PUT (Update)
    @PutMapping("/{id}")
    public ResponseEntity<NaveEspacial> atualizarNave(@PathVariable Long id, @RequestBody NaveEspacial naveAtualizada) {
        Optional<NaveEspacial> naveExistente = naves.stream().filter(n -> n.getId().equals(id)).findFirst();
        if (naveExistente.isPresent()) {
            NaveEspacial n = naveExistente.get();

            // Atualização de todos os atributos
            n.setNome(naveAtualizada.getNome());
            n.setTipo(naveAtualizada.getTipo());
            n.setFabricante(naveAtualizada.getFabricante());
            n.setAnoLancamento(naveAtualizada.getAnoLancamento());
            n.setCapacidadePassageiros(naveAtualizada.getCapacidadePassageiros());
            n.setVelocidadeMaxima(naveAtualizada.getVelocidadeMaxima());
            n.setCombustivel(naveAtualizada.getCombustivel());
            n.setMissao(naveAtualizada.getMissao());
            n.setStatus(naveAtualizada.getStatus());
            n.setCustoOperacional(naveAtualizada.getCustoOperacional());

            return ResponseEntity.ok(n);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. DELETE (Delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarNave(@PathVariable Long id) {
        boolean removido = naves.removeIf(n -> n.getId().equals(id));
        return removido ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}