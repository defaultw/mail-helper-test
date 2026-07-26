# Mail Helper 使用示例项目

![Java Version](https://img.shields.io/badge/Java-1.8-blue)
![Gradle Version](https://img.shields.io/badge/Gradle-8.14-green)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 项目简介

本项目是 [mail-helper](https://github.com/ocvo-tool/mail-helper) 库的官方使用示例工程，通过 17 个独立的示例方法，全面演示了 `cn.ocvo.tool:mail-helper` 库的各项功能，包括基础邮件发送、附件处理、连接测试、重试机制、异步与批量发送、模板引擎等核心能力。

项目采用 Gradle 8.14 构建，基于 Java 1.8 开发，通过反射机制自动发现并运行所有标注了 `@MailExample` 注解的示例方法，执行完毕后自动生成 Markdown 格式的测试报告。

---

## 核心功能

本项目涵盖 mail-helper 库的 17 项功能示例，按类别分组如下：

### 基础发送

| # | 方法名 | 功能说明 |
|---|--------|----------|
| 1 | `exampleBasicTextEmail` | 基础文本邮件发送 |
| 2 | `examplePresetConfiguration` | 使用预设配置（DefaultMailAccounts）发送邮件 |
| 3 | `exampleHtmlEmail` | HTML 格式邮件发送 |
| 4 | `exampleSendWithCC` | 带抄送（CC）的邮件发送 |
| 5 | `exampleSendWithCCAndBCC` | 同时带抄送（CC）和密送（BCC）的邮件发送 |

### 附件与编码

| # | 方法名 | 功能说明 |
|---|--------|----------|
| 6 | `exampleFileAttachment` | 文件附件发送（File 对象） |
| 7 | `exampleContentTransferEncoding` | 自定义 Content-Transfer-Encoding（如 Base64） |
| 12 | `exampleInlineImage` | 内嵌图片（CID 引用 + Data URI 回退） |
| 13 | `exampleByteArrayAttachment` | byte[] 形式的附件发送 |

### 连接与重试

| # | 方法名 | 功能说明 |
|---|--------|----------|
| 8 | `exampleSmtpConnectivityTest` | SMTP 连接测试（检测服务器可达性） |
| 9 | `exampleRetryMechanism` | 可配置的重试机制（指数退避策略） |

### 异步与批量

| # | 方法名 | 功能说明 |
|---|--------|----------|
| 10 | `exampleAsyncSend` | 异步邮件发送（CompletableFuture） |
| 11 | `exampleBatchSend` | 批量邮件发送（并发控制 + 去重） |

### 高级功能

| # | 方法名 | 功能说明 |
|---|--------|----------|
| 14 | `exampleTemplateEngine` | 模板引擎（变量替换） |
| 15 | `exampleEmailValidation` | 邮箱地址格式验证 |
| 16 | `exampleConfigFileLoading` | 配置文件加载（Properties / YAML） |
| 17 | `exampleMailTypeUsage` | MailType 枚举使用（TEXT / HTML） |

---

## 项目结构

```
mail-helper-test/
├── build.gradle                          # Gradle 构建配置
├── settings.gradle                       # 项目名称配置
├── gradlew / gradlew.bat                 # Gradle Wrapper
├── gradle/wrapper/                       # Gradle Wrapper 配置
├── docs/
│   └── USAGE_GUIDE.md                    # 详细使用指南
└── src/main/
    ├── java/cn/ocvo/examples/
    │   ├── MailUsageExamples.java        # 17 个示例方法集合
    │   ├── ExampleRunner.java            # 示例运行器（反射发现 + 报告生成）
    │   ├── ExampleResult.java            # 示例执行结果数据类
    │   ├── MailExample.java              # @MailExample 注解定义
    │   ├── SkipExampleException.java     # 跳过示例专用异常
    │   └── config/
    │       └── MailConfig.java           # 配置文件管理器
    └── resources/
        ├── mail.properties               # SMTP 配置模板（Properties 格式）
        ├── mail.yaml                     # SMTP 配置模板（YAML 格式）
        ├── files/
        │   ├── sample.txt                # 附件示例文件
        │   └── sample.png                # 内嵌图片示例
        └── templates/
            └── welcome-template.txt      # 邮件模板示例
```

### 关键文件说明

| 路径 | 说明 |
|------|------|
| `src/main/java/cn/ocvo/examples/MailUsageExamples.java` | 核心示例类，包含 17 个标注 `@MailExample` 注解的方法 |
| `src/main/java/cn/ocvo/examples/ExampleRunner.java` | 运行器入口，通过反射自动发现示例方法并依次执行 |
| `src/main/java/cn/ocvo/examples/ExampleResult.java` | 结果数据类，记录每个示例的执行状态（PASS/FAIL/SKIP）、耗时与错误信息 |
| `src/main/java/cn/ocvo/examples/MailExample.java` | 自定义注解，用于标记示例方法并提供中文描述 |
| `src/main/java/cn/ocvo/examples/SkipExampleException.java` | 跳过示例专用异常，抛出后该示例标记为 SKIP 而非 FAIL |
| `src/main/java/cn/ocvo/examples/config/MailConfig.java` | 配置管理器，负责加载 mail.properties 并构建 MailAccount |
| `src/main/resources/mail.properties` | SMTP 配置文件（Properties 格式），需填写真实凭据 |
| `src/main/resources/mail.yaml` | SMTP 配置文件（YAML 格式），用于演示 YAML 配置加载 |
| `src/main/resources/files/sample.txt` | 附件示例文件，包含中英文及特殊字符 |
| `src/main/resources/files/sample.png` | 内嵌图片示例文件 |
| `src/main/resources/templates/welcome-template.txt` | 邮件文本模板示例 |
| `build/reports/examples/report.md` | 运行后自动生成的示例执行报告 |

---

## 环境要求

| 项目 | 要求 |
|------|------|
| **Java** | 8 及以上 |
| **Gradle** | 8.14（项目自带 Wrapper，无需单独安装） |
| **Maven 本地仓库** | 用于解析 `mail-helper:1.1.2` 依赖（SNAPSHOT 版本需本地构建 mail-helper 项目） |
| **网络** | 需能访问 SMTP 服务器（用于真实发送邮件） |

### 依赖列表

| 依赖 | 版本 | 说明 |
|------|------|------|
| `cn.ocvo.tool:mail-helper` | `1.1.2` | 核心邮件工具库（Maven 本地仓库） |
| `org.yaml:snakeyaml` | `2.2` | YAML 配置文件解析 |
| `org.junit.jupiter:junit-jupiter` | `5.10.0`（由 BOM 管理） | 单元测试（可选） |

---

## 安装与启动

### 1. 克隆项目

```bash
git clone <repository-url>
cd mail-helper-test
```

### 2. 配置 SMTP 凭据

编辑 `src/main/resources/mail.properties`，填入真实的 SMTP 账户信息（详见下方「使用方法」章节）。

### 3. 编译项目

```bash
# macOS / Linux
./gradlew compileJava

# Windows
gradlew.bat compileJava
```

### 4. 运行全部示例

```bash
./gradlew runExamples
```

### 5. 运行单个示例

```bash
./gradlew runExample -Dexample.name=exampleBasicTextEmail
```

---

## 使用方法

### 运行所有示例

```bash
./gradlew runExamples
```

### 运行指定示例

通过 `-Dexample.name=` 参数指定方法名：

```bash
./gradlew runExamples -Dexample.name=exampleBasicTextEmail
```

或使用 `runExample` 别名任务：

```bash
./gradlew runExample -Dexample.name=exampleHtmlEmail
```

### 通过环境变量指定

```bash
# macOS / Linux
export EXAMPLE_NAME=exampleBasicTextEmail
./gradlew runExamples

# Windows PowerShell
$env:EXAMPLE_NAME="exampleBasicTextEmail"
gradlew.bat runExamples
```

### 自定义配置文件路径

```bash
./gradlew runExamples -Dmail.config.path=mail.yaml
```

### 清理报告

```bash
./gradlew cleanReports
```

### 配置文件说明

编辑 `src/main/resources/mail.properties`，填入真实 SMTP 凭据：

```properties
# =============================================
# Mail Helper 示例配置文件
# 请填写真实的 SMTP 凭据以发送邮件
# =============================================

# SMTP 服务器地址（例如: smtp.qq.com, smtp.163.com, smtp.yeah.net）
mail.host=smtp.qq.com

# SMTP 端口（常用: 25, 465, 587）
mail.port=465

# 是否启用 SSL/TLS 加密（QQ/阿里云等邮件使用 true，163/yeah 等使用 false）
mail.ssl.enable=true

# 是否启用 STARTTLS（Gmail/Outlook 使用 true）
mail.starttls.enable=false

# 是否需要认证
mail.auth.enable=true

# 发件人邮箱地址
mail.from=your-email@qq.com

# SMTP 登录用户名（通常为完整邮箱地址）
mail.user=your-email@qq.com

# SMTP 登录密码或授权码（QQ 邮箱需使用授权码）
mail.pass=your-authorization-code

# 是否在发送前校验邮箱地址
mail.validate.addresses=true

# 收件人邮箱地址（多个用逗号分隔）
mail.to=1763377301@qq.com

# 抄送地址（可选，多个用逗号分隔）
mail.cc=

# 密送地址（可选，多个用逗号分隔）
mail.bcc=
```

### 全部示例方法列表

| # | 方法名 | 中文描述 | 类别 |
|---|--------|----------|------|
| 1 | `exampleBasicTextEmail` | 基础文本邮件发送 | 基础发送 |
| 2 | `examplePresetConfiguration` | 使用预设配置发送邮件 | 基础发送 |
| 3 | `exampleHtmlEmail` | HTML 邮件发送 | 基础发送 |
| 4 | `exampleSendWithCC` | 带抄送的邮件发送 | 基础发送 |
| 5 | `exampleSendWithCCAndBCC` | 带抄送和密送的邮件发送 | 基础发送 |
| 6 | `exampleFileAttachment` | 文件附件发送 | 附件与编码 |
| 7 | `exampleContentTransferEncoding` | 自定义 Content-Transfer-Encoding | 附件与编码 |
| 8 | `exampleSmtpConnectivityTest` | SMTP 连接测试 | 连接与重试 |
| 9 | `exampleRetryMechanism` | 重试机制 | 连接与重试 |
| 10 | `exampleAsyncSend` | 异步发送 | 异步与批量 |
| 11 | `exampleBatchSend` | 批量发送 | 异步与批量 |
| 12 | `exampleInlineImage` | 内嵌图片 | 附件与编码 |
| 13 | `exampleByteArrayAttachment` | byte[] 附件 | 附件与编码 |
| 14 | `exampleTemplateEngine` | 模板引擎 | 高级功能 |
| 15 | `exampleEmailValidation` | 邮箱地址验证 | 高级功能 |
| 16 | `exampleConfigFileLoading` | 配置文件加载 | 高级功能 |
| 17 | `exampleMailTypeUsage` | MailType 枚举使用 | 高级功能 |

---

## 常见问题

### Q1: 如何配置 SMTP 凭据？

编辑 `src/main/resources/mail.properties` 文件，将以下字段替换为真实值：

- `mail.host`：SMTP 服务器地址（如 `smtp.qq.com`、`smtp.163.com`）
- `mail.port`：SMTP 端口（常用 25、465、587）
- `mail.user`：邮箱用户名（通常为完整邮箱地址）
- `mail.pass`：邮箱密码或授权码
- `mail.from`：发件人地址
- `mail.to`：收件人地址

QQ/163 等邮箱的 `mail.pass` 需使用**授权码**而非登录密码。

### Q2: 运行时所有示例显示 SKIP？

这表示 SMTP 凭据未正确配置。`MailConfig.isConfigured()` 会检测 `mail.host`、`mail.user`、`mail.pass` 三个字段。如果为空或仍为占位符（如 `your-email`、`your-password`），所有需要发送邮件的示例将被跳过。

请检查：
1. `src/main/resources/mail.properties` 中的凭据是否为真实值
2. `mail.user` 和 `mail.pass` 是否包含占位符关键字

### Q3: QQ 邮箱连接认证失败怎么办？

QQ 邮箱使用 SMTP 需要开启授权码功能：

1. 登录 QQ 邮箱网页版
2. 进入「设置」→「账户」
3. 开启「POP3/SMTP 服务」
4. 使用生成的**授权码**作为 `mail.pass` 的值

确保同时设置：
- `mail.host=smtp.qq.com`
- `mail.port=465`
- `mail.ssl.enable=true`

### Q4: 报告在哪里生成？

报告生成在 `build/reports/examples/report.md`，包含每个示例的执行状态（PASS/FAIL/SKIP）、耗时及错误信息。使用 `./gradlew cleanReports` 清理旧报告。

### Q5: 如何只运行单个示例？

使用 `-Dexample.name=` 参数指定方法名：

```bash
./gradlew runExample -Dexample.name=exampleEmailValidation
```

或通过环境变量 `EXAMPLE_NAME` 指定。

### Q6: Gradle 找不到依赖怎么办？

本项目依赖 `cn.ocvo.tool:mail-helper:1.1.2`，该库需要先构建到本地 Maven 仓库：

```bash
# 在 mail-helper 项目根目录执行
./gradlew publishToMavenLocal
```

确保 `~/.m2/repository/cn/ocvo/tool/mail-helper/1.1.2/` 目录下有对应的 JAR 文件。

### Q7: SnakeYAML 缺失错误？

SnakeYAML 依赖已在 `build.gradle` 中声明（`org.yaml:snakeyaml:2.2`），应通过 `mavenCentral()` 自动下载。如遇网络问题，可尝试：

```bash
./gradlew --refresh-dependencies compileJava
```

---

## 注意事项

1. **真实邮件发送**：示例中的邮件发送操作需要真实 SMTP 凭据。未配置凭据时，邮件发送类示例将自动标记为 SKIP（预期行为）。

2. **邮箱授权码**：QQ、163、新浪等国内邮箱通常需要使用授权码而非登录密码。请在邮箱设置中开启 SMTP 服务并生成授权码。

3. **运行时间**：示例运行涉及网络连接，全部 17 个示例执行时间约为数十秒到数分钟不等，取决于网络状况和 SMTP 服务器响应速度。

4. **SKIP 状态**：报告中的 SKIP 状态为预期行为。当 SMTP 凭据未配置时，`checkConfigured()` 方法会抛出 `SkipExampleException`，邮件发送类示例被跳过而非判定为失败。

5. **详细文档**：关于 mail-helper 库的详细 API 使用说明，请参阅 `docs/USAGE_GUIDE.md`。

---

## 许可证

本项目基于 MIT 许可证开源。