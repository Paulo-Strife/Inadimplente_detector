# Inadimplente detector

## O que é ?

Dentre minhas idas e vindas na internet, me veio a mente como os bancos sabem que está inadimplente ou não, e na minha pura curiosidade, vi que para o banco central o cidadão só é considerado inadimplente depois de 90 dias úteis sem pagar a sua dívida. Então me veio à mente se eu poderia criar o sistema por mim mesmo para fazer isso.
# O banco de dados
Primeiro, me certifiquei de criar o banco de dados para salvar todos os possíveis usuários que vamos analisar, fiz uma estrutura de tabelas simples
```sql
CREATE  DATABASE americo_bank;
USE americo_bank;

CREATE TABLE cliente (
	id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE
);

CREATE TABLE divida (
	id INT PRIMARY KEY AUTO_INCREMENT,
    cliente_id INT NOT NULL,
    emprestimo_id INT NOT NULL,
    numero_parcela INT NOT NULL,
    vencimento DATE NOT NULL,
    valor DECIMAL(10, 2) NOT NULL,
    pago BOOLEAN NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);
```
Depois disso, somente populei as tabelas com dados de usuários que intercalam entre inadimplentes e "Bons pagadores".

# O Código

Depois disso, construi o código tendo em mente que ele só deve testar os parâmetros e classificar se o cpf é inadimplente ou não. Escolhi a linguagem Java por que é uma das principais linguagens utilizadas em instituições financeiras, e também utilizei o MySQL como banco de dados.

# O que aprendi?

Neste projeto aprendi mais sobre a linguagem java e como utilizar ela de maneira mais segura, bem como fazer a conexão do banco de dados via JDBC, que foi algo totalmente novo pra mim, mas utilizando do Maven e de alguns tutoriais eu consegui fazer a conexão sem problemas.

## Melhorias futuras

- Interface gráfica
- Consulta por CPF
- Geração de relatórios
- Histórico de pagamentos
- API REST

# Observações

Se for do seu interesse compilar e rodar o código em sua máquina, mude o campo do usuário e senha do banco de dados para o seu usuário e senha do seu banco de dados local, bem como o link, por que pode ser que você não esteja rodando o banco localmente, então o link para o localhost não funcionará.
```
String url = "jdbc:mysql://localhost:3306/americo_bank";
String user = "seu-usuário";
String password = "sua_senha";
```
Dito isso, fique a vontade para rodar, melhorar, e estudar o código, espero que ajude nos seus estudos!
