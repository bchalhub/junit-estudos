package negocio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
    * Classe de teste criada para garantir o funcionamento das principais
    * operações sobre Clientes, realizadas pela classe {@link GerenciadoraClientes}
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

public class GerenciadoraClientesTest {

    private GerenciadoraClientes gerClientes;

    /**
    * Teste básico da pesquisa de um cliente a partir do seu ID.
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

    @Test
    public void testPesquisaCliente() {
        
        // Montagem do Cenário
        
        //Criando alguns clientes:
        int idCLiente01 = 1;
        int idCLiente02 = 2;
        Cliente cliente01 = new Cliente(idCLiente01, "Gustavo Farias", 31, "gugafarias@gmail.com", 1, true);
        Cliente cliente02 = new Cliente(idCLiente02, "Felipe Augusto", 34, "felipeaugusto@gmail.com", 1, true);

        //Inserindo os clientes na lista de clientes do banco
        List<Cliente> clientesDoBanco = new ArrayList<>();
        clientesDoBanco.add(cliente01);
        clientesDoBanco.add(cliente02);

        //Instanciando a classe para receber os parâmetros da lista de clientes
        GerenciadoraClientes gerClientes = new GerenciadoraClientes(clientesDoBanco);

        // Execução

        //Método a ser testado
        Cliente cliente = gerClientes.pesquisaCliente(idCLiente01);

        //Verificação
        assertEquals(idCLiente01, cliente.getId());
        assertEquals("gugafarias@gmail.com", cliente.getEmail());
    }

    /**
    * Teste básico da remoção de um cliente a partir do seu ID.
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

    @Test 
        public void testRemoveCliente(){

        // Montagem do Cenário

        //Criando alguns clientes:
        Cliente cliente01 = new Cliente(1, "Gustavo Farias", 31, "gugafarias@gmail.com", 1, true);
        Cliente cliente02 = new Cliente(2, "Felipe Augusto", 34, "felipeaugusto@gmail.com", 1, true);
        
        //Inserindo os clientes na lista de clientes do banco
        List<Cliente> clientesDoBanco = new ArrayList<>();
        clientesDoBanco.add(cliente01);
        clientesDoBanco.add(cliente02);
        
        //Instanciando a classe para receber os parâmetros da lista de clientes
        GerenciadoraClientes gerClientes = new GerenciadoraClientes(clientesDoBanco);
        /*    Tipo             variável            criação do objeto
        "Está criando uma variável capaz de guardar um objeto da classe GerenciadoraClientes." 
        gerClientes é um objeto que gerencia a lista de clientes.*/

        //Executando o método removeCliente
        boolean clienteRemovido = gerClientes.removeCliente(2);

        //Verificação
        assertTrue(clienteRemovido);
        assertEquals(1, gerClientes.getClientesDoBanco().size()); //o método size está perguntando "Quantos elementos existem nessa lista?"
        assertNull(gerClientes.pesquisaCliente(2));
    
    }
    
    /*Formas de usar assert ("O resultado que o método retornou é o resultado que eu esperava?")
    assertTrue(x)
    assertFalse(x)
    assertEquals(5, x) = assertEquals(valorEsperado, valorObtido), "espero que x seja 5"
    assertNull(x) = espera que o resultado seja nulo
    assertNotNull(x) */
}
