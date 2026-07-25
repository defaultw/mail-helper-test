package cn.ocvo.examples.config;

import cn.ocvo.tool.mail.account.MailAccount;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

public class MailConfig {

    private static final String DEFAULT_CONFIG_PATH = "mail.properties";
    
    private final Properties properties;
    private final String configPath;
    private Boolean configured = null;

    public MailConfig() {
        this(DEFAULT_CONFIG_PATH);
    }

    public MailConfig(String configPath) {
        this.configPath = configPath;
        this.properties = new Properties();
        loadConfig();
    }

    private void loadConfig() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(configPath)) {
            if (is != null) {
                properties.load(is);
            }
        } catch (IOException e) {
            System.err.println("警告: 无法加载配置文件 " + configPath + ": " + e.getMessage());
        }
    }

    public boolean isConfigured() {
        if (configured != null) {
            return configured;
        }
        String host = properties.getProperty("mail.host", "").trim();
        String user = properties.getProperty("mail.user", "").trim();
        String pass = properties.getProperty("mail.pass", "").trim();
        
        if (host.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            configured = false;
        } else if (isPlaceholder(user) || isPlaceholder(pass)) {
            configured = false;
        } else {
            configured = true;
        }
        
        if (!configured) {
            System.out.println("提示: SMTP 凭据未完整配置 (host/user/pass), 邮件发送类示例将被跳过。");
            System.out.println("请编辑 src/main/resources/mail.properties 填入真实的 SMTP 凭据。");
        }
        
        return configured;
    }

    private boolean isPlaceholder(String value) {
        if (value == null || value.isEmpty()) {
            return true;
        }
        String lower = value.toLowerCase();
        return lower.contains("your-") || lower.contains("your_") 
            || lower.contains("example.com") || lower.contains("example")
            || lower.contains("placeholder") || lower.contains("changeme")
            || lower.contains("your-email") || lower.contains("your-password")
            || lower.contains("your-authorization");
    }

    public MailAccount getAccount() {
        if (!isConfigured()) {
            return null;
        }
        MailAccount account = new MailAccount();
        account.setHost(properties.getProperty("mail.host", "").trim());
        account.setPort(properties.getProperty("mail.port", "25").trim());
        account.setAuth(Boolean.parseBoolean(properties.getProperty("mail.auth.enable", "true").trim()));
        account.setFrom(properties.getProperty("mail.from", "").trim());
        account.setUser(properties.getProperty("mail.user", "").trim());
        account.setPass(properties.getProperty("mail.pass", "").trim());
        account.setSslEnable(Boolean.parseBoolean(properties.getProperty("mail.ssl.enable", "false").trim()));
        account.setStartTlsEnable(Boolean.parseBoolean(properties.getProperty("mail.starttls.enable", "false").trim()));
        
        String validateAddr = properties.getProperty("mail.validate.addresses", "false").trim();
        try {
            account.setValidateAddresses(Boolean.parseBoolean(validateAddr));
        } catch (Exception e) {
        }
        
        return account;
    }

    public List<String> getRecipients() {
        String to = properties.getProperty("mail.to", "").trim();
        if (to.isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.asList(to.split("\\s*,\\s*"));
    }

    public List<String> getCcRecipients() {
        String cc = properties.getProperty("mail.cc", "").trim();
        if (cc.isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.asList(cc.split("\\s*,\\s*"));
    }

    public List<String> getBccRecipients() {
        String bcc = properties.getProperty("mail.bcc", "").trim();
        if (bcc.isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.asList(bcc.split("\\s*,\\s*"));
    }

    public String getConfigPath() {
        return configPath;
    }

    public String getProperty(String key) {
        return properties.getProperty(key, "");
    }
}