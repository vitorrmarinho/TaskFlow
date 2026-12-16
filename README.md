TaskFlow — Gerenciador de Projetos e Tarefas

Status: Em desenvolvimento 🚧

1. Sobre o projeto

O TaskFlow é um sistema web de gerenciamento de projetos e tarefas, desenvolvido por uma equipe de cinco estudantes de Ciência da Computação.

O objetivo é permitir a criação de projetos, organização de equipes, distribuição de tarefas e acompanhamento do progresso das atividades.

2. Funcionalidades planejadas

* Cadastro e login de usuários.
* Criação e gerenciamento de projetos.
* Adição de membros aos projetos.
* Criação e atribuição de tarefas.
* Definição de prazos e prioridades.
* Controle de status das tarefas.
* Dashboard com indicadores e gráficos.

3. Tecnologias

Tecnologia	Utilização
Java 21	Backend
Spring Boot	Framework
Maven	Dependências
MySQL	Banco de dados
Spring Data JPA	Persistência
Thymeleaf	Integração com HTML
HTML, CSS e JavaScript	Frontend
Bootstrap	Interface
Git e GitHub	Versionamento

4. Arquitetura

O projeto utiliza uma organização baseada em MVC:

* Model: representa os dados.
* Controller: recebe as requisições.
* Service: contém as regras de negócio.
* Repository: acessa o banco de dados.
* DTO: transporta informações.
* Config: configurações do sistema.

Estrutura de pastas

taskflow/
├── src/
│   ├── main/
│   │   ├── java/com/taskflow/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── images/
│   │       ├── templates/
│   │       └── application.properties
├── .gitignore
└── pom.xml

5. Divisão da equipe

Integrante	Responsabilidade
1	Usuários e autenticação
2	Projetos e membros
3	Tarefas
4	Frontend
5	Testes, integração e documentação

6. Como trabalhar com Git e GitHub

Cada integrante deverá trabalhar em sua própria branch, evitando alterações diretamente na main.

Branches da equipe

main
├── feature/usuarios
├── feature/projetos
├── feature/tarefas
├── feature/frontend
└── feature/testes

Primeiro acesso

Clonar o repositório:

git clone URL_DO_REPOSITORIO
cd TaskFlow

Criar sua branch

Primeiro, atualizar a main:

git checkout main
git pull origin main

Criar sua branch:

git checkout -b feature/usuarios

Substitua pelo nome da branch correspondente à sua responsabilidade.

Salvar alterações

git add .
git commit -m "Descrição da alteração"
git push -u origin feature/usuarios

* git add . — prepara as alterações.
* git commit — registra as alterações.
* git push — envia os commits ao GitHub.

Atualizar sua branch

git checkout main
git pull origin main
git checkout feature/usuarios
git merge main

* git pull — atualiza a branch com o GitHub.
* git merge — incorpora as alterações da main à sua branch.

Integrar ao projeto

Quando terminar uma funcionalidade:

1. Envie sua branch com git push.
2. Abra o repositório no GitHub.
3. Crie um Pull Request para main.
4. Aguarde a revisão.
5. Após aprovação, integre as alterações.

Outros comandos importantes

Comando	Função
git status	Verifica alterações
git branch	Lista branches
git checkout nome	Troca de branch
git log --oneline	Consulta commits
git diff	Mostra diferenças
git remote -v	Mostra o repositório remoto

Regras da equipe:

* Não desenvolver diretamente na main.
* Atualizar a branch antes de começar.
* Fazer commits com mensagens claras.
* Revisar o código antes de integrar.
* Nunca enviar senhas ou credenciais ao GitHub.

7. Cronograma

Semana	Atividade
1	Arquitetura e planejamento
2	Backend
3	Frontend
4	Integração
5	Testes e correções
6	Finalização

⸻

TaskFlow — Organize projetos. Gerencie tarefas. Alcance resultados.