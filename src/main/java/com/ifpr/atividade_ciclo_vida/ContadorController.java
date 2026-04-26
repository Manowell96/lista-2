package com.ifpr.atividade_ciclo_vida;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ContadorController {
    
    // Variável de classe
    private int contador = 0;

    @GetMapping("/contador")
    @ResponseBody
    public String contar() {
        contador++; // Incrementa o valor a cada requisição
        return "Número de acessos: " + contador;
    }
}