<div align="center">
<a href="https://www.fiap.com.br" target="_blank">
    <img src="https://on.fiap.com.br/theme/fiap/postech/pos-tech.png" height="100px" alt="FIAP" class="center"/>
</a>

[![Java11](https://img.shields.io/badge/devel-Java-brightgreen)](https://docs.oracle.com/en/java/javase/11)
[![SpringBoot](https://img.shields.io/badge/framework-SpringBoot-brightgreen)](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle)
</div>

# ReverseLog

API de logística reversa: cuida de pedidos, garantia e reembolso na devolução de produtos. Trabalho em grupo da fase 1 da Pós Tech FIAP.

**Stack:** Java 11, Spring Boot 2.1, Spring Data JPA, PostgreSQL, H2 nos testes.

# TRABALHO DE CONCLUSÃO - FASE 1 - PRIMEIROS PASSOS COM SPRING

## A) Software

**Pré-requisitos:** Java 11 e PostgreSQL com um banco chamado `springboot_course`.

```shell
git clone https://github.com/marcello222/reversLog.git
cd reversLog
export DB_USER=postgres
export DB_PASSWORD=sua-senha
sh mvnw clean package
java -jar target/reverseLog-0.0.1-SNAPSHOT.jar
```

A API sobe em `http://localhost:8080` com dados de exemplo. O perfil `dev` recria as tabelas a cada início, então use um banco só para este projeto.

| Método | Rota | O que faz |
|---|---|---|
| GET, POST | `/users` | Lista ou cria clientes |
| GET, PUT, DELETE | `/users/{id}` | Busca, atualiza ou remove um cliente |
| GET, POST | `/orders` | Lista ou cria pedidos (o POST recebe uma lista) |
| GET, POST | `/reversal` | Lista ou cria reembolsos (o POST recebe uma lista) |
| GET | `/products`, `/categories` | Lista produtos ou categorias |

As rotas de pedidos, reembolsos, produtos e categorias também aceitam `/{id}` para buscar um item. Um id que não existe devolve 404.

Para rodar os testes, que usam H2 em memória: `sh mvnw test`.

## B) Documentação

### 1. Resumo

**1.1. História**

O Sistema de Gerenciamento de Devoluções foi desenvolvido para atender à necessidade de automatizar o processo de devolução de produtos em uma empresa de varejo. O sistema anterior era manual e ineficiente, o que causava atrasos no processamento das devoluções e insatisfação dos clientes.

**1.2. Motivação**

O principal fator que motivou o desenvolvimento do Sistema de Gerenciamento de Devoluções foi a necessidade de:

-   **Aumentar a eficiência do processo de devolução de produtos:** O sistema manual era lento e sujeito a erros, o que causava atrasos no processamento das devoluções e insatisfação dos clientes. O novo sistema automatiza o processo, o que permite que as devoluções sejam processadas mais rapidamente e com mais precisão.
-   **Melhorar a experiência do cliente:** O novo sistema oferece aos clientes uma maneira rápida e fácil de solicitar a devolução de produtos. O sistema também fornece aos clientes informações sobre o status de suas devoluções, o que ajuda a reduzir a frustração.
-   **Reduzir custos:** O sistema automatizado ajuda a reduzir custos ao eliminar a necessidade de trabalho manual. O sistema também ajuda a reduzir custos ao prevenir fraudes e erros.

**1.3. Justificativa**

O Sistema de Gerenciamento de Devoluções oferece vários benefícios para a empresa, incluindo:

-   **Maior eficiência:** O sistema automatiza o processo de devolução de produtos, o que permite que as devoluções sejam processadas mais rapidamente e com mais precisão.
-   **Melhor experiência do cliente:** O sistema oferece aos clientes uma maneira rápida e fácil de solicitar a devolução de produtos. O sistema também fornece aos clientes informações sobre o status de suas devoluções, o que ajuda a reduzir a frustração.
-   **Menores custos:** O sistema automatizado ajuda a reduzir custos ao eliminar a necessidade de trabalho manual. O sistema também ajuda a reduzir custos ao prevenir fraudes e erros.

**1.4. Arquitetura Proposta**

A arquitetura DDD proposta para o Sistema de Gerenciamento de Devoluções é composta pelos seguintes componentes:

-   **Agregação de produtos:** Este agregado é responsável por gerenciar informações sobre produtos, incluindo nome, descrição, preço e estoque.
-   **Agregação de pedidos:** Este agregado é responsável por gerenciar informações sobre pedidos, incluindo data do pedido, valor do pedido e itens do pedido.
-   **Agregação de devoluções:** Este agregado é responsável por gerenciar informações sobre devoluções, incluindo data da devolução, motivo da devolução e itens da devolução.

<p align="center">
  <img src="images/arquitetura-1.png" alt="Arquitetura" />
</p>


- **1.5. Domínio e Subdomínio**

O domínio principal do Sistema de Gerenciamento de Devoluções é o **domínio de gerenciamento de devoluções**. Este domínio é responsável por gerenciar o processo de devolução de produtos.

O domínio de gerenciamento de devoluções é composto pelos seguintes subdomínios:

-   **Subdomínio de produtos:** Este subdomínio é responsável por gerenciar informações sobre produtos.

-   **Subdomínio de pedidos:** Este subdomínio é responsável por gerenciar informações sobre pedidos.

-   **Subdomínio de devoluções:** Este subdomínio é responsável por gerenciar informações sobre devoluções.

**1.6. Eventos**

-   **Cliente solicita devolução:** Este evento é disparado quando um cliente solicita a devolução de um produto.

-   **Produto é recebido:** Este evento é disparado quando o produto devolvido é recebibo.

-   **Aprovação/Rejeição da devolução:** Disparado após a análise do motivo da devolução e condição do produto.

-   **Reembolso emitido:** Disparado após a aprovação da devolução e processamento do reembolso para o cliente.


### 2. Comandos

-   **Comando "Solicitar Devolução":** Enviado pelo cliente através do sistema para iniciar o processo de devolução.
-   **Comando "Registrar Recebimento":** Registrado pelo funcionário do armazém após o recebimento do produto devolvido.
-   **Comando "Aprovar Devolução":** Enviado por um funcionário autorizado após a análise do motivo e condição do produto.
-   **Comando "Reembolsar Cliente":** Enviado para o sistema financeiro para processar o reembolso do cliente após a aprovação da devolução.

###  3. Agregados

-   **Pedido:** O agregado Pedido pode gerenciar o histórico e informações do pedido associado à devolução.
-   **Produto:** O agregado Produto pode gerenciar informações do produto devolvido, incluindo quantidade e detalhes do item.
-   **Devolução:** O agregado Devolução pode ser o principal responsável por gerenciar o processo de devolução, incluindo o motivo, status, itens devolvidos e histórico de eventos relacionados.

###  4. Fluxo do Processo

1.  **Cliente solicita devolução:** Cliente envia o comando "Solicitar Devolução" através do sistema.

2.  **Pedido/Produto atualizado:** O sistema atualiza o status do pedido associado e/ou registra a devolução no agregado Produto (dependendo da implementação).

3.  **Produto é enviado:** Cliente envia o produto para o armazém.

4.  **Produto é recebido:** Funcionário do armazém registra o recebimento do produto com o comando "Registrar Recebimento".

5.  **Devolução criada/atualizada:** O sistema cria ou atualiza o agregado Devolução com base nas informações do produto recebido.

6.  **Análise da devolução:** Funcionário autorizado analisa o motivo da devolução e condição do produto.

7.  **Aprovação/Rejeição da devolução:**

    -   **Aprovação:** Comando "Aprovar Devolução" é enviado para registrar a aprovação.
    -   **Rejeição:** Sistema registra a rejeição e notifica o cliente.
8.  **Reembolso processado (se aplicável):** Comando "Reembolsar Cliente" é enviado para processar o reembolso.


###  5. Event Storming

-   O Event Storming foi elaborado utilizando a ferramenta online **MIRO**
[![LINK]](https://miro.com/app/board/uXjVKDBngmI=/)

<p align="center">
  <img src="images/event-storming-1.png" alt="Event Storming" />
  <img src="images/event-storming-2.png" alt="Event Storming" />
  <img src="images/event-storming-3.png" alt="Event Storming" />
  <img src="images/event-storming-4.png" alt="Event Storming" />
  <img src="images/event-storming-5.png" alt="Event Storming" />
  <img src="images/event-storming-6.png" alt="Event Storming" />
</p>

###  6. Backlog

Durante o desenvolvimento de um projeto, é comum encontrar tarefas que ainda não foram concluídas, seja por questões de prioridade ou por exigirem mais tempo e esforço. Para organizar e priorizar essas pendências, criamos o backlog. Abaixo estão algumas das tarefas planejadas para serem desenvolvidas no futuro:

-   Criação dos Map Struct para mapear objetos de DTO para Entity, e vice-versa.
-   Criação da camada de Serviço de toda implementação de regra de negócio, utilizando alguns Design Parterns como Strategy, entre outros.
-   Criação de Interface de Serviço.
-   Criação de Interface de Controller.
-   Definir e Viabilizar como será o recebimento do retorno da central de análise de produto.

## C) Participantes

-   RM353873 - Kleuber Costa
-   RM354111 - Felipe Oliveira
-   RM354482 - Letícia Oliveira
-   RM354525 - Marcello Caseiro
-   RM355621 - Paulo Bof
