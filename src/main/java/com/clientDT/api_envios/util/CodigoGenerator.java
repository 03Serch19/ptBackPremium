package com.clientDT.api_envios.util;

import java.util.UUID;

public class CodigoGenerator {

 public static String generarCodigo(){

   return "ENV-" + UUID.randomUUID()
           .toString()
           .substring(0,8)
           .toUpperCase();

 }

}
