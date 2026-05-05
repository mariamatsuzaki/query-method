package com.projetoMapeamentoRelacionalMySQL.controler;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoMapeamentoRelacionalMySQL.entity.Turma;
import com.projetoMapeamentoRelacionalMySQL.service.TurmaService;

@RestController
@RequestMapping("/turma")
public class TurmaControler {
	private final TurmaService turmaService;

	public TurmaControler(TurmaService turmaService) {
		this.turmaService = turmaService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Turma> buscarTurmaId(@PathVariable Long id) {
		Turma turma = turmaService.buscarTurmaPorId(id);
		if (turma != null) {
			return ResponseEntity.ok(turma);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Turma>> buscarTodosTurmas() {
		List<Turma> produtos = turmaService.buscarTodosTurmas();
		return ResponseEntity.ok(produtos);
	}

	@PostMapping("/")
	public ResponseEntity<Turma> salvaProduto(@RequestBody Turma turma) {
		Turma saveturma = turmaService.salvarTurma(turma);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveturma);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Turma> alteraProdutos(@PathVariable Long id, @RequestBody Turma turma) {
		Turma atualizaturma = turmaService.atualizarTurma(id, turma);
		if (atualizaturma != null) {
			return ResponseEntity.ok(atualizaturma);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Turma> apagaturma(@PathVariable Long id) {
		boolean apagaturma = turmaService.apagarTurma(id);
		if (apagaturma) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
