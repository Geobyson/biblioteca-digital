# Projeto de Desenvolvimento de Software
## Biblioteca Digital — Levantamento de Requisitos

### 1. Descrição do problema e objetivo do sistema

O gerenciamento de uma biblioteca envolve o controle de livros, usuários e empréstimos. Quando essas atividades são realizadas manualmente ou sem um sistema organizado, podem ocorrer dificuldades para localizar livros, acompanhar empréstimos e controlar as devoluções.

A Biblioteca Digital tem como objetivo desenvolver um sistema web que facilite o gerenciamento das atividades de uma biblioteca, permitindo o cadastro e a consulta de livros, o controle de empréstimos e devoluções e o gerenciamento dos usuários. Dessa forma, pretende-se tornar o processo mais organizado, eficiente e acessível.

### 2. Tipos de usuários e perfis de acesso

O sistema contará com três perfis de usuários:

- **Administrador:** responsável pelo gerenciamento geral do sistema, incluindo usuários e permissões de acesso.
- **Bibliotecário:** responsável pelo cadastro e gerenciamento dos livros, categorias, empréstimos e devoluções.
- **Aluno:** poderá consultar o catálogo de livros e acompanhar seus próprios empréstimos.

### 3. Requisitos funcionais

Os requisitos funcionais descrevem as funcionalidades que o sistema deverá oferecer.

| Código | Requisito funcional |
|---|---|
| RF01 | O sistema deverá permitir que os usuários realizem login com suas credenciais. |
| RF02 | O sistema deverá permitir o cadastro, a edição e a consulta de usuários, conforme as permissões de cada perfil. |
| RF03 | O sistema deverá permitir o cadastro, a edição, a consulta e a exclusão de livros. |
| RF04 | O sistema deverá permitir o cadastro e o gerenciamento de categorias de livros. |
| RF05 | O sistema deverá disponibilizar um catálogo para consulta dos livros cadastrados. |
| RF06 | O sistema deverá permitir o registro de empréstimos de livros para usuários cadastrados. |
| RF07 | O sistema deverá permitir o registro de devoluções e atualizar a disponibilidade dos livros. |
| RF08 | O sistema deverá permitir que os usuários consultem o histórico de seus empréstimos. |

### 4. Requisitos não funcionais

Os requisitos não funcionais definem características de qualidade e funcionamento do sistema.

| Código | Requisito não funcional |
|---|---|
| RNF01 | O sistema deverá possuir uma interface simples, organizada e de fácil utilização. |
| RNF02 | O sistema deverá utilizar autenticação e controle de permissões para proteger as informações e restringir o acesso às funcionalidades conforme o perfil do usuário. |
| RNF03 | O sistema deverá ser desenvolvido como uma aplicação web, utilizando Java, Spring Boot e banco de dados MySQL. |

### 5. Histórias de usuário

**História de usuário 1 — Aluno**

Como aluno, quero consultar o catálogo de livros, para encontrar os livros disponíveis na biblioteca.

**História de usuário 2 — Bibliotecário**

Como bibliotecário, quero registrar empréstimos e devoluções de livros, para manter o controle da circulação do acervo.

**História de usuário 3 — Administrador**

Como administrador, quero gerenciar os usuários e seus perfis de acesso, para organizar e controlar a utilização do sistema.