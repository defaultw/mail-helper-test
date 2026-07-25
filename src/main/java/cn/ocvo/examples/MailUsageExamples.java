package cn.ocvo.examples;

import cn.ocvo.examples.config.MailConfig;
import cn.ocvo.examples.SkipExampleException;
import cn.ocvo.tool.mail.account.MailAccount;
import cn.ocvo.tool.mail.account.DefaultMailAccounts;
import cn.ocvo.tool.mail.account.SmtpConnectivityResult;
import cn.ocvo.tool.mail.builder.MailBuilder;
import cn.ocvo.tool.mail.core.MailUtil;
import cn.ocvo.tool.mail.core.RetryPolicy;
import cn.ocvo.tool.mail.core.AsyncMailService;
import cn.ocvo.tool.mail.core.BatchSendResult;
import cn.ocvo.tool.mail.enums.ContentTransferEncoding;
import cn.ocvo.tool.mail.enums.MailType;
import cn.ocvo.tool.mail.template.TemplateEngine;
import cn.ocvo.tool.mail.validator.EmailValidator;
import cn.ocvo.tool.mail.config.MailConfigLoader;

import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class MailUsageExamples {

    private final MailConfig mailConfig;

    public MailUsageExamples(MailConfig mailConfig) {
        this.mailConfig = mailConfig;
    }

    private void checkConfigured() {
        if (!mailConfig.isConfigured()) {
            throw new SkipExampleException("SMTP 凭据未配置，跳过邮件发送示例。请编辑 mail.properties 填入真实凭据。");
        }
    }

    @MailExample("基础文本邮件发送")
    public void exampleBasicTextEmail() {
        System.out.println("===== 示例 1: 基础文本邮件发送 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            MailUtil.send(account, recipients, "基础文本邮件测试",
                    "这是一封来自 mail-helper 的测试邮件，功能：基础文本发送", false);
            System.out.println("  [OK] 基础文本邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("使用预设配置发送邮件")
    public void examplePresetConfiguration() {
        System.out.println("===== 示例 2: 使用预设配置发送邮件 =====");
        try {
            MailAccount account = DefaultMailAccounts.getAccountByEmail(
                    "your-email@qq.com", "your-password");
            System.out.println("  预设配置加载成功: host=" + account.getHost()
                    + ", port=" + account.getPort() + ", ssl=" + account.isSslEnable());
            List<String> recipients = mailConfig.getRecipients();
            MailUtil.send(account, recipients, "预设配置邮件测试",
                    "这是一封使用预设SMTP配置发送的测试邮件", false);
            System.out.println("  [OK] 预设配置邮件发送成功");
        } catch (Exception e) {
            throw new SkipExampleException(
                "预设配置使用占位凭据 (your-email/your-password), 连接失败属正常现象。"
                + " 错误: " + e.getMessage());
        }
    }

    @MailExample("HTML 邮件发送")
    public void exampleHtmlEmail() {
        System.out.println("===== 示例 3: HTML 邮件发送 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            String htmlContent = "<h1>欢迎使用 Mail Helper</h1>"
                    + "<p>这是一封 <b>HTML</b> 格式的邮件。</p>"
                    + "<ul><li>支持 HTML 标签</li><li>支持样式</li></ul>";
            MailUtil.send(account, recipients, "HTML 邮件测试", htmlContent, true);
            System.out.println("  [OK] HTML 邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("带抄送的邮件发送")
    public void exampleSendWithCC() {
        System.out.println("===== 示例 4: 带抄送的邮件发送 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> to = mailConfig.getRecipients();
            List<String> cc = mailConfig.getCcRecipients();
            MailUtil.send(account, to, cc, "抄送邮件测试",
                    "这是一封带抄送人的测试邮件", false);
            System.out.println("  [OK] 抄送邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("带抄送和密送的邮件发送")
    public void exampleSendWithCCAndBCC() {
        System.out.println("===== 示例 5: 带抄送和密送的邮件发送 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> to = mailConfig.getRecipients();
            List<String> cc = mailConfig.getCcRecipients();
            List<String> bcc = mailConfig.getBccRecipients();
            MailUtil.send(account, to, cc, bcc, "抄送密送邮件测试",
                    "这是一封带抄送和密送的测试邮件", false);
            System.out.println("  [OK] 抄送密送邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("文件附件发送")
    public void exampleFileAttachment() {
        System.out.println("===== 示例 6: 文件附件发送 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            File attachment = new File("src/main/resources/files/sample.txt");
            if (!attachment.exists()) {
                System.out.println("  [SKIP] 附件文件不存在: " + attachment.getPath());
                return;
            }
            MailBuilder.create(account)
                    .to(recipients.toArray(new String[0]))
                    .setTitle("文件附件测试")
                    .setContent("请查收附件中的示例文件。")
                    .addAttachments(attachment)
                    .send();
            System.out.println("  [OK] 附件邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("自定义 Content-Transfer-Encoding")
    public void exampleContentTransferEncoding() {
        System.out.println("===== 示例 7: 自定义 Content-Transfer-Encoding =====");
        ContentTransferEncoding encoding = ContentTransferEncoding.fromString("base64");
        System.out.println("  fromString(\"base64\") = " + encoding);
        System.out.println("  isValid(\"base64\") = " + ContentTransferEncoding.isValid("base64"));
        System.out.println("  isValid(\"invalid\") = " + ContentTransferEncoding.isValid("invalid"));
        System.out.println("  encoding.getValue() = " + encoding.getValue());
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            account.setContentTransferEncoding(ContentTransferEncoding.BASE64);
            List<String> recipients = mailConfig.getRecipients();
            MailUtil.send(account, recipients, "自定义编码邮件测试",
                    "包含特殊字符的内容: éñü 中文测试", false);
            System.out.println("  [OK] 自定义编码邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("SMTP 连接测试")
    public void exampleSmtpConnectivityTest() {
        System.out.println("===== 示例 8: SMTP 连接测试 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            SmtpConnectivityResult result = account.testConnection();
            System.out.println("  连接测试结果:");
            System.out.println("    isSuccess: " + result.isSuccess());
            System.out.println("    getStatusCode: " + result.getStatusCode());
            System.out.println("    getMessage: " + result.getMessage());
            System.out.println("    getDetails: " + result.getDetails());
        } catch (Exception e) {
            System.err.println("  [FAIL] 连接测试异常: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("重试机制")
    public void exampleRetryMechanism() {
        System.out.println("===== 示例 9: 重试机制 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            RetryPolicy policy = RetryPolicy.builder()
                    .maxRetries(3)
                    .retryIntervalMs(1000)
                    .exponentialBackoff(true)
                    .build();
            account.setRetryPolicy(policy);
            List<String> recipients = mailConfig.getRecipients();
            MailUtil.send(account, recipients, "重试机制测试",
                    "这是一封带有重试机制的测试邮件", false);
            System.out.println("  [OK] 重试机制邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("异步发送")
    public void exampleAsyncSend() {
        System.out.println("===== 示例 10: 异步发送 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            System.out.println("  异步发送中...");
            CompletableFuture<Void> future = MailUtil.sendAsync(
                    account, recipients, "异步发送测试",
                    "这是一封异步发送的测试邮件", false);
            future.thenRun(() -> System.out.println("  [OK] 异步邮件发送完成"));
            future.get(30, TimeUnit.SECONDS);
            System.out.println("  异步发送已完成");
        } catch (Exception e) {
            System.err.println("  [FAIL] 异步发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("批量发送")
    public void exampleBatchSend() {
        System.out.println("===== 示例 11: 批量发送 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            AsyncMailService asyncService = MailUtil.getAsyncService();
            List<String> recipients = Arrays.asList(
                    "user1@example.com", "user2@example.com", "user3@example.com");
            System.out.println("  批量发送中（并发=3, 去重=true）...");
            BatchSendResult result = asyncService.sendBatch(
                    account, recipients, "批量发送测试",
                    "这是一封批量发送的测试邮件", false, 3, true);
            System.out.println("  批量发送结果: 成功=" + result.getSuccessCount()
                    + ", 失败=" + result.getFailureCount());
        } catch (Exception e) {
            System.err.println("  [FAIL] 批量发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("内嵌图片")
    public void exampleInlineImage() {
        System.out.println("===== 示例 12: 内嵌图片 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            File imageFile = new File("src/main/resources/files/sample.png");
            if (!imageFile.exists()) {
                System.out.println("  [SKIP] 图片文件不存在: " + imageFile.getPath());
                return;
            }
            MailBuilder.create(account)
                    .to(recipients.toArray(new String[0]))
                    .setTitle("内嵌图片测试")
                    .setHtml(true)
                    .setContent("<html><body><h1>内嵌图片测试</h1>"
                            + "<img src='cid:logo' alt='Logo' width='100px' height='100px' />"
                            + "<p>请查看上方图片</p></body></html>")
                    .addInlineImage("logo", imageFile)
                    .inlineImagesAsDataUri()
                    .send();
            System.out.println("  [OK] 内嵌图片邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("byte[] 附件")
    public void exampleByteArrayAttachment() {
        System.out.println("===== 示例 13: byte[] 附件 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            File txtFile = new File("src/main/resources/files/sample.txt");
            File pngFile = new File("src/main/resources/files/sample.png");
            if (!txtFile.exists() || !pngFile.exists()) {
                System.out.println("  [SKIP] 资源文件不存在, 跳过 byte[] 附件示例");
                return;
            }
            byte[] txtData = Files.readAllBytes(txtFile.toPath());
            byte[] pngData = Files.readAllBytes(pngFile.toPath());
            MailBuilder.create(account)
                    .to(recipients.toArray(new String[0]))
                    .setTitle("byte[] 附件测试")
                    .setContent("请查收附件中的文件（以byte[]形式添加）")
                    .addAttachment("document.pdf", txtData, "application/pdf")
                    .addAttachment("image.png", pngData, "image/png")
                    .send();
            System.out.println("  [OK] byte[] 附件邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("模板引擎")
    public void exampleTemplateEngine() {
        System.out.println("===== 示例 14: 模板引擎 =====");
        try {
            TemplateEngine engine = TemplateEngine.getInstance();
            engine.register("welcome",
                    "亲爱的 ${name}，欢迎加入 ${company}！您的账号 ${username} 已激活。");
            Map<String, String> variables = new HashMap<>();
            variables.put("name", "张三");
            variables.put("company", "OCVO科技");
            variables.put("username", "zhangsan@example.com");
            String content = engine.process("welcome", variables);
            System.out.println("  模板处理结果: " + content);
            checkConfigured();
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            MailBuilder.create(account)
                    .to(recipients.toArray(new String[0]))
                    .setTitle("模板引擎测试")
                    .setContent(content)
                    .send();
            System.out.println("  [OK] 模板邮件发送成功");
        } catch (SkipExampleException e) {
            throw e;
        } catch (Exception e) {
            System.err.println("  [FAIL] 模板引擎异常: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("邮箱地址验证")
    public void exampleEmailValidation() {
        System.out.println("===== 示例 15: 邮箱地址验证 =====");
        try {
            System.out.println("  isValid(\"user@example.com\"): "
                    + EmailValidator.isValid("user@example.com"));
            System.out.println("  isValid(\"invalid-email\"): "
                    + EmailValidator.isValid("invalid-email"));
            EmailValidator.ValidationResult result1 = EmailValidator.validate("test@domain");
            System.out.println("  validate(\"test@domain\"): valid="
                    + result1.isValid() + ", message=" + result1.getMessage());
            EmailValidator.ValidationResult result2 = EmailValidator.validate("bad");
            System.out.println("  validate(\"bad\"): valid="
                    + result2.isValid() + ", message=" + result2.getMessage());
        } catch (Exception e) {
            System.err.println("  [FAIL] 验证异常: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("配置文件加载")
    public void exampleConfigFileLoading() {
        System.out.println("===== 示例 16: 配置文件加载 =====");
        try {
            MailAccount propAccount = MailConfigLoader.loadAccount(
                    "src/main/resources/mail.properties");
            if (propAccount != null) {
                System.out.println("  Properties 加载成功: host="
                        + propAccount.getHost() + ", user=" + propAccount.getUser());
            } else {
                System.out.println("  Properties 加载返回 null");
            }
            MailAccount yamlAccount = MailConfigLoader.loadAccount(
                    "src/main/resources/mail.yaml");
            if (yamlAccount != null) {
                System.out.println("  YAML 加载成功: host="
                        + yamlAccount.getHost() + ", ssl=" + yamlAccount.isSslEnable());
            } else {
                System.out.println("  YAML 加载返回 null");
            }
        } catch (Exception e) {
            System.err.println("  [FAIL] 配置加载异常: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @MailExample("MailType 枚举使用")
    public void exampleMailTypeUsage() {
        System.out.println("===== 示例 17: MailType 枚举使用 =====");
        checkConfigured();
        try {
            MailAccount account = mailConfig.getAccount();
            List<String> recipients = mailConfig.getRecipients();
            MailBuilder.create(account)
                    .to(recipients.toArray(new String[0]))
                    .setTitle("MailType TEXT 测试")
                    .setContent("这是纯文本邮件")
                    .setMailType(MailType.TEXT)
                    .send();
            System.out.println("  [OK] MailType.TEXT 邮件发送成功");
            MailBuilder.create(account)
                    .to(recipients.toArray(new String[0]))
                    .setTitle("MailType HTML 测试")
                    .setContent("<h1>这是HTML邮件</h1><p>使用 MailType.HTML 发送</p>")
                    .setMailType(MailType.HTML)
                    .send();
            System.out.println("  [OK] MailType.HTML 邮件发送成功");
        } catch (Exception e) {
            System.err.println("  [FAIL] 发送失败: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}