package negocio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
    * Classe de teste criada para garantir o funcionamento das principais
    * operações sobre contas, realizadas pela classe {@link GerenciadoraContas}
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

public class GerenciadoraContasTest {

    private GerenciadoraContas gerContas;

    /**
    * Teste básico da transferência de uma valor da conta de um cliente para o outro, estando ambos os clientes
    * ativos e havendo saldo suficiente para tal transferência ocorrer com sucesso.
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */
    
    @Test
    public void testTransferenciaValor(){

        // Montagem do cenário 

        //Criando alguns clientes
        int idConta01 = 1;
        int idConta02 = 2;
        ContaCorrente conta01 = new ContaCorrente(idConta01, 200, true);
        ContaCorrente conta02 = new ContaCorrente(idConta02, 0, true);

        //Inserindo os clientes criados na lista de clientes do banco
        List<ContaCorrente> contasDoBanco = new ArrayList<>();
        contasDoBanco.add(conta01);
        contasDoBanco.add(conta02);

        //Instanciando a classe para receber os parâmetros da lista de clientes
        gerContas = new GerenciadoraContas(contasDoBanco);

        // Execução

        //Método a ser testado
        boolean sucesso = gerContas.transfereValor(idConta01, 100, idConta02);
        
        //Verificações
        assertTrue(sucesso);
        assertEquals(100, conta02.getSaldo());
        assertEquals(100, conta01.getSaldo());

    }

    /**
    * Teste básico da tentativa de  transferência de uma valor da conta de um cliente para o outro,
    * quando não há saldo suficiente.
    *
    * @author: Bárbara Chalhub
    * @Date: 17/07/2026
    */

    @Test
    public void testTransfereValor_SaldoInsuficiente(){

        // Montagem do Cenário

        //Criando alguns clientes
        int idConta01 = 1;
        int idConta02 = 2;
        ContaCorrente conta01 = new ContaCorrente(idConta01, 100, true);
        ContaCorrente conta02 = new ContaCorrente(idConta02, 0, true);

        //Inserindo os clientes criados na lista de clientes do banco
        List<ContaCorrente> contasDoBanco = new ArrayList<>();
        contasDoBanco.add(conta01);
        contasDoBanco.add(conta02);

        //Instanciando a classe para receber os parâmetros da lista de clientes (criando um objeto)
        gerContas = new GerenciadoraContas(contasDoBanco);

        // Execução

        //Método a ser testado
        boolean sucesso = gerContas.transfereValor(idConta01, 200, idConta02);
        
        //Verificações
        assertFalse(sucesso);
        assertEquals(100, conta01.getSaldo());
        assertEquals(0, conta02.getSaldo());

    }
    
    
}
