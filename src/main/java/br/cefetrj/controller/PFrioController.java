package br.cefetrj.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;
import br.cefetrj.service.PFrioService;
import br.cefetrj.model.PFrio;
import br.cefetrj.to.input.PFrioToInput;
import br.cefetrj.to.output.PFrioToOutput;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@RestController
@RequestMapping(value = "/pFrios", produces = MediaType.APPLICATION_JSON_VALUE)
@Api(value = "/pFrios", tags = { "PFrios - PFrioController" })
public class PFrioController {
    private final PFrioService pFrioService;

    @Autowired
    public PFrioController(PFrioService pFrioService) {
        this.pFrioService = pFrioService;
    }

    @PostMapping
    @ApiOperation(value = "Salvar registro", notes = "Salva um novo registro no banco de dados")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PFrioToOutput> save(@RequestBody PFrioToInput input) {
        final var pFrio = input.build();

        final PFrio created = pFrioService.save(pFrio);

        return new ResponseEntity<>(new PFrioToOutput(created), HttpStatus.CREATED);
    }

    @PutMapping
    @ApiOperation(value = "Atualizar registro", notes = "Atualiza um registro existente no banco de dados")
    public ResponseEntity<PFrioToOutput> edit(@RequestBody PFrioToInput input) {

        final PFrio updated = pFrioService.update(input.build());

        return new ResponseEntity<>(new PFrioToOutput(updated), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}")
    @ApiOperation(value = "Pesquisar por ID", notes = "Retorna o registro de acordo com o ID repassado")
    public ResponseEntity<PFrioToOutput> findById(@PathVariable("id") Integer id) {

        return ResponseEntity.ok(pFrioService.findById(id).map(PFrioToOutput::new).orElse(null));

    }

    @GetMapping
    @ApiOperation(value = "Listar todos", notes = "Retorna todos os registros")
    public ResponseEntity<List<PFrioToOutput>> findAll() {

        return ResponseEntity.ok(pFrioService.findAll().stream().map(PFrioToOutput::new).toList());

    }

    @DeleteExchange("/{id}")
    @ApiOperation(value = "Deletar por ID", notes = "Remove o registro de acordo com o ID repassado")
    public ResponseEntity<Void> deleteById(@PathVariable("id") Integer id) {

        pFrioService.delete(id);
        return ResponseEntity.noContent().build();

    }
}