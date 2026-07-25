# Mail Helper 工具类使用示例 - 实现计划

## [x] Task 1: 创建项目基础结构和配置
- **Priority**: high
- **Depends On**: None
- **Description**:
  - 创建 `src/main/java/cn/ocvo/examples/` 目录结构
  - 创建 `src/main/resources/` 目录
  - 创建 `src/main/resources/files/` 目录存放附件示例文件
  - 创建 `src/main/resources/templates/` 目录存放模板文件
  - 创建配置文件模板 `src/main/resources/mail.properties`
  - 创建 YAML 配置示例 `src/main/resources/mail.yaml`
  - 创建示例附件文件 `src/main/resources/files/sample.txt`
  - 创建示例内嵌图片占位文件 `src/main/resources/files/sample.png`
  - 创建邮件模板示例 `src/main/resources/templates/welcome-template.txt`
- **Acceptance Criteria Addressed**: AC-1, AC-5
- **Test Requirements**:
  - `programmatic` TR-1.1: 所有目录和文件已创建
  - `programmatic` TR-1.2: mail.properties 包含完整的 SMTP 配置项模板
  - `programmatic` TR-1.3: mail.yaml 包含完整的 YAML 格式配置示例

## [x] Task 2: 创建配置管理类和注解
- **Priority**: high
- **Depends On**: Task 1
- **Description**:
  - 创建 `@MailExample` 注解类，用于标记示例方法
  - 创建 `ExampleResult` 数据类，封装示例执行结果
  - 创建 `MailConfig` 配置管理类，负责：
    - 从 mail.properties 加载 SMTP 凭据
    - 判断凭据是否已配置
    - 提供 MailAccount 对象给示例使用
- **Acceptance Criteria Addressed**: AC-4, AC-5
- **Test Requirements**:
  - `programmatic` TR-2.1: @MailExample 注解可通过反射获取
  - `programmatic` TR-2.2: MailConfig 在凭据完整时返回有效 MailAccount
  - `programmatic` TR-2.3: MailConfig 在凭据缺失时返回 null 并提供状态检查
  - `human-judgement` TR-2.4: 配置管理代码结构清晰，职责明确

## [x] Task 3: 创建基础邮件发送示例（功能模块 1-5）
- **Priority**: high
- **Depends On**: Task 2
- **Description**:
  - 在 `MailUsageExamples` 类中实现以下示例方法：
    - `exampleBasicTextEmail()` - 基础文本邮件发送
    - `examplePresetConfiguration()` - 预设配置（DefaultMailAccounts）
    - `exampleHtmlEmail()` - HTML 邮件发送
    - `exampleSendWithCC()` - 抄送（CC）支持
    - `exampleSendWithCCAndBCC()` - 抄送与密送支持
  - 每个方法标注 `@MailExample` 注解
  - 每个方法包含必要的中文注释
- **Acceptance Criteria Addressed**: AC-1, AC-4, AC-7
- **Test Requirements**:
  - `programmatic` TR-3.1: 5 个示例方法均存在并标注 @MailExample
  - `programmatic` TR-3.2: 每个方法可独立调用无编译错误
  - `human-judgement` TR-3.3: 每个方法的注释清晰说明功能

## [x] Task 4: 创建附件和编码示例（功能模块 6-7）
- **Priority**: high
- **Depends On**: Task 2
- **Description**:
  - 在 `MailUsageExamples` 类中实现以下示例方法：
    - `exampleFileAttachment()` - 文件附件发送
    - `exampleContentTransferEncoding()` - 自定义 Content-Transfer-Encoding
  - 覆盖所有 5 种编码类型（7bit, 8bit, base64, quoted-printable, binary）
  - 展示字符串设置和枚举设置两种方式
- **Acceptance Criteria Addressed**: AC-1, AC-4
- **Test Requirements**:
  - `programmatic` TR-4.1: 2 个示例方法均存在并标注 @MailExample
  - `programmatic` TR-4.2: ContentTransferEncoding 示例覆盖所有 5 种编码类型

## [x] Task 5: 创建连接测试和重试示例（功能模块 8-9）
- **Priority**: high
- **Depends On**: Task 2
- **Description**:
  - 在 `MailUsageExamples` 类中实现以下示例方法：
    - `exampleSmtpConnectivityTest()` - SMTP 连接测试
    - `exampleRetryMechanism()` - 重试机制
  - 连接测试展示成功和失败两种场景的结果处理
  - 重试机制展示 RetryPolicy 的构建和应用
- **Acceptance Criteria Addressed**: AC-1, AC-4
- **Test Requirements**:
  - `programmatic` TR-5.1: 2 个示例方法均存在并标注 @MailExample

## [x] Task 6: 创建异步和批量发送示例（功能模块 10-11）
- **Priority**: high
- **Depends On**: Task 2
- **Description**:
  - 在 `MailUsageExamples` 类中实现以下示例方法：
    - `exampleAsyncSend()` - 异步发送
    - `exampleBatchSend()` - 批量发送
  - 异步发送展示 CompletableFuture 的使用
  - 批量发送展示并发控制和结果汇总
- **Acceptance Criteria Addressed**: AC-1, AC-4
- **Test Requirements**:
  - `programmatic` TR-6.1: 2 个示例方法均存在并标注 @MailExample

## [x] Task 7: 创建高级功能示例（功能模块 12-17）
- **Priority**: high
- **Depends On**: Task 2
- **Description**:
  - 在 `MailUsageExamples` 类中实现以下示例方法：
    - `exampleInlineImage()` - 内嵌图片
    - `exampleByteArrayAttachment()` - byte[] 附件
    - `exampleTemplateEngine()` - 模板引擎
    - `exampleEmailValidation()` - 邮箱地址验证
    - `exampleConfigFileLoading()` - 配置文件加载
    - `exampleMailTypeUsage()` - MailType 枚举使用
  - 邮箱验证和模板引擎示例不需要真实邮件发送
  - 配置文件加载示例演示 Properties 和 YAML 两种格式
- **Acceptance Criteria Addressed**: AC-1, AC-4, AC-5
- **Test Requirements**:
  - `programmatic` TR-7.1: 6 个示例方法均存在并标注 @MailExample
  - `programmatic` TR-7.2: 邮箱验证和模板引擎示例可独立于邮件发送运行

## [x] Task 8: 创建 ExampleRunner 运行器
- **Priority**: high
- **Depends On**: Task 2, Task 3, Task 4, Task 5, Task 6, Task 7
- **Description**:
  - 创建 `ExampleRunner` 类，作为示例执行入口
  - 实现反射机制自动发现 `MailUsageExamples` 类中标注 `@MailExample` 的方法
  - 实现逐个执行、异常捕获、结果汇总
  - 实现 Markdown 报告生成（包含状态、耗时、错误详情）
  - 实现控制台摘要输出
  - 实现正确的退出码（0=全部通过，1=有失败）
  - 支持命令行参数指定运行单个示例
- **Acceptance Criteria Addressed**: AC-2, AC-3, AC-6, AC-8
- **Test Requirements**:
  - `programmatic` TR-8.1: 反射可正确发现所有 @MailExample 方法
  - `programmatic` TR-8.2: 单个示例失败不影响其他示例执行
  - `programmatic` TR-8.3: 报告文件生成在 build/reports/examples/ 目录
  - `programmatic` TR-8.4: 报告包含每个示例的状态、耗时和错误信息
  - `programmatic` TR-8.5: 退出码正确反映整体结果
  - `human-judgement` TR-8.6: 控制台输出格式清晰

## [x] Task 9: 配置 Gradle 构建脚本
- **Priority**: high
- **Depends On**: Task 8
- **Description**:
  - 修改 `build.gradle`：
    - 添加 `application` 插件
    - 配置 `mainClass` 为 `cn.ocvo.examples.ExampleRunner`
    - 创建 `runExamples` 任务
    - 配置报告输出目录
  - 确保 `./gradlew runExamples` 可一键执行所有示例
  - 支持 `-Dexample.name=xxx` 参数运行单个示例
- **Acceptance Criteria Addressed**: AC-2
- **Test Requirements**:
  - `programmatic` TR-9.1: runExamples 任务存在并可执行
  - `programmatic` TR-9.2: 任务执行后生成报告文件
  - `human-judgement` TR-9.3: Gradle 构建脚本结构清晰

## [x] Task 10: 验证整体流程
- **Priority**: medium
- **Depends On**: Task 9
- **Description**:
  - 执行 `./gradlew runExamples` 验证整体流程
  - 检查报告生成
  - 检查退出码
  - 验证示例完整性（所有功能模块均已覆盖）
- **Acceptance Criteria Addressed**: AC-1, AC-2, AC-3, AC-6, AC-8
- **Test Requirements**:
  - `programmatic` TR-10.1: 所有 17 个示例方法被发现并执行
  - `programmatic` TR-10.2: 报告文件包含完整的执行结果
  - `programmatic` TR-10.3: 非邮件发送类示例（验证、模板引擎）正常通过
  - `human-judgement` TR-10.4: 整体代码结构和示例质量符合预期
