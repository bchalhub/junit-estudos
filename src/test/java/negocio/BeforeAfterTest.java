package negocio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
    * Classe de teste criada para garantir o funcionamento das principais
    * operações sobre Clientes, realizadas pela classe {@link GerenciadoraClientes}.
    * 
    * Utilizando as funções @BeforeEach, @AfterEach para aprendizado.
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

public class BeforeAfterTest {

    private GerenciadoraClientes gerClientes;
    private int idCLiente01 = 1;
    private int idCLiente02 = 2;

    @BeforeEach         //é executado antes de cada teste, ideal para criar o cenário dos testes.
    public void setUp(){
        
        // Montagem do Cenário
        
        //Criando alguns clientes:
        Cliente cliente01 = new Cliente(idCLiente01, "Gustavo Farias", 31, "gugafarias@gmail.com", 1, true);
        Cliente cliente02 = new Cliente(idCLiente02, "Felipe Augusto", 34, "felipeaugusto@gmail.com", 1, true);

        //Inserindo os clientes na lista de clientes do banco
        List<Cliente> clientesDoBanco = new ArrayList<>();
        clientesDoBanco.add(cliente01);
        clientesDoBanco.add(cliente02);

        //Instanciando a classe para receber os parâmetros da lista de clientes
        gerClientes = new GerenciadoraClientes(clientesDoBanco);

        System.out.println("BeforeEach foi executado");
    }


    @AfterEach         //é executado depois de cada teste, é utilizado para limpar recursos utilizados durante o teste.
    public void tearDown(){
        gerClientes.limpa();

        System.out.println("AfterEach foi executado");
    }


    /**
    * Teste básico da pesquisa de um cliente a partir do seu ID.
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

    @Test
    public void testPesquisaCliente() {
        
        // Execução

        //Método a ser testado - pesquisaCliente()
        Cliente cliente = gerClientes.pesquisaCliente(idCLiente01);

        //Verificação
        assertEquals(idCLiente01, cliente.getId());
        assertEquals("gugafarias@gmail.com", cliente.getEmail());
    }

    /**
    * Teste básico da pesquisa de um cliente que não existe.
    *
    * @author: Bárbara Chalhub
    * @Date: 18/07/2026
    */

    @Test
    public void testPesquisaClienteInexistente() {
        
        // Execução

        //Método a ser testado - pesquisaCliente()
        Cliente cliente = gerClientes.pesquisaCliente(1001);

        //Verificação
        assertNull(cliente);
    }
    
    /**
    * Teste básico da remoção de um cliente a partir do seu ID.
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

    @Test 
        public void testRemoveCliente(){

        // Execução

        //Método a ser testado - removeCliente()
        boolean clienteRemovido = gerClientes.removeCliente(idCLiente02);

        //Verificação
        assertTrue(clienteRemovido);
        assertEquals(1, gerClientes.getClientesDoBanco().size()); //o método size está perguntando "Quantos elementos existem nessa lista?"
        assertNull(gerClientes.pesquisaCliente(idCLiente02));
    
    }

    /**
    * Teste básico da remoção de um cliente que não existe.
    *
    * @author: Bárbara Chalhub
    * @Date: 18/07/2026
    */

    @Test 
        public void testRemoveClienteInexistente(){

        // Execução

        //Método a ser testado - removeCliente()
        boolean clienteRemovido = gerClientes.removeCliente(1001);

        //Verificação
        assertFalse(clienteRemovido);
        assertEquals(2, gerClientes.getClientesDoBanco().size()); //o método size está perguntando "Quantos elementos existem nessa lista?"
        
    
    }

    

}
