package com.empresa.pedidos.common.utils;

import

public class ValidarPedidos {
    public static boolean esValido(EstadoPedido estado) {
        return estado != EstadoPedido.ERROR;
    }
}
