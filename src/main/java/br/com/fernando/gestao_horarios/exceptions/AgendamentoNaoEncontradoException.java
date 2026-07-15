package br.com.fernando.gestao_horarios.exceptions;

public class AgendamentoNaoEncontradoException extends RuntimeException {
    public AgendamentoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}