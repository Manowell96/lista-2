package com.ifpr.atividade_ciclo_vida;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Controller // Indica que esta classe é um componente gerenciado pelo Spring
public class LifeCycleController {

    // Executado logo após o Spring criar o objeto e injetar as dependências
    @PostConstruct
    public void init() {
        System.out.println("*** Chamou o método init ***"); 
    }

    // Executado imediatamente antes do Spring remover o objeto da memória (ao parar o app)
    @PreDestroy
    public void destroy() {
        System.out.println("*** Chamou o método destroy ***"); 
    }

    @GetMapping("/lifecycle") // Define a rota de acesso
    @ResponseBody // Garante que o retorno seja o texto puro, sem buscar um HTML
    public String service() {
        System.out.println("*** Chamou o método service ***");
        return "Verifique o console do seu VS Code!";
    }
}