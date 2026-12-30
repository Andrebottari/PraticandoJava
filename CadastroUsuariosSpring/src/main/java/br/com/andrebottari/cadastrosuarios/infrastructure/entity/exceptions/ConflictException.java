package br.com.andrebottari.cadastrosuarios.infrastructure.entity.exceptions;

public class ConflictException extends RuntimeException{ 
    public ConflictException(String mensagem) {
    super(mensagem);
    }

    public ConflictException(String mensagem, Throwable throwable){
    super(mensagem);
    }
}