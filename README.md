# Sistema de Envio de Pessoas Cliente-Servidor

Sistema cliente-servidor desenvolvido em Java que demonstra a comunicação via sockets e serialização de objetos, utilizando interface gráfica Swing para envio de informações de pessoas.

## Descrição

Este projeto implementa uma aplicação distribuída básica com arquitetura cliente-servidor. O cliente captura dados de uma pessoa através de uma interface gráfica e os envia ao servidor através da rede. O servidor recebe esses dados, os processa e retorna uma confirmação ao cliente. A aplicação demonstra conceitos fundamentais de programação distribuída, incluindo comunicação em rede, serialização de objetos e processamento concorrente.

## Funcionalidades

O sistema oferece as seguintes capacidades:

- Captura de dados de pessoa (nome e idade) através de interface gráfica
- Validação de dados no lado do cliente
- Envio de objetos serializados através da rede
- Processamento concorrente de múltiplos clientes no servidor
- Confirmação de recebimento e feedback ao usuário
- Tratamento de erros de conexão e validação

## Tecnologias Utilizadas

- Java SE
- Java Swing para interface gráfica
- Sockets TCP/IP para comunicação em rede
- Serialização de objetos Java
- Multithreading para processamento concorrente
- Programação assíncrona com Threads

## Estrutura do Projeto

O projeto está organizado nas seguintes classes:

### Pessoa
Classe modelo que representa uma pessoa no sistema. Contém os atributos nome e idade, com seus respectivos métodos de acesso. Implementa a interface Serializable para permitir a transmissão via rede através de serialização.

### Servidor
Classe responsável por receber as conexões dos clientes e processar as requisições. Opera na porta 54321 e utiliza threads separadas para cada cliente, permitindo o atendimento simultâneo de múltiplas conexões. Exibe no console as informações recebidas e envia confirmação de volta ao cliente.

### ClientHandler
Classe interna do Servidor que implementa Runnable. Cada instância processa a comunicação com um cliente específico em uma thread separada, garantindo que o servidor não bloqueie durante o processamento.

### Cliente
Interface gráfica desenvolvida em Swing que permite ao usuário inserir dados de uma pessoa e enviá-los ao servidor. Implementa validações de entrada, comunicação assíncrona para não bloquear a interface, e exibe o retorno do servidor em uma área de texto.

## Como Executar

### Pré-requisitos

- JDK 8 ou superior instalado
- Configuração da variável de ambiente JAVA_HOME

### Execução do Servidor

1. Compile a classe Servidor:
```bash
javac src/src/Servidor.java
```

2. Execute o servidor:
```bash
java src.Servidor
```

O servidor ficará em execução e exibirá a mensagem indicando que está aguardando conexões na porta 54321.

### Execução do Cliente

1. Certifique-se de que o servidor está em execução.

2. Compile a classe Cliente:
```bash
javac src/src/Cliente.java
```

3. Execute o cliente:
```bash
java src.Cliente
```

A interface gráfica será exibida, permitindo o cadastro de pessoas.

## Fluxo de Funcionamento

1. O usuário inicia o servidor, que passa a aguardar conexões
2. O usuário inicia o cliente e preenche os campos nome e idade
3. Ao clicar em "Enviar", o sistema valida os dados localmente
4. O cliente estabelece conexão TCP com o servidor
5. O objeto Pessoa é serializado e enviado através do socket
6. O servidor recebe o objeto, desserializa e exibe as informações no console
7. O servidor envia uma mensagem de confirmação ao cliente
8. O cliente recebe e exibe a confirmação na área de retorno
9. A conexão é encerrada

## Validações Implementadas

O sistema implementa as seguintes validações:

- Campo nome não pode estar vazio
- Campo idade não pode estar vazio
- Idade deve ser um número inteiro válido
- Idade deve estar entre 0 e 150 anos
- Tratamento de erros de conexão com mensagens amigáveis

## Características Técnicas

### Comunicação em Rede
- Utiliza protocolo TCP/IP para garantir entrega confiável
- Porta padrão: 54321
- Host padrão: localhost (127.0.0.1)

### Serialização
- Objetos da classe Pessoa são serializados para transmissão
- Utiliza ObjectOutputStream e ObjectInputStream
- Implementa serialVersionUID para controle de versão

### Concorrência
- Servidor suporta múltiplos clientes simultâneos
- Cada cliente é processado em uma thread separada
- Interface gráfica não bloqueia durante operações de rede

### Interface Gráfica
- Desenvolvida com Java Swing
- Layout posicionamento absoluto para controle preciso
- Componentes com estilo visual customizado
- Feedback visual durante operações

## Tratamento de Erros

O sistema trata os seguintes cenários de erro:

- Servidor não está rodando
- Falha na conexão de rede
- Dados inválidos fornecidos pelo usuário
- Erro ao receber resposta do servidor
- Erro ao fechar recursos de rede

## Melhorias Futuras

Possíveis expansões do sistema:

- Persistência dos dados recebidos em banco de dados
- Implementação de mais campos na classe Pessoa
- Sistema de autenticação
- Criptografia na comunicação
- Interface para visualização de histórico no servidor
- Configuração dinâmica de host e porta
- Validações mais robustas (CPF, email, etc)
- Log de operações em arquivo
- Painel de administração no servidor
- Suporte a múltiplos tipos de objetos

## Considerações de Segurança

Esta é uma aplicação educacional e não implementa medidas de segurança adequadas para uso em produção. Em um ambiente real, seria necessário:

- Criptografia SSL/TLS para comunicação
- Autenticação de usuários
- Validação de dados no servidor
- Proteção contra ataques de negação de serviço
- Limitação de taxa de requisições

## Arquitetura

O sistema segue o padrão arquitetural cliente-servidor clássico:

**Cliente**: Interface rica que interage com o usuário, coleta dados e os envia ao servidor. Responsável pela validação inicial dos dados e apresentação de resultados.

**Servidor**: Componente que aguarda conexões, processa requisições e retorna respostas. Opera de forma assíncrona utilizando threads para cada conexão.

**Comunicação**: Baseada em sockets TCP/IP com serialização de objetos Java, garantindo tipo seguro e facilidade de implementação.

## Autor

Desenvolvido como projeto acadêmico de sistemas distribuídos e programação em rede.

## Licença

Este projeto foi desenvolvido para fins educacionais.