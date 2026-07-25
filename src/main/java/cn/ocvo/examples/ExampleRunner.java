package cn.ocvo.examples;

import cn.ocvo.examples.config.MailConfig;
import cn.ocvo.examples.SkipExampleException;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ExampleRunner {

    private static final String REPORT_DIR = "build/reports/examples";
    private static final String REPORT_FILE = "report.md";

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Mail Helper 使用示例运行器");
        System.out.println("========================================");
        System.out.println();

        String exampleName = System.getProperty("example.name", "").trim();
        if (exampleName.isEmpty()) {
            exampleName = System.getenv("EXAMPLE_NAME");
            if (exampleName != null) {
                exampleName = exampleName.trim();
            } else {
                exampleName = "";
            }
        }
        String configPath = System.getProperty("mail.config.path", "").trim();
        if (configPath.isEmpty()) {
            configPath = System.getenv("MAIL_CONFIG_PATH");
            if (configPath != null) {
                configPath = configPath.trim();
            } else {
                configPath = "mail.properties";
            }
        }

        System.out.println("配置文件: " + configPath);
        System.out.println("运行模式: " + (exampleName.isEmpty() ? "全部示例" : "单个示例: " + exampleName));
        System.out.println();

        MailConfig mailConfig = new MailConfig(configPath);

        if (!mailConfig.isConfigured()) {
            System.out.println("注意: SMTP 凭据未完整配置, 邮件发送类示例将被跳过。");
            System.out.println("请编辑 src/main/resources/mail.properties 填入真实 SMTP 凭据。");
            System.out.println();
        }

        MailUsageExamples examples = new MailUsageExamples(mailConfig);
        List<ExampleResult> results = new ArrayList<>();

        List<Method> exampleMethods = discoverExamples();
        System.out.println("发现 " + exampleMethods.size() + " 个示例方法");
        System.out.println();

        int total = 0;
        int passed = 0;
        int failed = 0;
        int skipped = 0;

        long startTime = System.currentTimeMillis();

        for (Method method : exampleMethods) {
            MailExample annotation = method.getAnnotation(MailExample.class);
            String description = annotation.value();
            String methodName = method.getName();

            if (!exampleName.isEmpty() && !exampleName.equalsIgnoreCase(methodName)) {
                continue;
            }

            total++;
            System.out.printf("[%d/%d] 执行: %s (%s) ... ", total,
                exampleName.isEmpty() ? exampleMethods.size() : 1,
                methodName, description);

            ExampleResult result = new ExampleResult(methodName, description);
            long methodStart = System.currentTimeMillis();

            try {
                method.setAccessible(true);
                method.invoke(examples);
                result.setStatus(ExampleResult.Status.PASS);
                System.out.println("✅ PASS");
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                if (cause instanceof SkipExampleException) {
                    result.setStatus(ExampleResult.Status.SKIP);
                    result.setErrorMessage(cause.getMessage());
                    System.out.println("⏭️ SKIP - " + cause.getMessage());
                } else {
                    String errorMsg = cause != null ? cause.getMessage() : e.getMessage();
                    result.setStatus(ExampleResult.Status.FAIL);
                    result.setErrorMessage(errorMsg);
                    System.out.println("❌ FAIL - " + errorMsg);
                }
            } catch (SkipExampleException e) {
                result.setStatus(ExampleResult.Status.SKIP);
                result.setErrorMessage(e.getMessage());
                System.out.println("⏭️ SKIP - " + e.getMessage());
            } catch (Exception e) {
                result.setStatus(ExampleResult.Status.FAIL);
                result.setErrorMessage(e.getMessage());
                System.out.println("❌ FAIL - " + e.getMessage());
            }

            long duration = System.currentTimeMillis() - methodStart;
            result.setDurationMs(duration);
            results.add(result);

            if (result.getStatus() == ExampleResult.Status.PASS) passed++;
            else if (result.getStatus() == ExampleResult.Status.FAIL) failed++;
            else skipped++;
        }

        long totalDuration = System.currentTimeMillis() - startTime;

        System.out.println();
        System.out.println("========================================");
        System.out.println("  执行摘要");
        System.out.println("========================================");
        System.out.printf("  总计: %d 个示例%n", total);
        System.out.printf("  通过: %d ✅%n", passed);
        System.out.printf("  失败: %d ❌%n", failed);
        System.out.printf("  跳过: %d ⏭️%n", skipped);
        System.out.printf("  耗时: %d ms%n", totalDuration);
        System.out.println("========================================");

        generateReport(results, passed, failed, skipped, total, totalDuration, configPath);

        System.exit(failed > 0 ? 1 : 0);
    }

    private static List<Method> discoverExamples() {
        List<Method> methods = new ArrayList<>();
        try {
            Class<?> clazz = MailUsageExamples.class;
            for (Method method : clazz.getDeclaredMethods()) {
                if (method.isAnnotationPresent(MailExample.class)) {
                    methods.add(method);
                }
            }
            methods.sort(Comparator.comparing(Method::getName));
        } catch (Exception e) {
            System.err.println("扫描示例方法失败: " + e.getMessage());
        }
        return methods;
    }

    private static void generateReport(List<ExampleResult> results,
            int passed, int failed, int skipped, int total,
            long totalDuration, String configPath) {
        File reportDir = new File(REPORT_DIR);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }

        File reportFile = new File(reportDir, REPORT_FILE);
        try (FileWriter writer = new FileWriter(reportFile)) {
            writer.write("# Mail Helper 使用示例报告\n\n");
            writer.write("**生成时间**: " + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n\n");

            writer.write("## 执行摘要\n\n");
            writer.write("| 指标 | 值 |\n");
            writer.write("|------|----|\n");
            writer.write("| 总计 | " + total + " |\n");
            writer.write("| 通过 | " + passed + " ✅ |\n");
            writer.write("| 失败 | " + failed + " ❌ |\n");
            writer.write("| 跳过 | " + skipped + " ⏭️ |\n");
            writer.write("| 总耗时 | " + totalDuration + " ms |\n");
            writer.write("| 配置文件 | " + configPath + " |\n\n");

            writer.write("## 详细结果\n\n");
            writer.write("| # | 方法名 | 描述 | 状态 | 耗时(ms) | 错误信息 |\n");
            writer.write("|---|--------|------|------|----------|----------|\n");

            int index = 1;
            for (ExampleResult result : results) {
                String statusIcon;
                switch (result.getStatus()) {
                    case PASS: statusIcon = "✅ PASS"; break;
                    case FAIL: statusIcon = "❌ FAIL"; break;
                    case SKIP: statusIcon = "⏭️ SKIP"; break;
                    default: statusIcon = "❓";
                }
                String errorMsg = result.getErrorMessage() != null
                    ? result.getErrorMessage().replace("|", "\\|")
                    : "-";
                writer.write(String.format("| %d | %s | %s | %s | %d | %s |\n",
                    index++,
                    result.getMethodName(),
                    result.getDescription(),
                    statusIcon,
                    result.getDurationMs(),
                    errorMsg));
            }

            writer.write("\n## 结论\n\n");
            if (failed == 0) {
                writer.write("🎉 **所有示例执行成功！**\n");
            } else {
                writer.write("⚠️ **有 " + failed + " 个示例失败，请检查上方错误信息。**\n");
            }

        } catch (IOException e) {
            System.err.println("生成报告失败: " + e.getMessage());
        }

        System.out.println("\n报告已生成: " + reportFile.getAbsolutePath());
    }
}