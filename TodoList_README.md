# 📱 Lista de Tarefas - Aplicação Android

Uma aplicação completa de lista de tarefas desenvolvida em **Java** usando **Android Studio** e banco de dados **SQLite**.

## 🎯 Funcionalidades

### ✅ Funcionalidades Principais
- ➕ **Adicionar tarefas** com título, descrição e prioridade
- ✏️ **Editar tarefas** existentes
- ❌ **Excluir tarefas** com confirmação
- ☑️ **Marcar tarefas como concluídas/pendentes**
- 🔍 **Filtrar tarefas** (Todas, Pendentes, Concluídas)
- 📊 **Contador de progresso** (tarefas concluídas/total)

### 🎨 Interface
- Design moderno e intuitivo
- Sistema de cores por prioridade (Alto=Vermelho, Médio=Laranja, Baixo=Verde)
- Efeito visual para tarefas concluídas (texto riscado)
- Mensagem quando não há tarefas
- Layout responsivo

### 🏗️ Arquitetura

```
app/
├── src/main/java/com/todolist/
│   ├── Task.java              # Modelo de dados
│   ├── DatabaseHelper.java    # Gerenciamento do SQLite
│   ├── TaskDAO.java           # Operações CRUD
│   ├── TaskAdapter.java       # Adapter da ListView
│   ├── MainActivity.java      # Activity principal
│   └── R.java                 # Recursos (gerado)
├── res/
│   ├── layout/
│   │   ├── activity_main.xml  # Layout principal
│   │   └── item_task.xml      # Layout do item da lista
│   └── values/
│       └── strings.xml        # Strings da aplicação
└── AndroidManifest.xml        # Configuração da app
```

## 📊 Banco de Dados SQLite

### Tabela: `tasks`
| Campo | Tipo | Descrição |
|-------|------|-----------|
| `id` | INTEGER PRIMARY KEY | ID único da tarefa |
| `title` | TEXT NOT NULL | Título da tarefa |
| `description` | TEXT | Descrição opcional |
| `is_completed` | INTEGER | Status (0=pendente, 1=concluída) |
| `created_date` | TEXT | Data de criação |
| `priority` | TEXT | Prioridade (HIGH, MEDIUM, LOW) |

## 🚀 Como Usar

### 1️⃣ Pré-requisitos
- Android Studio 4.0+
- Java 8+
- Android SDK API 21+ (Android 5.0)

### 2️⃣ Configuração
1. Abra o projeto no Android Studio
2. Sincronize as dependências do Gradle
3. Execute no emulador ou device físico

### 3️⃣ Funcionalidades Detalhadas

#### ➕ Adicionar Tarefa
1. Digite o título (obrigatório)
2. Adicione descrição (opcional)
3. Selecione a prioridade
4. Clique em "Adicionar"

#### ✏️ Editar Tarefa
1. Clique no ícone de edição na tarefa
2. Modifique os campos desejados
3. Clique em "Atualizar"

#### ❌ Excluir Tarefa
1. Clique no ícone de exclusão
2. Confirme a ação no diálogo

#### 🔍 Filtrar Tarefas
- **Todas**: Mostra todas as tarefas
- **Pendentes**: Apenas tarefas não concluídas
- **Concluídas**: Apenas tarefas finalizadas

## 🛠️ Tecnologias Utilizadas

### 📱 Frontend
- **Java** - Linguagem principal
- **XML** - Layout das telas
- **ListView** - Lista de tarefas
- **Custom Adapter** - Adapter personalizado
- **AlertDialog** - Confirmações

### 🗄️ Backend
- **SQLite** - Banco de dados local
- **SQLiteOpenHelper** - Gerenciamento do BD
- **ContentValues** - Inserção/atualização
- **Cursor** - Consultas ao banco

### 🏗️ Arquitetura
- **DAO Pattern** - Acesso aos dados
- **Model-View-Controller** - Separação de responsabilidades
- **Adapter Pattern** - Interface entre dados e UI

## 📂 Estrutura do Código

### 🎯 Classes Principais

#### `Task.java` - Modelo de Dados
```java
public class Task {
    private int id;
    private String title;
    private String description;
    private boolean isCompleted;
    private String createdDate;
    private String priority;
    // ... getters/setters
}
```

#### `DatabaseHelper.java` - Banco SQLite
```java
public class DatabaseHelper extends SQLiteOpenHelper {
    // Criação e atualização do banco
    // Dados de exemplo
}
```

#### `TaskDAO.java` - Operações CRUD
```java
public class TaskDAO {
    // insertTask(), getAllTasks(), updateTask()
    // deleteTask(), getTasksByStatus(), etc.
}
```

#### `MainActivity.java` - Interface Principal
```java
public class MainActivity extends AppCompatActivity {
    // Gerenciamento da UI
    // Eventos de clique
    // Filtros e atualizações
}
```

## 🎨 Design e UX

### 🌈 Sistema de Cores
- **Alta Prioridade**: 🔴 Vermelho (#F44336)
- **Média Prioridade**: 🟠 Laranja (#FF9800)
- **Baixa Prioridade**: 🟢 Verde (#4CAF50)
- **Concluídas**: 🔘 Cinza com texto riscado

### 📱 Responsividade
- Layout adaptável a diferentes tamanhos
- Componentes redimensionáveis
- Textos com ellipsize para overflow

## 🔧 Dependências (build.gradle)

```gradle
dependencies {
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'androidx.core:core:1.12.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'com.google.android.material:material:1.11.0'
}
```

## 📱 Versões Suportadas
- **Mínima**: Android 5.0 (API 21)
- **Target**: Android 14 (API 34)
- **Compilação**: Android 14 (API 34)

## 🚀 Possíveis Melhorias

### 🔮 Funcionalidades Futuras
- 📅 Data de vencimento
- 🔔 Notificações/Lembretes
- 🏷️ Categorias/Tags
- 🔍 Busca por texto
- 📤 Exportar/Importar dados
- ☁️ Sincronização com nuvem
- 🌙 Modo escuro

### 🛠️ Melhorias Técnicas
- 🏗️ Arquitetura MVVM
- 💾 Room Database
- 🔄 LiveData/ViewModel
- 🎨 Material Design 3
- 🧪 Testes unitários
- 📱 RecyclerView ao invés de ListView

## 🤝 Como Contribuir

1. Fork o projeto
2. Crie uma branch para sua feature
3. Commit suas mudanças
4. Push para a branch
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

---

Desenvolvido com ❤️ em Java + Android Studio + SQLite