package com.clientDT.api_envios.controller;
import com.clientDT.api_envios.model.Envio;
import com.clientDT.api_envios.service.EnvioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/tracking")
@RequiredArgsConstructor
public class TrackingController {

    private final EnvioService envioService;

    @GetMapping("/{codigo}")
    public Envio tracking(@PathVariable String codigo){

        return envioService.tracking(codigo);
    }
}