package com.ms.gestion_mercado.dto;

import lombok.Data;

@Data
public class SuccessResponse<T> {
    private String msg;
    private int codigo;
    private T data;

    public SuccessResponse() {
    }

    public SuccessResponse(String msg, int codigo, T data) {
        this.msg = msg;
        this.codigo = codigo;
        this.data = data;
    }
}
