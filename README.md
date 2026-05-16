# EasyBbs - 通用智能论坛

一个基于 Java + Vue3 + FastAPI + MySQL 的现代化在线论坛系统，集成了 AI 智能功能。

## 项目结构

```
easybbs/
├── easybbs-java/            # Java 后端模块 (Spring Boot)
│   ├── easybbs-admin/       # 管理端服务
│   ├── easybbs-web/         # Web 端服务
│   ├── easybbs-common/      # 公共模块
│   └── pom.xml              # Maven 配置
│
├── easybbs-ai/              # AI 服务模块 (FastAPI)
│   ├── agents/              # AI Agent 实现
│   │   ├── polish.py        # 内容润色
│   │   ├── summary.py       # 摘要生成
│   │   ├── cover.py         # 封面生成
│   │   ├── audit.py         # 内容审核
│   │   ├── search.py        # 语义搜索
│   │   └── rag.py           # RAG 问答
│   ├── services/            # 核心服务
│   │   ├── embedding.py     # 向量化服务
│   │   └── vector_store.py  # 向量存储 (Chroma)
│   ├── main.py              # FastAPI 入口
│   ├── config.py            # 配置管理
│   ├── schemas.py           # Pydantic 数据模型
│   └── .env.example         # 环境变量示例
│
├── easybbs-front/           # 前端模块
│   ├── easybbs-front-web/   # 用户端前台 (Vue3)
│   └── easybbs-front-admin/ # 管理后台 (Vue3 + Element Plus)
│
└── base.sql                 # 数据库初始化脚本
```

## 技术栈

### 后端 (Java)
- **Spring Boot** - Java 应用框架
- **MyBatis** - ORM 框架
- **Maven** - 项目构建与依赖管理

### 后端 (AI 服务)
- **FastAPI** - 高性能 Web 框架
- **Pydantic** - 数据验证
- **DashScope** - 通义千问大模型 API
- **Chroma** - 向量数据库
- **SSE** - 服务器发送事件 (流式响应)

### 前端
- **Vue 3** - 渐进式 JavaScript 框架
- **Vue Router** - 官方路由管理器
- **Vuex** - 状态管理
- **Element Plus** - UI 组件库
- **Axios** - HTTP 客户端
- **Vite** - 下一代前端构建工具

### 数据库
- **MySQL 8.0** - 关系型数据库
```

## AI 功能特性

### 1. 内容润色 (`/api/agent/polish`)
- 支持多种风格：专业、轻松、正式等
- 提供流式输出模式 (`/stream`)

### 2. 摘要生成 (`/api/agent/summary`)
- 自动提取文章核心内容
- 可自定义摘要长度

### 3. 封面生成 (`/api/agent/cover`)
- 根据标题和内容自动生成封面图片
- 返回生成的图片 URL 和提示词

### 4. 内容审核 (`/api/agent/audit`)
- 自动检测违规内容
- 风险评估与质量评分
- 提供处理建议

### 5. 语义搜索 (`/api/agent/search`)
- 基于向量相似度的智能搜索
- 支持 Top-K 结果返回

### 6. RAG 问答 (`/api/agent/rag/chat`)
- 检索增强生成
- 基于论坛内容的智能问答
- 支持流式输出

### 7. 向量嵌入 (`/api/agent/embed`)
- 文章向量化存储
- 支持批量导入
- 支持删除操作

## 快速开始

### 环境要求
- JDK 1.8+
- Python 3.9+
- Node.js 16+
- MySQL 8.0+
- Maven 3.6+

### 1. 数据库初始化

```bash
mysql -u root -p < base.sql
```

### 2. Java 后端启动

```bash
cd easybbs-java/easybbs-java
mvn clean install
# 启动 Web 端服务
cd easybbs-web
mvn spring-boot:run
# 或启动管理端服务
cd ../easybbs-admin
mvn spring-boot:run
```

### 3. AI 服务配置

```bash
cd easybbs-ai
cp .env.example .env
```

编辑 `.env` 文件配置 API Key。

### 4. 安装依赖并启动 AI 服务

```bash
cd easybbs-ai
pip install fastapi uvicorn python-dotenv sse-starlette chromadb dashscope
python main.py
```

AI 服务将在 `http://127.0.0.1:8000` 启动

### 5. 启动前端

#### 管理后台
```bash
cd easybbs-front/easybbs-front-admin
npm install
npm run dev
```

#### 用户前台
```bash
cd easybbs-front/easybbs-front-web
npm install
npm run dev
```

## API 文档

启动 AI 服务后，访问 `http://127.0.0.1:8000/docs` 查看完整的 API 文档。

### 主要接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/health` | 健康检查 |
| POST | `/api/agent/polish` | 内容润色 |
| POST | `/api/agent/polish/stream` | 内容润色 (流式) |
| POST | `/api/agent/summary` | 摘要生成 |
| POST | `/api/agent/cover` | 封面生成 |
| POST | `/api/agent/audit` | 内容审核 |
| POST | `/api/agent/search` | 语义搜索 |
| POST | `/api/agent/rag/chat` | RAG 问答 |
| POST | `/api/agent/rag/chat/stream` | RAG 问答 (流式) |
| POST | `/api/agent/embed` | 文章向量化 |
| POST | `/api/agent/embed/batch` | 批量向量化 |
| DELETE | `/api/agent/embed/{article_id}` | 删除向量 |

## 开发说明

### AI Agent 开发

每个 AI Agent 都位于 `agents/` 目录下，遵循统一的接口规范。

### 前端组件开发

全局注册的可复用组件：
- `Table` - 表格组件
- `Cover` - 封面组件
- `Avatar` - 头像组件
- `Dialog` - 对话框组件
- `CoverUpload` - 封面上传组件

## License

MIT License
