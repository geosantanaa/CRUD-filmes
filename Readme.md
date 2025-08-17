# 🎬 Sistema de Cadastro de Filmes (CRUD)

Este é um projeto simples em Java que permite cadastrar, listar, alterar, excluir e buscar informações de filmes via terminal. O sistema utiliza JSON como armazenamento local de dados, com suporte da biblioteca Jackson.

---

## 🚀 Como executar o projeto

### Pré-requisitos

- Java 8 ou superior
- Maven (caso deseje compilar via terminal)
- IntelliJ IDEA (ou outra IDE Java)

### Passos para rodar

1. Clone o repositório ou baixe os arquivos do projeto.
2. Certifique-se de que o arquivo `Filme.json` esteja presente em uma pasta chamada `banco/` (na raiz do projeto ou em `resources`, dependendo da sua implementação).
3. Execute a classe `Main` (localizada em `crud.filmes.Main`).

---

## 📚 Funcionalidades disponíveis

Ao iniciar o programa, você verá o seguinte menu no terminal:

BEM VINDO AO SISTEMA DE CADASTRO DE FILME:

- 0: SAIR DO SISTEMA
- 1: CRIAR FILME
- 2: ALTERAR NOME DO FILME
- 3: EXCLUIR FILME
- 4: PEGAR UM FILME
- 5: LISTAR FILMES 


### 🛠️ Descrição das opções

- **0 - Sair**: Encerra o programa.
- **1 - Criar Filme**: Adiciona um novo filme ao sistema. Os dados são solicitados via `JOptionPane`.
- **2 - Alterar Nome do Filme**: Permite alterar o nome de um filme já cadastrado, informando seu ID.
- **3 - Excluir Filme**: Remove um filme do sistema com base no ID.
- **4 - Pegar um Filme**: Mostra os dados de um filme específico pelo ID.
- **5 - Listar Filmes**: Exibe todos os filmes cadastrados no sistema.

---

## 💾 Armazenamento

Os dados dos filmes são armazenados em um arquivo JSON **banco/Filmes.json**

---

Certifique-se de que este arquivo exista e contenha um array JSON válido. Exemplo de conteúdo:

```json
[
  {
    "id": "1",
    "nome": "Matrix",
    "descricao": "Um clássico da ficção científica.",
    "genero": "FICCAO",
    "url": "https://matrix.com"
  }
]


