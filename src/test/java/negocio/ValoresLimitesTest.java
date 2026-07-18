package negocio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*
throws = avisa que pode lançar uma exceção, fica no uso do método, é um aviso que pode lançar uma exceção.
throw = lança a exceção, fica dentro do método, é a ação de lançar. */

public class ValoresLimitesTest {

    private GerenciadoraClientes gerClientes;
    
    @BeforeEach         //é executado antes de cada teste, ideal para criar o cenário dos testes.
    public void setUp() {

        gerClientes = new GerenciadoraClientes(new ArrayList<>());
    }

    @AfterEach         //é executado depois de cada teste, é utilizado para limpar recursos utilizados durante o teste.
    public void tearDown(){
        gerClientes.limpa();

    }
    
    /**
    * Validação da idade de uma cliente quando a mesma está num intervalo permitido.
    * 
    * @author Bárbara Chalhub
    * @throws IdadeNaoPermitidaException
    * @Date 18/07/2026
    */

    @Test
    public void testClienteIdadeAceitavel() throws IdadeNaoPermitidaException{  //throws avisa que pode lançar uma exceção.
        
        //Montagem do Cenário
        Cliente cliente = new Cliente(1, "Gustavo", 25, "gugafarias@gmail.com", 1, true);

        //Execução
        boolean idadeValida = gerClientes.validaIdade(cliente.getIdade());

        //Verificação
        assertTrue(idadeValida);

    }

    /**
    * Validação da idade de uma cliente quando a mesma está num intervalo permitido, 
    * testando o valor limite de 18 anos (valores limites: 18-65 anos).
    * 
    * @author Bárbara Chalhub
    * @throws IdadeNaoPermitidaException
    * @Date 18/07/2026
    */

    @Test
    public void testClienteIdadeAceitavel_18() throws IdadeNaoPermitidaException{
        
        //Montagem do Cenário
        Cliente cliente = new Cliente(1, "Gustavo", 18, "gugafarias@gmail.com", 1, true);

        //Execução
        boolean idadeValida = gerClientes.validaIdade(cliente.getIdade());

        //Verificação
        assertTrue(idadeValida);

    }

    /**
    * Validação da idade de uma cliente quando a mesma está num intervalo permitido, 
    * testando o valor limite de 65 anos (valores limites: 18-65 anos).
    * 
    * @author Bárbara Chalhub
    * @throws IdadeNaoPermitidaException
    * @Date 18/07/2026
    */

    @Test
    public void testClienteIdadeAceitavel_65() throws IdadeNaoPermitidaException{
        
        //Montagem do Cenário
        Cliente cliente = new Cliente(1, "Gustavo", 65, "gugafarias@gmail.com", 1, true);

        //Execução
        boolean idadeValida = gerClientes.validaIdade(cliente.getIdade());

        //Verificação
        assertTrue(idadeValida);

    }

    /**
    * Validação da idade de uma cliente quando a mesma está abaixo do intervalo permitido, 
    * testando o valor limite de 17 anos (valores limites: 18-65 anos).
    * 
    * @author Bárbara Chalhub
    * @throws IdadeNaoPermitidaException
    * @Date 18/07/2026
    */

    @Test
    public void testClienteIdadeAceitavel_17() throws IdadeNaoPermitidaException{
        
        //Montagem do Cenário
        Cliente cliente = new Cliente(1, "Gustavo", 17, "gugafarias@gmail.com", 1, true);

        //Execução
        try{        //Try significa: "Tente executar esse código."
            gerClientes.validaIdade(cliente.getIdade());
            fail();   //Fail significa: "Se chegou até aqui, algo está errado." Ele força o teste a falhar. Neste caso ele não será executado.         
        } catch (Exception e){  //Catch significa: "Se alguma exceção acontecer, capture ela aqui." Após o erro o código é lançado para o catch por causa da exceção.
        //'Exception e' é uma variável que guarda a exceção.
        
        //Verificação
            assertEquals(IdadeNaoPermitidaException.MSG_IDADE_INVALIDA, e.getMessage());
        }

    }

    /**
    * Validação da idade de uma cliente quando a mesma está abaixo do intervalo permitido, 
    * testando o valor limite de 66 anos (valores limites: 18-65 anos).
    * 
    * @author Bárbara Chalhub
    * @throws IdadeNaoPermitidaException
    * @Date 18/07/2026
    */

    @Test
    public void testClienteIdadeAceitavel_66() throws IdadeNaoPermitidaException{
        
        //Montagem do Cenário
        Cliente cliente = new Cliente(1, "Gustavo", 66, "gugafarias@gmail.com", 1, true);

        //Execução
        try{
            gerClientes.validaIdade(cliente.getIdade());
            fail();            
        } catch (Exception e){
            //Verificação
            assertEquals(IdadeNaoPermitidaException.MSG_IDADE_INVALIDA, e.getMessage());
        }

    }


}
