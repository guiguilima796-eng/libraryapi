package io.github.guigol.libraryapi.repository;

import io.github.guigol.libraryapi.Service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TransationTest {
    @Autowired
    public TransacaoService transacaoService;

    @Test
    public void testTransaction() {
        transacaoService.realizarTransacao();
    }

    @Test
    public void testAtualizacaoSemAtualizar() {
        transacaoService.atualizacaoSemAtualizar();
    }
}
