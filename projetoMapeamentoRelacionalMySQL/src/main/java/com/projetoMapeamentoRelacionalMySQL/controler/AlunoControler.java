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

import com.projetoMapeamentoRelacionalMySQL.entity.Aluno;
import com.projetoMapeamentoRelacionalMySQL.service.AlunoService;

@RestController
@RequestMapping("/aluno")
public class AlunoControler {
	private final AlunoService alunoService;

	public AlunoControler(AlunoService alunoService) {
		this.alunoService = alunoService;
	}
	@GetMapping("/cidade/{cidade}")
	public ResponseEntity<List<Aluno>> buscarAlunosPorCidade(@PathVariable String cidade) {
		List<Aluno> alunos= alunoService.buscarAlunosPorCidade(cidade);
			return ResponseEntity.ok(alunos);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Aluno>> buscarAlunos() {
		List<Aluno> alunos = alunoService.buscarTodosAlunos();
		return ResponseEntity.ok(alunos);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Aluno> buscarAlunoId(@PathVariable Long id) {
		Aluno aluno = alunoService.buscarAlunoPorId(id);
		if (aluno != null) {
			return ResponseEntity.ok(aluno);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PostMapping("/")
	public ResponseEntity<Aluno> salvaProduto(@RequestBody Aluno aluno) {
		Aluno savealuno = alunoService.salvarAluno(aluno);
		return ResponseEntity.status(HttpStatus.CREATED).body(savealuno);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Aluno> alteraProdutos(@PathVariable Long id, @RequestBody Aluno aluno) {
		Aluno atualizaaluno = alunoService.atualizarAluno(id, aluno);
		if (atualizaaluno != null) {
			return ResponseEntity.ok(atualizaaluno);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Aluno> apagaaluno(@PathVariable Long id) {
		boolean apagaaluno = alunoService.apagarAluno(id);
		if (apagaaluno) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
