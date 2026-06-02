# Sistema de Validação de Login e Senha - Chain of Responsibility

Este projeto implementa um sistema de validação de credenciais (login e senha) utilizando o **padrão de projeto Chain of Responsibility** em Java.

## Funcionalidades de Validação

O sistema verifica as seguintes regras, em ordem:

1. **Login cadastrado** – O login deve existir em uma lista pré-definida.
2. **Senha com maiúscula** – Pelo menos um caractere em maiúsculo (A-Z).
3. **Senha com minúscula** – Pelo menos um caractere em minúsculo (a-z).
4. **Senha com caractere especial** – Pelo menos um dos seguintes: `@ # $ % & *`
5. **Senha com número** – Pelo menos um dígito (0-9).
6. **Sem três números consecutivos** – A senha não pode conter sequências como `123`, `456`, etc.
7. **Tamanho mínimo** – Pelo menos 8 caracteres.
8. **Tamanho máximo** – No máximo 16 caracteres.

## Estrutura do Projeto

src/
├── main/
│ └── java/
│ └── com/
│ └── example/
│ ├── chain/
│ │ ├── Handler.java # Interface base
│ │ ├── AbstractHandler.java # Classe abstrata com next
│ │ ├── LoginRegisteredHandler.java
│ │ ├── PasswordUppercaseHandler.java
│ │ ├── PasswordLowercaseHandler.java
│ │ ├── PasswordSpecialCharHandler.java
│ │ ├── PasswordNumberHandler.java
│ │ ├── PasswordNoThreeConsecutiveNumbersHandler.java
│ │ ├── PasswordMinLengthHandler.java
│ │ └── PasswordMaxLengthHandler.java
│ ├── model/
│ │ └── LoginPasswordRequest.java # Objeto que carrega login/senha
│ └── Main.java # Ponto de entrada
└── README.md



## Como Executar

### Pré-requisitos
- JDK 11 ou superior
- Terminal / Prompt de comando

### Passos

1. **Clone ou copie os arquivos** para uma pasta local mantendo a estrutura de diretórios.

2. **Compile os arquivos Java**:
   ```bash
   javac src/main/java/com/example/Main.java -d out

3. **Execute o progama**
java -cp out com.example.Main

4. **interaja – Informe o login e a senha quando solicitado.**


Exemplo de Uso
Login e senha válidos
text
Digite o login: admin
Digite a senha: Admin@1234
✅ Login e senha válidos! Acesso permitido.
Senha inválida (sem maiúscula)
text
Digite o login: admin
Digite a senha: admin@1234
❌ Acesso negado: Erro: A senha deve conter pelo menos um caractere maiúsculo.
Três números consecutivos
text
Digite o login: admin
Digite a senha: Admin@1234
❌ Acesso negado: Erro: A senha não pode conter três números consecutivos.
Login não cadastrado
text
Digite o login: inexistente
Digite a senha: Qualquer123!
❌ Acesso negado: Erro: Login não cadastrado.
Personalização
Para alterar os logins pré‑cadastrados, edite a linha em Main.java:

java
Set<String> registeredLogins = Set.of("usuario1", "admin", "joao_silva");
Para adicionar/remover regras, crie novos handlers estendendo AbstractHandler e insira‑os na cadeia em Main.java.



Conceito Aplicado
Chain of Responsibility permite que múltiplos objetos (handlers) tenham a oportunidade de processar uma solicitação. Cada handler decide se processa a solicitação ou a passa adiante. No sistema:

Cada regra de validação é um handler independente.

Os handlers são encadeados em uma ordem específica.

Se um handler falha, a cadeia é interrompida e a mensagem de erro é exibida.

Se todos passam, o acesso é concedido.

Licença
Este projeto é apenas para fins educacionais.



## Resumo da Implementação

- **Chain of Responsibility** implementada via `Handler` interface e `AbstractHandler` com encadeamento.
- Cada regra é um handler concreto, reutilizável e desacoplado.
- A ordem das validações respeita os requisitos (login primeiro, depois as regras de senha).
- A validação de "três números consecutivos" usa regex `.*\\d{3}.*`.
- Os logins cadastrados são armazenados em um `Set<String>`.
- O programa principal lê entrada do usuário, constrói a cadeia e exibe o resultado.
