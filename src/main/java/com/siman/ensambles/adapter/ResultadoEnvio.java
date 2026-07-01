package com.siman.ensambles.adapter;

public record ResultadoEnvio(boolean exitoso, Integer codigoHttp, String mensaje, String rutaArchivo) {
}
