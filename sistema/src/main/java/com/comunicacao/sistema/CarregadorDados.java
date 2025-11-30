package com.comunicacao.sistema;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.comunicacao.sistema.entidades.Cliente;
import com.comunicacao.sistema.entidades.Funcionario;
import com.comunicacao.sistema.entidades.ProdutoServico;
import com.comunicacao.sistema.entidades.Veiculo;
import com.comunicacao.sistema.entidades.Venda;
import com.comunicacao.sistema.repositorios.RepositorioCliente;
import com.comunicacao.sistema.repositorios.RepositorioFuncionario;
import com.comunicacao.sistema.repositorios.RepositorioProdutoServico;
import com.comunicacao.sistema.repositorios.RepositorioVeiculo;
import com.comunicacao.sistema.repositorios.RepositorioVenda;

@Component
public class CarregadorDados implements CommandLineRunner {

    private final RepositorioCliente repoCliente;
    private final RepositorioFuncionario repoFunc;
    private final RepositorioProdutoServico repoProd;
    private final RepositorioVeiculo repoVeic;
    private final RepositorioVenda repoVenda;

    public CarregadorDados(RepositorioCliente repoCliente, RepositorioFuncionario repoFunc,
            RepositorioProdutoServico repoProd, RepositorioVeiculo repoVeic, RepositorioVenda repoVenda) {
        this.repoCliente = repoCliente;
        this.repoFunc = repoFunc;
        this.repoProd = repoProd;
        this.repoVeic = repoVeic;
        this.repoVenda = repoVenda;
    }

    @Override
    public void run(String... args) throws Exception {
        Cliente c1 = new Cliente();
        c1.setNome("Carlos Silva");
        c1.setDocumento("12345678900");
        c1.setTelefone("(11)99999-0000");
        c1.setEndereco("Rua A, 123");
        c1.setEmpresa("Toyota-SP");
        repoCliente.save(c1);

        Funcionario f1 = new Funcionario();
        f1.setNome("Joao Souza");
        f1.setDocumento("98765432100");
        f1.setPerfil("Mecanico");
        f1.setTelefone("(11)88888-0000");
        f1.setEndereco("Av B, 45");
        f1.setEmpresa("Toyota-SP");
        repoFunc.save(f1);

        ProdutoServico p1 = new ProdutoServico();
        p1.setNome("Troca de Oleo");
        p1.setDescricao("Troca de óleo e filtro");
        p1.setValor(new BigDecimal("199.90"));
        p1.setEmpresa("Toyota-SP");
        repoProd.save(p1);

        Veiculo v1 = new Veiculo();
        v1.setPlaca("ABC-1234");
        v1.setModelo("Corolla 2020");
        v1.setClienteNome(c1.getNome());
        v1.setEmpresa("Toyota-SP");
        repoVeic.save(v1);

        Venda venda1 = new Venda();
        venda1.setEmpresa("Toyota-SP");
        venda1.setItem(p1.getNome());
        venda1.setValor(p1.getValor());
        venda1.setData(LocalDate.now().minusDays(2));
        repoVenda.save(venda1);

        Venda venda2 = new Venda();
        venda2.setEmpresa("Toyota-SP");
        venda2.setItem("Filtro de ar");
        venda2.setValor(new BigDecimal("49.90"));
        venda2.setData(LocalDate.now().minusDays(1));
        repoVenda.save(venda2);
    }
}
