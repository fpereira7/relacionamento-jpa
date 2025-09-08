package com.estudo_noite.relacionamento_jpa;

import com.estudo_noite.relacionamento_jpa.domain.Categoria;
import com.estudo_noite.relacionamento_jpa.domain.Produto;
import com.estudo_noite.relacionamento_jpa.repository.CategoriaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class RelacionamentoJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(RelacionamentoJpaApplication.class, args);
	}

	@Bean
	public CommandLineRunner iniciarDados(CategoriaRepository categoriaRepository) {
		return args -> {
			// Primeira categoria
			Categoria eletronicos = new Categoria();
			eletronicos.setNome("Eletrônicos");

			Produto celular = new Produto();
			celular.setNome("Celular");
			celular.setPreco(1500.00);

			Produto notebook = new Produto();
			notebook.setNome("Notebook");
			notebook.setPreco(3500.00);

			eletronicos.setProdutos(List.of(celular, notebook));

			// Segunda categoria
			Categoria livros = new Categoria();
			livros.setNome("Livros");

			Produto livroJava = new Produto();
			livroJava.setNome("Java Efetivo");
			livroJava.setPreco(120.00);

			Produto livroSpring = new Produto();
			livroSpring.setNome("Spring em Ação");
			livroSpring.setPreco(180.00);

			livros.setProdutos(List.of(livroJava, livroSpring));

			// Salvar no banco (devido ao Cascade.ALL, os produtos serão salvos juntos)
			categoriaRepository.saveAll(List.of(eletronicos, livros));

			System.out.println("Categorias e produtos inseridos com sucesso.");
		};
	}
}