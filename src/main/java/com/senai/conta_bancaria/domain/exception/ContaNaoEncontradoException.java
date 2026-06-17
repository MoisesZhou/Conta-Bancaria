package com.senai.conta_bancaria.domain.exception;

public class ContaNaoEncontradoException extends RuntimeException {
    public ContaNaoEncontradoException(String message) {
        super(message);
    }
}
