================================================================
                    STACK DE TECNOLOGIAS
================================================================

  - JDK 8 (Eclipse Temurin 8)
  - Java EE 8 (JAX-RS / Jersey)
  - GlassFish 5.1.0 (servidor de aplicação)
  - MySQL 8.x (banco de dados)
  - Maven 3.6+ (build)
  - IntelliJ IDEA Community Edition (IDE)
  - DBeaver (cliente MySQL)
  - Postman (testes da API)

================================================================
                            REQUISITOS
================================================================

1) JDK 8 (Eclipse Temurin 8)

2) MySQL Community Server 8.x

3) GlassFish 5.1.0

4) IntelliJ IDEA Community Edition
   - Edição gratuita Community

5) DBeaver Community

6) Postman

================================================================
        PASSO A PASSO COMPLETO PARA EXECUTAR
================================================================

--------------------------------------------------------------
ETAPA 1 - PREPARAR O BANCO DE DADOS
--------------------------------------------------------------

1.1 Inicie o serviço MySQL:
    - Abra o cmd como administrador
    - Execute: net start MySQL80

1.2 Abra o DBeaver e crie uma nova conexão MySQL:
    - Database -> New Database Connection -> MySQL
    - Server Host: localhost
    - Port: 3306
    - Username: root
    - Password: (a senha que você definiu na instalação)

1.3 IMPORTANTE - Configurar driver para MySQL 8:
    Antes de "Test Connection", vá na aba "Driver properties" e altere:
       allowPublicKeyRetrieval = TRUE
       useSSL                  = FALSE
    Volte na aba Main e clique em "Test Connection". Deve conectar.

1.4 Execute o script SQL:
    - Botão direito na conexão -> SQL Editor -> Open SQL Script
    - Abra o arquivo sql/escola.sql
    - Selecione todo o conteúdo (Ctrl+A)
    - Pressione Alt+X (Execute SQL Script)

1.5 Verifique se criou:
    - Expanda: conexão -> escola -> Tables -> aluno
    - Duplo clique em "aluno" -> aba Data
    - Devem aparecer 5 registros de exemplo

--------------------------------------------------------------
ETAPA 2 - CONFIGURAR O GLASSFISH 5.1
--------------------------------------------------------------

2.1 Descompacte o GlassFish em C:\glassfish5

2.2 Aponte o GlassFish para o JDK 8:
    - Abra: C:\glassfish5\glassfish\config\asenv.bat
    - No final do arquivo, adicione (ajustando para o nome real da sua pasta):

      set AS_JAVA=C:\Program Files\Eclipse Adoptium\jdk-8.0.xxx-hotspot

    - Salve

2.3 Inicie o GlassFish:
    Abra o cmd e execute:

      cd C:\glassfish5\bin
      asadmin start-domain

    Aguarde até aparecer:
      "Command start-domain executed successfully."

2.4 Teste se está rodando:
    Abra no navegador: http://localhost:8080
    Deve aparecer a página de boas-vindas do GlassFish.

    Painel administrativo: http://localhost:4848

--------------------------------------------------------------
ETAPA 3 - ABRIR O PROJETO NO INTELLIJ
--------------------------------------------------------------

3.1 Descompacte o EscolaAPI.zip em uma pasta de sua preferência.

3.2 No IntelliJ: File -> Open
    Selecione a pasta EscolaAPI (a que contém o pom.xml)
    Clique em "Trust Project"
    Aguarde o Maven baixar as dependências (~1-2 min na primeira vez)

3.3 Configure o IntelliJ para usar JDK 8:
    File -> Project Structure (Ctrl+Alt+Shift+S)
    - Em "Project":
        SDK: jdk-8.0.xxx-hotspot (se não aparecer, clique em
             "Add SDK -> JDK" e navegue até a pasta de instalação)
        Language level: 8 - Lambdas, type annotations etc.
    - Em "Modules" -> EscolaAPI:
        Aba Sources -> Language level: 8
        Aba Dependencies -> Module SDK: Project SDK (jdk-8...)
    Clique em Apply -> OK

    Salve (Ctrl+S).

--------------------------------------------------------------
ETAPA 4 - COMPILAR O PROJETO (GERAR O WAR)
--------------------------------------------------------------

4.1 abra a aba Maven.

4.2 Expanda: EscolaAPI -> Lifecycle

4.3 Execute na ordem:
    - Duplo clique em "clean"  -> aguarde BUILD SUCCESS
    - Duplo clique em "package" -> aguarde BUILD SUCCESS

4.4 O arquivo WAR foi gerado em:
    <pasta-do-projeto>/target/EscolaAPI.war

--------------------------------------------------------------
ETAPA 5 - FAZER O DEPLOY NO GLASSFISH
--------------------------------------------------------------
5.1 Crie a pasta temporária (se ainda não existir):

      mkdir C:\temp

5.2 Copie o WAR para lá (ajuste o caminho de origem):

      copy "C:\<caminho-do-projeto>\EscolaAPI\target\EscolaAPI.war" C:\temp\EscolaAPI.war

5.3 Faça o deploy:

      cd C:\glassfish5\bin
      asadmin deploy C:\temp\EscolaAPI.war

    Deve aparecer:
      "Application deployed with name EscolaAPI."
      "Command deploy executed successfully."

5.4 Para redeploy futuro (após mudanças no código):

      asadmin undeploy EscolaAPI
      asadmin deploy C:\temp\EscolaAPI.war


--------------------------------------------------------------
ETAPA 6 - TESTAR A APLICAÇÃO NO NAVEGADOR
--------------------------------------------------------------

6.1 Página inicial:
    http://localhost:8080/EscolaAPI/

6.2 Listar todos os alunos (GET):
    http://localhost:8080/EscolaAPI/api/alunos

    Deve retornar um JSON com os 5 alunos cadastrados.

6.3 Buscar aluno específico (GET):
    http://localhost:8080/EscolaAPI/api/alunos/1001


================================================================
              TESTANDO COM O POSTMAN
================================================================

O Postman é a ferramenta recomendada porque permite testar
TODOS os endpoints (GET, POST, PUT, DELETE) facilmente.

--------------------------------------------------------------
PARTE A - IMPORTAR A COLEÇÃO PRONTA
--------------------------------------------------------------

A.1 Abra o Postman

A.2 Clique no botão "Import" (canto superior esquerdo)

A.3 Arraste o arquivo:
    postman/EscolaAPI.postman_collection.json

A.4 A coleção "EscolaAPI - Testes" aparece na barra lateral
    com 5 requisições prontas.


--------------------------------------------------------------
PARTE B - EXECUTAR OS TESTES NA SEQUÊNCIA RECOMENDADA
--------------------------------------------------------------

>>> TESTE 1: Listar todos os alunos
    Método  : GET
    URL     : http://localhost:8080/EscolaAPI/api/alunos
    Body    : (nenhum)

    Resultado esperado:
       Status: 200 OK
       Body: array JSON com os 5 alunos cadastrados

       [
          { "matricula": 1001, "nome": "Ana Carolina Silva", ... },
          { "matricula": 1002, "nome": "Bruno Henrique Costa", ... },
          ...
       ]


>>> TESTE 2: Buscar aluno por matrícula
    Método  : GET
    URL     : http://localhost:8080/EscolaAPI/api/alunos/1001
    Body    : (nenhum)

    Resultado esperado:
       Status: 200 OK
       Body: objeto JSON com os dados da Ana Carolina

       {
          "matricula": 1001,
          "nome": "Ana Carolina Silva",
          "idade": 20,
          "email": "ana.silva@escola.com"
       }


>>> TESTE 3: Buscar matrícula inexistente
    Método  : GET
    URL     : http://localhost:8080/EscolaAPI/api/alunos/9999
    Body    : (nenhum)

    Resultado esperado:
       Status: 404 Not Found
       Body : { "mensagem": "Aluno com matrícula 9999 não encontrado." }


>>> TESTE 4: Inserir novo aluno (POST)
    Método  : POST
    URL     : http://localhost:8080/EscolaAPI/api/alunos

    Headers:
       Content-Type: application/json

    Body (raw / JSON):
       {
          "matricula": 2001,
          "nome": "Fernanda Aparecida Gomes",
          "idade": 20,
          "email": "fernanda.gomes@escola.com"
       }

    Resultado esperado:
       Status: 201 Created
       Body : o aluno inserido em JSON

    No DBeaver, abra a tabela aluno e pressione F5 -> a
    Fernanda deve aparecer.


>>> TESTE 5: Tentar inserir matrícula duplicada
    Método  : POST
    URL     : http://localhost:8080/EscolaAPI/api/alunos

    Headers:
       Content-Type: application/json

    Body (raw / JSON):
       {
          "matricula": 2001,
          "nome": "Outro Aluno",
          "idade": 22,
          "email": "outro@escola.com"
       }

    Resultado esperado:
       Status: 409 Conflict
       Body : { "mensagem": "Já existe um aluno com a matrícula 2001" }


>>> TESTE 6: Atualizar aluno (PUT)
    Método  : PUT
    URL     : http://localhost:8080/EscolaAPI/api/alunos/2001

    Headers:
       Content-Type: application/json

    Body (raw / JSON):
       {
          "nome": "Fernanda A. Gomes Souza",
          "idade": 21,
          "email": "fernanda.souza@escola.com"
       }

    Resultado esperado:
       Status: 200 OK
       Body : aluno atualizado em JSON

    No DBeaver, F5 na tabela aluno -> registro alterado.


>>> TESTE 7: Atualizar matrícula inexistente
    Método  : PUT
    URL     : http://localhost:8080/EscolaAPI/api/alunos/8888

    Body (raw / JSON):
       {
          "nome": "Não Existe",
          "idade": 30,
          "email": "nao@existe.com"
       }

    Resultado esperado:
       Status: 404 Not Found


>>> TESTE 8: Remover aluno (DELETE)
    Método  : DELETE
    URL     : http://localhost:8080/EscolaAPI/api/alunos/2001
    Body    : (nenhum)

    Resultado esperado:
       Status: 200 OK
       Body : { "mensagem": "Aluno 2001 removido com sucesso." }

    No DBeaver, F5 -> Fernanda removida da tabela.


>>> TESTE 9: Confirmar remoção
    Método  : GET
    URL     : http://localhost:8080/EscolaAPI/api/alunos/2001

    Resultado esperado:
       Status: 404 Not Found

================================================================
              COMANDOS ÚTEIS DO GLASSFISH
================================================================

  asadmin start-domain                -> Inicia o servidor
  asadmin stop-domain                 -> Para o servidor
  asadmin restart-domain              -> Reinicia
  asadmin list-applications           -> Lista apps deployadas
  asadmin deploy <arquivo.war>        -> Faz deploy
  asadmin undeploy EscolaAPI          -> Remove a aplicação
  asadmin redeploy --name EscolaAPI <arquivo.war>  -> Atualiza