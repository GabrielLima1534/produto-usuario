package com.login.exemplo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.login.exemplo.entity.Usuario;
import com.login.exemplo.repositories.UsuarioRepository;

@RestController
@CrossOrigin(origins = "*")
public class UsuarioController {

	@Autowired
	UsuarioRepository usuarioRepository;

	@PostMapping(value = "Usuario/cadastro")
	public ResponseEntity<Usuario> saveUser(@RequestBody Usuario user) {
		Usuario usuario = new Usuario(user.getName(), user.getEmail(), user.getPassword());
		usuarioRepository.save(usuario);
		return ResponseEntity.ok(usuario);

	}

	@PostMapping
	public ResponseEntity<?> login(@RequestBody Usuario user) {

		Usuario findUser = usuarioRepository.findByEmail(user.getEmail());
		if (findUser == null) {
			return ResponseEntity.ok("Usuario não encontrado");
		} else {
			if (findUser.getPassword().equals(user.getPassword())) {
				return ResponseEntity.ok("Logado com sucesso!");
			} else {
				return ResponseEntity.ok("Senha incorreta");
			}
		}
	}

	@GetMapping(value = "/usuarios")
	public List<Usuario> listarUsuarios() {
		return usuarioRepository.findAll();
	}

	@GetMapping(value = "{id}")
	public Optional<Usuario> usuarioPorId(@PathVariable int id) {
		return usuarioRepository.findById(id);
	}

	@DeleteMapping(value = "/{id}")

	public ResponseEntity<?> deletar(@PathVariable int id) {

		if (usuarioRepository.existsById(id)) {

			usuarioRepository.deleteById(id);

			return ResponseEntity.status(HttpStatus.OK).body("Excluído com Sucesso!"); // 204

		} else {

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse ID não existe"); // 404

		}

	}

	@PutMapping("/{id}")

	public ResponseEntity<?> atualizar(@PathVariable int id, @RequestBody Usuario novoUsuario) {

		Optional<Usuario> UsuarioExistente = usuarioRepository.findById(id);

		if (UsuarioExistente.isPresent()) {

			Usuario Usuario = UsuarioExistente.get();

			Usuario.setName(novoUsuario.getName());

			Usuario.setPassword(novoUsuario.getPassword());

			usuarioRepository.save(Usuario);

			return ResponseEntity.ok(Usuario);

		} else {

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse ID não existe");

		}

	}

}
