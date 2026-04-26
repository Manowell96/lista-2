# Atividade: Ciclo de Vida e Rotas no Spring Boot

**Aluno:** Manoel Ferreira
**Disciplina:** Desenvolvimento Web III

---

## Respostas do Exercício 2c (LifeCycleController)

**i) Quantas vezes apareceu a mensagem "Chamou o método init"?**
R: Apareceu apenas uma vez. O método com `@PostConstruct` é executado logo após o Spring instanciar o Controller na memória durante a inicialização da aplicação.

**ii) Quantas vezes apareceu a mensagem "Chamou o método service"?**
R: Apareceu toda vez que a rota `/lifecycle` foi acessada. 

**iii) Quantas vezes apareceu a mensagem "Chamou o método destroy"?**
R: Apareceu apenas uma vez, no momento em que a execução da aplicação foi encerrada no terminal (acionando o `@PreDestroy`).

**iv) Atualizando seu navegador muitas vezes, apertando F5 por exemplo, existe algum efeito?**
R: Sim, a cada F5 uma nova requisição é feita, executando o método `service()` novamente e imprimindo a mensagem no console. O `init` não é chamado novamente pois a instância do Controller já está viva na memória.

---

## Respostas do Exercício 2d (ContadorController)

**i) Atributos de classe podem ser compartilhados entre diferentes requisições dentro da aplicação. Em quais situações isso pode ser útil?**
R: É útil para manter dados que precisam ser globais para toda a aplicação e que não dependem de um usuário específico, como contadores gerais do sistema ou configurações em cache.

**ii) Na sua opinião, essa abordagem é adequada para sistemas com múltiplos usuários acessando o sistema simultaneamente?**
R: Não. Como o Spring usa o padrão Singleton para os Controllers (uma única instância para todos), compartilhar variáveis de classe gera concorrência. Se dois usuários acessarem ao mesmo tempo, os dados podem se misturar ou causar inconsistências.

**iii) As informações de uma requisição não são compartilhadas. Dizemos que são "Thread Safe". Explique a importância desse comportamento.**
R: Garantir que o escopo seja "Thread Safe" (como variáveis locais dentro dos métodos) impede que os dados da requisição de um usuário vazem para a requisição de outro. Cada requisição roda de forma isolada, garantindo a integridade dos dados e a segurança da aplicação.