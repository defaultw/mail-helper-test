# Mail Helper 工具类使用示例 - 产品需求文档

## Overview
- **Summary**: 为 `cn.ocvo.tool:mail-helper:1.1.1-SNAPSHOT` 工具类编写完整的使用示例程序，覆盖文档 `docs/USAGE_GUIDE.md` 中描述的所有功能模块。通过 Gradle 一键执行机制，实现示例的自动发现、运行和报告生成。
- **Purpose**: 当前项目已引入 mail-helper 依赖，但缺少可运行的示例代码。本项目旨在创建一套可实际发送邮件的示例程序，帮助开发者快速了解和验证 mail-helper 库的各项功能。
- **Target Users**: Java 开发者、QA 工程师、邮件服务集成开发者

## Goals
- 编写覆盖 USAGE_GUIDE.md 中所有功能模块的使用示例
- 示例代码可通过 Gradle 任务一键执行
- 自动发现并运行所有示例
- 生成包含通过/失败状态及详细日志的测试报告
- 支持真实邮件发送（需用户配置真实的 SMTP 凭据）
- 示例代码符合项目编码规范，具备良好的可读性和可维护性

## Non-Goals (Out of Scope)
- 不编写单元测试（JUnit 测试用例），本项目为使用示例
- 不实现 mail-helper 库本身的功能
- 不提供 UI 界面
- 不实现 CI/CD 流水线配置

## Background & Context
- 项目 `mail-helper-test` 已在 `build.gradle` 第 14 行引入 `cn.ocvo.tool:mail-helper:1.1.1-SNAPSHOT` 依赖
- `docs/USAGE_GUIDE.md` 第 57 行 "Usage Examples" 章节详细描述了 mail-helper 库的所有功能模块及 API
- 项目使用 Gradle 8.14 作为构建工具，Java 1.8 作为目标运行时
- 当前项目无任何源代码文件，需从零开始创建

## Functional Requirements

- **FR-1**: 创建示例主类 `MailUsageExamples`，包含覆盖所有功能模块的示例方法
- **FR-2**: 示例方法覆盖以下核心功能：
  - FR-2.1: 基础文本邮件发送
  - FR-2.2: 预设配置（DefaultMailAccounts）
  - FR-2.3: HTML 邮件发送
  - FR-2.4: 抄送（CC）支持
  - FR-2.5: 抄送（CC）与密送（BCC）支持
  - FR-2.6: 文件附件发送
  - FR-2.7: 自定义 Content-Transfer-Encoding（字符串和枚举）
  - FR-2.8: SMTP 连接测试
  - FR-2.9: 重试机制（RetryPolicy）
  - FR-2.10: 异步发送
  - FR-2.11: 批量发送
  - FR-2.12: 内嵌图片（Inline Images）
  - FR-2.13: byte[] 附件
  - FR-2.14: 模板引擎
  - FR-2.15: 邮箱地址验证
  - FR-2.16: 配置文件加载（Properties 和 YAML）
  - FR-2.17: MailType 枚举使用
- **FR-3**: 创建示例运行器 `ExampleRunner`，具备以下能力：
  - FR-3.1: 通过反射自动发现所有标注 `@MailExample` 注解的方法
  - FR-3.2: 逐个执行示例方法，捕获异常
  - FR-3.3: 汇总执行结果（通过/失败/跳过）
  - FR-3.4: 生成 Markdown 格式的测试报告
  - FR-3.5: 控制台输出执行摘要
  - FR-3.6: 根据执行结果返回正确的退出码
- **FR-4**: 创建邮件配置管理类，支持从 Properties 文件加载 SMTP 凭据
- **FR-5**: 提供配置文件模板（mail.properties），用户填写真实凭据后即可发送邮件
- **FR-6**: 配置文件未填写时，邮件发送类示例自动跳过并给出提示
- **FR-7**: 在 build.gradle 中配置 `runExamples` Gradle 任务，支持一键执行
- **FR-8**: 创建示例所需的资源文件（附件、内嵌图片、模板文件等）

## Non-Functional Requirements

- **NFR-1**: 示例代码应符合 Java 1.8 兼容性
- **NFR-2**: 示例方法应具备良好的可读性，每个方法展示一个明确的功能点
- **NFR-3**: 示例方法应包含必要的中文注释说明用途
- **NFR-4**: 报告生成应在 `build/reports/examples/` 目录下
- **NFR-5**: 运行时如果某个示例失败，不应影响其他示例的执行
- **NFR-6**: 示例执行的总耗时应在报告中体现

## Constraints

- **Technical**:
  - 必须使用 Java 1.8 兼容的语法和 API
  - 依赖 `cn.ocvo.tool:mail-helper:1.1.1-SNAPSHOT`
  - 构建工具为 Gradle 8.14
  - 仅使用 `mavenCentral()` 仓库
- **Business**:
  - 邮件发送需要真实的 SMTP 凭据，由用户自行提供
- **Dependencies**:
  - `cn.ocvo.tool:mail-helper:1.1.1-SNAPSHOT`（已在 build.gradle 中配置）

## Assumptions

- 用户已正确配置 mail-helper 依赖可从 Maven Central 或本地仓库解析
- 用户有可用的 SMTP 服务账号（如 QQ 邮箱、163 邮箱等）
- 用户愿意在 `src/main/resources/mail.properties` 中填入真实的 SMTP 凭据
- 运行环境可访问外网 SMTP 服务器
- 示例中使用的收件人地址为 `recipient@example.com`（用户可按需修改）

## Acceptance Criteria

### AC-1: 示例代码完整性
- **Given**: USAGE_GUIDE.md 中的 Usage Examples 章节
- **When**: 检查 MailUsageExamples.java
- **Then**: 包含所有 17 个功能模块的示例方法
- **Verification**: `programmatic`

### AC-2: Gradle 一键执行
- **Given**: 项目已正确配置
- **When**: 执行 `./gradlew runExamples`
- **Then**: 所有示例被自动发现并执行，生成测试报告
- **Verification**: `programmatic`

### AC-3: 报告生成
- **Given**: 示例执行完成
- **When**: 检查 `build/reports/examples/` 目录
- **Then**: 存在 report.md 文件，包含每个示例的通过/失败状态、耗时和错误详情
- **Verification**: `programmatic`

### AC-4: 真实邮件发送
- **Given**: 用户已在 mail.properties 中配置真实 SMTP 凭据
- **When**: 执行邮件发送类示例
- **Then**: 示例成功执行，邮件实际发送到指定收件人
- **Verification**: `programmatic`（需用户确认收件箱收到邮件）

### AC-5: 配置缺失时优雅降级
- **Given**: mail.properties 未填写凭据
- **When**: 执行示例
- **Then**: 需要真实邮件发送的示例被标记为 SKIPPED，非邮件发送类示例正常执行
- **Verification**: `programmatic`

### AC-6: 单个示例失败不影响整体
- **Given**: 某个示例执行时抛出异常
- **When**: ExampleRunner 捕获异常
- **Then**: 该示例标记为 FAIL，后续示例继续执行，最终报告包含完整结果
- **Verification**: `programmatic`

### AC-7: 代码可读性
- **Given**: MailUsageExamples.java 源代码
- **When**: 人工审查
- **Then**: 每个示例方法有明确的功能说明，代码结构清晰，易于理解
- **Verification**: `human-judgment`

### AC-8: 退出码正确
- **Given**: 所有示例执行完成
- **When**: 检查进程退出码
- **Then**: 全部通过时退出码为 0，有失败时退出码为 1
- **Verification**: `programmatic`

## Open Questions
- [ ] 用户是否需要支持从命令行参数传入邮件配置（如 `-Dmail.config.path=/path/to/config`）？
- [ ] 是否需要支持运行单个示例（如 `-Dexample.name=basicEmail`）？
- [ ] 报告格式是否需要同时支持 HTML 和 Markdown？
