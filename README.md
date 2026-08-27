# 🛡️ Java Exceptions: Checked, Unchecked & Custom Exceptions

Este repositório foi criado com o objetivo de estudar, documentar e praticar o mecanismo de tratamento de erros do **Java**. O projeto aborda a árvore de hierarquia de exceções, a diferença crucial entre erros de compilação e de execução, e como criar exceções personalizadas profissionais (tanto em português quanto no padrão internacional em inglês).

---

## 🏗️ A Hierarquia das Exceções em Java

No Java, todas as exceções herdam da classe mãe `Throwable`. O ecossistema é dividido principalmente em duas grandes categorias que mudam o comportamento do compilador:

### 1. Checked Exceptions (Exceções Verificadas)
* **O que são:** Erros causados por fatores externos ao código (banco de dados fora do ar, arquivos ausentes, falhas de rede).
* **Comportamento:** O compilador **obriga** o programador a tratar o erro. O código só compila se estiver envelopado em um bloco `try-catch` ou se o método declarar que repassa o erro usando a palavra-chave `throws`.
* **Herança:** Herdam diretamente da classe `java.lang.Exception`.
* **Exemplos comuns:** `IOException`, `FileNotFoundException`, `SQLException`.

### 2. Unchecked Exceptions (Exceções Não-Verificadas)
* **O que são:** Geralmente representam erros de lógica do programador ou estados inválidos que impedem a continuidade do fluxo.
* **Comportamento:** O compilador ignora a sua existência em tempo de compilação. Você não é obrigado a usar `try-catch`. Se o erro acontecer e ninguém capturar, o programa fecha e exibe o log (Stacktrace).
* **Herança:** Herdam da classe `java.lang.RuntimeException`.
* **Exemplos comuns:** `NullPointerException`, `IndexOutOfBoundsException`, `IllegalArgumentException`.

---

## 🛠️ Implementação de Exceções Personalizadas (Custom)

Criar exceções customizadas melhora drasticamente a legibilidade do sistema e facilita a manutenção do código (logs mais claros). O projeto demonstra a criação de ambas as categorias de forma simples e direta:

### 🟢 Exemplo Unchecked Customizado (`InvalidAgeException`)
Utilizada para travar o sistema caso uma regra de validação lógica falhe (como uma idade impossível), sem poluir o código com `try-catch` obrigatórios em toda chamada.

**A Exceção:**
```java
public class InvalidAgeException extends RuntimeException {
    public InvalidAgeException(String message) {
        super(message);
    }
}
```

**O Método de Validação (Destaque do Projeto):**
```java
public static String checkAge(int age) {
    // Uso correto do 'throw new' para disparar a exceção personalizada
    if(age <= 0) throw new InvalidAgeException("Idade inválida.");
    
    if(age >= 18) {
        return "Adulto";
    } else {
        return "Criança";
    }
}
```

---

### 🔵 Exemplo Checked Customizado (Padrão Inglês)
Demonstração de boas práticas internacionais utilizando nomenclaturas em inglês para cenários onde o mundo exterior pode falhar (como operações bancárias de risco).

**A Exceção:**
```java
// Estender 'Exception' força o compilador a exigir o tratamento
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
```

**O Uso Obrigatório:**
```java
// A assinatura do método exige o 'throws' por ser uma Checked Exception
public void withdraw(double amount) throws InsufficientFundsException {
    if (amount > this.balance) {
        throw new InsufficientFundsException("Error: Insufficient funds for withdrawal.");
    }
    this.balance -= amount;
}
```

---

## 🧠 Lições Aprendidas

1. **Design de Código:** Exceções *Unchecked* (`RuntimeException`) deixam a arquitetura mais limpa e focada em regras de negócio. Exceções *Checked* são reservadas para quando a falha foge do controle do seu código.
2. **Boas Práticas de Nomenclatura:** Exceções customizadas devem sempre terminar com o sufixo `Exception` (ex: `InvalidAgeException`, `ProductNotFoundException`) para manter o padrão nativo da linguagem Java.
3. **Controle de Fluxo:** Usar o comando `throw new` em conjunto com validações iniciais (*fail-fast*) evita que o programa execute lógicas desnecessárias com dados corrompidos ou inválidos.

