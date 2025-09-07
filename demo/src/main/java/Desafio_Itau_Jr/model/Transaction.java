package Desafio_Itau_Jr.model;

import java.time.OffsetDateTime;


public class Transaction {

    private double valor;
    private OffsetDateTime dataHora;

    public Transation(final double valor, final OffsetTableContigSpace dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public double getValor() {
        return valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }
}