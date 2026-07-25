# OCVO Mail Helper

A lightweight Java email sending library, providing a simple and intuitive API similar to hutool's MailUtil.

## 📦 Project Information

| Property | Value |
|----------|-------|
| **Group ID** | `cn.ocvo.tool` |
| **Artifact ID** | `mail-helper` |
| **Current Version** | `1.1.1` |
| **Java Version** | `1.8` |
| **Gradle Version** | `8.14` |
| **License** | MIT License |

## ✨ Features

- ✅ Support for mainstream email providers (Gmail, QQ, 163, Yeah, Outlook, etc.)
- ✅ SSL/TLS encryption configuration
- ✅ Text and HTML email sending
- ✅ Group sending, CC, and BCC support
- ✅ Single and multiple attachments (File and byte[])
- ✅ Preset configurations for common email providers
- ✅ Fluent API design similar to hutool
- ✅ Customizable Content-Transfer-Encoding (7bit, 8bit, base64, quoted-printable, binary)
- ✅ SMTP connectivity testing (testConnection method)
- ✅ Retry mechanism with configurable retry policy (max retries, interval, exponential backoff)
- ✅ Async email sending with thread pool and rate limiting
- ✅ Batch email sending with concurrency control and deduplication
- ✅ Connection pool for SMTP connections with eviction and validation
- ✅ Session cache for JavaMail Session reuse with TTL-based expiration
- ✅ Inline image support (CID-based embedding in HTML emails)
- ✅ byte[] attachment support (attach files from memory)
- ✅ Template engine with variable substitution (`${variable}`)
- ✅ Email address validation (RFC 5322 compliant)
- ✅ Configuration file loading (Properties and YAML with environment variable substitution)
- ✅ MailType enum integration for type-safe content type selection

## 🚀 Quick Start

### Maven

```xml
<dependency>
    <groupId>cn.ocvo.tool</groupId>
    <artifactId>mail-helper</artifactId>
    <version>1.1.1</version>
</dependency>
```

### Gradle

```groovy
implementation 'cn.ocvo.tool:mail-helper:1.1.1'
```

## 📝 Usage Examples

### Basic Email Sending

```java
import cn.ocvo.tool.mail.account.MailAccount;
import cn.ocvo.tool.mail.core.MailUtil;
import java.util.Arrays;

// Create mail account
MailAccount account = new MailAccount()
    .setHost("smtp.yeah.net")
    .setPort("25")
    .setAuth(true)
    .setFrom("your-email@yeah.net")
    .setUser("your-email@yeah.net")
    .setPass("your-password");

// Send simple text email
MailUtil.send(account, 
    Arrays.asList("recipient@example.com"), 
    "Test Email", 
    "Hello from OCVO Mail Helper!", 
    false);
```

### Using Preset Configurations

```java
import cn.ocvo.tool.mail.account.DefaultMailAccounts;
import cn.ocvo.tool.mail.core.MailUtil;
import java.util.Arrays;

// Automatically configure based on email domain
MailAccount account = DefaultMailAccounts.getAccountByEmail(
    "your-email@qq.com", 
    "your-password"
);

MailUtil.send(account, 
    Arrays.asList("recipient@example.com"), 
    "Test Email", 
    "Hello!", 
    false);
```

### Send HTML Email

```java
String htmlContent = "<h1>Welcome!</h1><p>This is an HTML email.</p>";

MailUtil.send(account, 
    Arrays.asList("recipient@example.com"), 
    "HTML Email", 
    htmlContent, 
    true);
```

### Send with CC

```java
MailUtil.send(account, 
    Arrays.asList("to@example.com"),      // To
    Arrays.asList("cc@example.com"),      // CC
    "Email with CC", 
    "Content", 
    false);
```

### Send with CC and BCC

```java
MailUtil.send(account, 
    Arrays.asList("to@example.com"),      // To
    Arrays.asList("cc@example.com"),       // CC
    Arrays.asList("bcc@example.com"),      // BCC
    "Email with CC and BCC", 
    "Content", 
    false);
```

### Send with Attachments

```java
import cn.ocvo.tool.mail.builder.MailBuilder;
import java.io.File;

MailBuilder.create(account)
    .to("recipient@example.com")
    .setTitle("Email with Attachment")
    .setContent("Please check the attached file.")
    .addAttachments(new File("document.pdf"))
    .send();
```

### Custom Content-Transfer-Encoding

You can customize the Content-Transfer-Encoding header for email messages. The library provides an enum class `ContentTransferEncoding` for type-safe encoding selection.

#### Using String Value

```java
// Set Content-Transfer-Encoding in MailAccount using string
MailAccount account = new MailAccount()
    .setHost("smtp.yeah.net")
    .setPort("25")
    .setAuth(true)
    .setFrom("your-email@yeah.net")
    .setUser("your-email@yeah.net")
    .setPass("your-password")
    .setContentTransferEncoding("base64");

MailUtil.send(account, 
    Arrays.asList("recipient@example.com"), 
    "Email with Custom Encoding", 
    "Content with special characters: éñü", 
    false);
```

#### Using Enum Value (Recommended)

```java
import cn.ocvo.tool.mail.enums.ContentTransferEncoding;

// Set Content-Transfer-Encoding in MailAccount using enum
MailAccount account = new MailAccount()
    .setHost("smtp.yeah.net")
    .setPort("25")
    .setAuth(true)
    .setFrom("your-email@yeah.net")
    .setUser("your-email@yeah.net")
    .setPass("your-password")
    .setContentTransferEncoding(ContentTransferEncoding.BASE64);
```

#### Using MailBuilder

```java
// Set Content-Transfer-Encoding in MailBuilder (overrides account setting)
MailBuilder.create(account)
    .to("recipient@example.com")
    .setTitle("Email with Custom Encoding")
    .setContent("<h1>HTML Content</h1>")
    .setHtml(true)
    .setContentTransferEncoding(ContentTransferEncoding.QUOTED_PRINTABLE)
    .send();
```

**Supported Encoding Types:**

| Enum Constant | String Value | Description |
|---------------|--------------|-------------|
| `SEVEN_BIT` | `7bit` | US-ASCII characters only, no encoding needed |
| `EIGHT_BIT` | `8bit` | Extended ASCII (8-bit) characters |
| `BASE64` | `base64` | Binary-to-text encoding, suitable for attachments |
| `QUOTED_PRINTABLE` | `quoted-printable` | Suitable for text with many special characters |
| `BINARY` | `binary` | Raw binary data, no encoding |

#### ContentTransferEncoding Enum Methods

```java
// Get enum from string (case-insensitive)
ContentTransferEncoding encoding = ContentTransferEncoding.fromString("base64");

// Check if string is valid encoding
boolean isValid = ContentTransferEncoding.isValid("base64");

// Get string value
String value = encoding.getValue();
```

### SMTP Connectivity Testing

You can test SMTP server connectivity using the `testConnection()` method on `MailAccount`. This is useful for verifying email configuration before sending messages.

```java
import cn.ocvo.tool.mail.account.SmtpConnectivityResult;

// Test SMTP connectivity
MailAccount account = new MailAccount()
    .setHost("smtp.qq.com")
    .setPort("465")
    .setSslEnable(true)
    .setUser("your-email@qq.com")
    .setPass("your-password");

SmtpConnectivityResult result = account.testConnection();
if (result.isSuccess()) {
    System.out.println("SMTP connection successful!");
} else {
    System.out.println("Connection failed: " + result.getMessage());
}
```

The `SmtpConnectivityResult` object provides detailed information about the test:

| Method | Description |
|--------|-------------|
| `isSuccess()` | Returns `true` if the connection test was successful |
| `getStatusCode()` | Returns the status code (0=success, 1=connection failed, 2=handshake failed, 3=auth failed, 4=timeout, 5=config error) |
| `getErrorMessage()` | Returns the error message if the test failed |
| `getMessage()` | Returns a human-readable status message |
| `getDetails()` | Returns a list of detailed log messages from the test |
| `addDetail(String)` | Adds a detail log entry, returns `SmtpConnectivityResult` for chaining |
| `addDetails(List<String>)` | Adds multiple detail log entries, returns `SmtpConnectivityResult` for chaining |
| `getStatusDescription()` | Returns the status description string (e.g. "Success", "Connection failed") |
| `success()` | Static factory method, creates a successful result |
| `failure(int, String)` | Static factory method, creates a failure result with status code and error message |
| `failure(int, String, List)` | Static factory method, creates a failure result with status code, error message, and detail logs |

### Retry Mechanism

Customize retry behavior for email sending with `RetryPolicy`:

```java
import cn.ocvo.tool.mail.core.RetryPolicy;

// Configure retry policy on MailAccount
RetryPolicy policy = RetryPolicy.builder()
    .maxRetries(5)
    .retryIntervalMs(1000)
    .exponentialBackoff(true)
    .maxRetryIntervalMs(60000)
    .build();

account.setRetryPolicy(policy);

MailUtil.send(account, recipients, "Retry Test", "Content", false);
```

### Async Sending

Send emails asynchronously with `CompletableFuture`:

```java
import cn.ocvo.tool.mail.core.AsyncMailService;

// Simple async send
CompletableFuture<Void> future = MailUtil.sendAsync(
    account, recipients, "Async Test", "Content", false);

future.thenRun(() -> System.out.println("Async email sent!"));

// Async via MailBuilder
CompletableFuture<Void> future2 = MailBuilder.create(account)
    .to("recipient@example.com")
    .setTitle("Async Builder Test")
    .setContent("Hello async!")
    .sendAsync();
```

### Batch Sending

Send emails to multiple recipients with concurrency control:

```java
import cn.ocvo.tool.mail.core.BatchSendResult;
import cn.ocvo.tool.mail.core.AsyncMailService;

AsyncMailService asyncService = MailUtil.getAsyncService();

List<String> recipients = Arrays.asList(
    "user1@example.com", "user2@example.com", "user3@example.com");

BatchSendResult result = asyncService.sendBatch(
    account, recipients, "Batch Test", "Hello everyone!", false, 5, true);

System.out.println("Sent: " + result.getSuccessCount() + 
    ", Failed: " + result.getFailureCount());
```

### Inline Images

Embed images directly in HTML emails using CID:

```java
MailBuilder.create(account)
    .to("recipient@example.com")
    .setTitle("Inline Image Test")
    .setHtml(true)
    .setContent("<html><body><h1>Hello</h1>" +
        "<img src='cid:logo' alt='Logo'/>" +
        "<p>Check out the logo above!</p></body></html>")
    .addInlineImage("logo", new File("images/logo.png"))
    .send();
```

### byte[] Attachments

Attach files from in-memory byte arrays:

```java
byte[] pdfData = ...; // Your file data
byte[] imageData = ...;

MailBuilder.create(account)
    .to("recipient@example.com")
    .setTitle("Byte Attachment Test")
    .setContent("Please check the attachments")
    .addAttachment("document.pdf", pdfData, "application/pdf")
    .addAttachment("photo.jpg", imageData, "image/jpeg")
    .send();
```

### Template Engine

Use templates with variable substitution:

```java
import cn.ocvo.tool.mail.template.TemplateEngine;

TemplateEngine engine = TemplateEngine.getInstance();

// Register a template
engine.register("welcome", 
    "Dear ${name}, welcome to ${company}!");

// Process template with variables
Map<String, String> variables = new HashMap<>();
variables.put("name", "John");
variables.put("company", "ACME Corp");

String content = engine.process("welcome", variables);

// Send using MailBuilder
MailBuilder.create(account)
    .to("john@example.com")
    .setTitle("Welcome!")
    .setContent(content)
    .send();
```

### Email Address Validation

Validate email addresses before sending:

```java
import cn.ocvo.tool.mail.validator.EmailValidator;

// Basic validation
boolean valid = EmailValidator.isValid("user@example.com");

// Detailed validation
EmailValidator.ValidationResult result = 
    EmailValidator.validate("invalid-email");
if (!result.isValid()) {
    System.out.println("Invalid: " + result.getMessage());
}

// Set MailAccount to validate all addresses before sending
account.setValidateAddresses(true);
```

### Configuration File Loading

Load email configuration from Properties or YAML files:

```java
import cn.ocvo.tool.mail.config.MailConfigLoader;

// Load from .properties file
MailAccount account = MailConfigLoader.loadAccount("config/mail.properties");

// Load from .yaml file
MailAccount yamlAccount = MailConfigLoader.loadAccount("config/mail.yaml");

// Load all configs from a directory
List<MailAccount> accounts = MailConfigLoader.loadAccounts("config/mail/");
```

Example `mail.properties`:
```properties
mail.host=smtp.qq.com
mail.port=465
mail.ssl.enable=true
mail.auth.enable=true
mail.user=your-email@qq.com
mail.pass=${SMTP_PASSWORD}
mail.from=your-email@qq.com
mail.validate.addresses=true
```

### MailType Usage

Use `MailType` enum for type-safe content type selection:

```java
import cn.ocvo.tool.mail.enums.MailType;

// Send plain text email
MailBuilder.create(account)
    .to("recipient@example.com")
    .setTitle("Text Email")
    .setContent("This is a plain text email")
    .setMailType(MailType.TEXT)
    .send();

// Send HTML email
MailBuilder.create(account)
    .to("recipient@example.com")
    .setTitle("HTML Email")
    .setContent("<h1>This is HTML</h1>")
    .setMailType(MailType.HTML)
    .send();
```

## 📚 API Reference

### MailAccount Configuration Parameters

The `MailAccount` class holds all configuration required to connect to an SMTP server and send emails. All setter methods return `this` for fluent chaining.

| Field Name | Type | Default Value | Description | Example |
|------------|------|---------------|-------------|---------|
| `host` | `String` | `null` | SMTP server hostname or IP address | `"smtp.qq.com"` |
| `port` | `String` | `"25"` | SMTP server port | `"465"`, `"587"` |
| `auth` | `boolean` | `true` | Whether SMTP authentication is required | `true` |
| `from` | `String` | `null` | Sender email address (display address) | `"your-email@qq.com"` |
| `user` | `String` | `null` | SMTP login username (usually the full email) | `"your-email@qq.com"` |
| `pass` | `String` | `null` | SMTP login password or authorization code | `"auth-code-here"` |
| `starttlsEnable` | `boolean` | `false` | Whether to enable STARTTLS (upgrades plain connection to TLS) | `true` |
| `sslEnable` | `boolean` | `false` | Whether to enable SSL/TLS from the beginning (implicit TLS) | `true` |
| `sslProtocols` | `String` | `null` | SSL/TLS protocol version(s) to use | `"TLSv1.2"` |
| `contentTransferEncoding` | `ContentTransferEncoding` | `null` | Default Content-Transfer-Encoding for all outgoing emails | `ContentTransferEncoding.BASE64` |

**Setter Methods (all return `MailAccount`):**

| Method | Parameter | Description |
|--------|-----------|-------------|
| `setHost(String host)` | SMTP server host | Sets the SMTP server hostname |
| `setPort(String port)` | SMTP server port | Sets the SMTP server port |
| `setAuth(boolean auth)` | Whether auth is required | Enables or disables SMTP authentication |
| `setFrom(String from)` | Sender email address | Sets the sender display address |
| `setUser(String user)` | Username | Sets the SMTP login username |
| `setPass(String pass)` | Password | Sets the SMTP login password |
| `setStartTlsEnable(boolean)` | Enable STARTTLS | Enables STARTTLS negotiation |
| `setSslEnable(boolean)` | Enable SSL | Enables implicit SSL/TLS mode |
| `setSslProtocols(String protocols)` | SSL protocol(s) | Sets TLS/SSL protocol versions (e.g., `"TLSv1.2"`) |
| `setContentTransferEncoding(ContentTransferEncoding)` | Encoding enum | Sets encoding via type-safe enum |
| `setContentTransferEncoding(String)` | Encoding string | Sets encoding via string value (e.g., `"base64"`). Passing `null`, `""`, or whitespace-only string clears the encoding |

**Getter Methods:**

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getHost()` | `String` | Returns the SMTP server host |
| `getPort()` | `String` | Returns the SMTP server port |
| `isAuth()` | `boolean` | Returns whether authentication is enabled |
| `getFrom()` | `String` | Returns the sender email address |
| `getUser()` | `String` | Returns the SMTP login username |
| `getPass()` | `String` | Returns the SMTP login password |
| `isStarttlsEnable()` | `boolean` | Returns whether STARTTLS is enabled |
| `isSslEnable()` | `boolean` | Returns whether SSL is enabled |
| `getSslProtocols()` | `String` | Returns the configured SSL protocol(s) |
| `getContentTransferEncoding()` | `ContentTransferEncoding` | Returns the configured content transfer encoding |

**Connection Test:**

| Method | Return Type | Description |
|--------|-------------|-------------|
| `testConnection()` | `SmtpConnectivityResult` | Tests SMTP server connectivity using the current configuration. Returns a result object with success/failure status, status code, and error details. |

---

### MailBuilder API

`MailBuilder` provides a fluent, chainable API for constructing and sending emails with support for attachments, HTML content, and per-message encoding overrides.

#### Creating a MailBuilder

```java
MailBuilder builder = MailBuilder.create(account);
```

#### Chainable Methods

| Method | Parameters | Return Type | Description |
|--------|-----------|-------------|-------------|
| `to(String... to)` | One or more recipient email addresses | `MailBuilder` | Adds TO recipients (appends to existing list) |
| `cc(String... cc)` | One or more CC email addresses | `MailBuilder` | Adds CC recipients (appends to existing list) |
| `bcc(String... bcc)` | One or more BCC email addresses | `MailBuilder` | Adds BCC recipients (appends to existing list) |
| `setTitle(String title)` | Email subject line | `MailBuilder` | Sets the email subject |
| `setContent(String content)` | Email body content | `MailBuilder` | Sets the email body (plain text or HTML depending on `setHtml`) |
| `setHtml(boolean isHtml)` | `true` for HTML, `false` for plain text | `MailBuilder` | Sets whether the content should be sent as HTML |
| `setMailType(MailType type)` | `MailType.TEXT` or `MailType.HTML` | `MailBuilder` | Sets content type via enum. `TEXT` sets `isHtml=false`, `HTML` sets `isHtml=true` |
| `addAttachments(File... files)` | One or more `File` objects | `MailBuilder` | Attaches files to the email |
| `setContentTransferEncoding(ContentTransferEncoding)` | Encoding enum value | `MailBuilder` | Sets per-message Content-Transfer-Encoding (overrides `MailAccount` setting) |
| `setContentTransferEncoding(String)` | Encoding string (e.g., `"base64"`) | `MailBuilder` | Sets per-message Content-Transfer-Encoding via string. Passing `null`, `""`, or whitespace-only string clears the encoding |

#### Terminal Method

| Method | Return Type | Description |
|--------|-------------|-------------|
| `send()` | `void` | Builds and sends the email. If attachments are present, uses multipart mode; otherwise delegates to `MailUtil.send()`. Throws `RuntimeException` on failure. |

---

### MailUtil API

`MailUtil` provides static utility methods for sending emails. It offers three overloaded `send` methods with increasing CC/BCC support.

#### Method Signatures

```java
// Send to single recipient list (no CC, no BCC)
public static void send(MailAccount account,
                        Collection<String> to,
                        String title,
                        String content,
                        boolean isHtml)
```

```java
// Send with CC (no BCC)
public static void send(MailAccount account,
                        Collection<String> to,
                        Collection<String> cc,
                        String title,
                        String content,
                        boolean isHtml)
```

```java
// Send with CC and BCC
public static void send(MailAccount account,
                        Collection<String> to,
                        Collection<String> cc,
                        Collection<String> bcc,
                        String title,
                        String content,
                        boolean isHtml)
```

#### Parameters

| Parameter | Type | Description |
|-----------|------|-------------|
| `account` | `MailAccount` | The mail account configuration (must not be `null`) |
| `to` | `Collection<String>` | List of recipient email addresses (TO field) |
| `cc` | `Collection<String>` | List of CC email addresses (may be `null`) |
| `bcc` | `Collection<String>` | List of BCC email addresses (may be `null`) |
| `title` | `String` | Email subject line |
| `content` | `String` | Email body content |
| `isHtml` | `boolean` | `true` to send as HTML, `false` for plain text |

#### Exceptions

- Throws `IllegalArgumentException` if `account` is `null`, or if `account.getHost()`, `account.getUser()`, or `account.getPass()` is `null` or empty.
- Throws `RuntimeException` wrapping `EmailException` if sending fails.

---

### DefaultMailAccounts

`DefaultMailAccounts` provides preset SMTP configurations for common email providers, allowing quick setup by domain.

#### Supported Domains

| Domain | SMTP Host | Default Port | SSL Enabled |
|--------|-----------|-------------|-------------|
| `gmail.com` | `smtp.gmail.com` | `587` | Yes (STARTTLS) |
| `outlook.com` | `smtp.outlook.com` | `587` | Yes (STARTTLS) |
| `hotmail.com` | `smtp.live.com` | `587` | Yes (STARTTLS) |
| `qq.com` | `smtp.qq.com` | `465` | Yes (SSL) |
| `163.com` | `smtp.163.com` | `25` | No |
| `126.com` | `smtp.126.com` | `25` | No |
| `yeah.net` | `smtp.yeah.net` | `25` | No |
| `sina.com` | `smtp.sina.com` | `25` | No |
| `sohu.com` | `smtp.sohu.com` | `25` | No |
| `aliyun.com` | `smtp.aliyun.com` | `465` | Yes (SSL) |

#### Methods

| Method | Parameters | Return Type | Description |
|--------|-----------|-------------|-------------|
| `getAccountByEmail(String email, String password)` | Full email address and password | `MailAccount` | Creates a pre-configured `MailAccount` based on the email domain. Automatically sets host, port, SSL, from, and user. |
| `getSmtpHost(String domain)` | Email domain (e.g., `"qq.com"`) | `String` | Returns the SMTP host for the given domain, or `null` if not supported |
| `getSmtpPort(String domain)` | Email domain (e.g., `"qq.com"`) | `String` | Returns the default SMTP port for the given domain, or `null` if not supported |

---

### ContentTransferEncoding Enum

`ContentTransferEncoding` defines the standard Content-Transfer-Encoding values from RFC 2045 for email message encoding.

#### Enum Values

| Constant | String Value | Description |
|----------|--------------|-------------|
| `SEVEN_BIT` | `"7bit"` | US-ASCII characters only (0-127), no encoding needed. Suitable for plain text with only ASCII characters. |
| `EIGHT_BIT` | `"8bit"` | 8-bit characters (0-255). Suitable for UTF-8 encoded text with non-ASCII characters. |
| `BASE64` | `"base64"` | Binary-to-ASCII encoding (3 bytes → 4 characters). Suitable for binary attachments or content with many special characters. |
| `QUOTED_PRINTABLE` | `"quoted-printable"` | Special characters encoded as `=XX` hex format. Suitable for text with a small number of special characters; preserves readability. |
| `BINARY` | `"binary"` | Raw binary data with no encoding transformation. May not be supported by all mail gateways. |

#### Methods

| Method | Parameters | Return Type | Description |
|--------|-----------|-------------|-------------|
| `getValue()` | — | `String` | Returns the standard string value (e.g., `"base64"`) |
| `fromString(String value)` | Encoding string (case-insensitive) | `ContentTransferEncoding` | Returns the matching enum constant. Throws `IllegalArgumentException` if the value is not recognized |
| `isValid(String value)` | Encoding string to check | `boolean` | Returns `true` if the string is a valid encoding value |
| `toString()` | — | `String` | Returns the standard string value (same as `getValue()`) |

---

### MailType Enum

`MailType` defines the two supported email content types and integrates with `MailBuilder` for type-safe content type selection.

| Constant | Content Type | Description |
|----------|-------------|-------------|
| `TEXT` | `"text/plain"` | Plain text email, no HTML rendering |
| `HTML` | `"text/html"` | HTML email, supports rich formatting |

#### Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| `getContentType()` | `String` | Returns the MIME content type string |

#### Integration with MailBuilder

```java
// Using MailType instead of setHtml(boolean)
MailBuilder.create(account)
    .to("recipient@example.com")
    .setMailType(MailType.HTML)    // Automatically sets isHtml=true
    .setContent("<h1>Hello</h1>")
    .send();

MailBuilder.create(account)
    .to("recipient@example.com")
    .setMailType(MailType.TEXT)    // Automatically sets isHtml=false
    .setContent("Plain text content")
    .send();
```

---

### MailException

`MailException` is the exception class for mail operations. It extends `RuntimeException`, making it an unchecked exception.

#### Constructors

| Constructor | Description |
|-------------|-------------|
| `MailException(String message)` | Creates an exception with a detail message |
| `MailException(String message, Throwable cause)` | Creates an exception with a detail message and underlying cause |
| `MailException(Throwable cause)` | Creates an exception with an underlying cause |

#### Usage Example

```java
try {
    MailUtil.send(account, recipients, subject, body, false);
} catch (RuntimeException e) {
    System.err.println("Failed to send email: " + e.getMessage());
}
```

> **Note:** The library currently throws `RuntimeException` (not `MailException`) internally when email sending fails. `MailException` is available as a dedicated exception type for user code to throw or catch in custom implementations.

---

## 🔒 SSL/TLS Configuration

### Understanding SSL vs STARTTLS

When configuring email sending, it is crucial to understand the two encryption approaches:

| Feature | SSL (Implicit TLS) | STARTTLS (Explicit TLS) |
|---------|-------------------|------------------------|
| **Connection** | TLS is negotiated immediately upon connecting to the server | Starts with a plain connection, then upgrades to TLS after the SMTP handshake |
| **Typical Port** | `465` (SMTPS) | `587` (SMTP Submission) |
| **Protocol** | Uses `smtps` transport protocol | Uses `smtp` transport protocol with `starttls.enable` |
| **Security** | Always encrypted from the start | Upgrades to encrypted after the `STARTTLS` command |
| **Use Case** | Most email providers (QQ, Gmail, Aliyun) | Gmail, Outlook, Hotmail |

### Port Comparison Table

| Port | Protocol | Description |
|------|----------|-------------|
| `25` | SMTP (unencrypted) | Default SMTP port. Not recommended for production. Used by 163.com, 126.com, yeah.net, sina.com, sohu.com |
| `465` | SMTPS (SSL) | Implicit TLS. Connection is encrypted from the start. Used by QQ, Aliyun |
| `587` | SMTP (STARTTLS) | Explicit TLS. Plain connection upgraded to TLS after handshake. Used by Gmail, Outlook, Hotmail |

### SSL Configuration (Port 465 — Implicit TLS)

For email providers like QQ Mail and Aliyun that require implicit SSL:

```java
MailAccount account = new MailAccount()
    .setHost("smtp.qq.com")
    .setPort("465")
    .setSslEnable(true)
    .setAuth(true)
    .setFrom("your-email@qq.com")
    .setUser("your-email@qq.com")
    .setPass("your-authorization-code");
```

When `sslEnable(true)` is set, the library automatically:
- Uses the `smtps` transport protocol
- Configures `javax.net.ssl.SSLSocketFactory` as the socket factory
- Sets `mail.smtp.ssl.trust` to `*` (trusts all certificates)
- Defaults to `TLSv1.2` if no custom SSL protocol is specified

### STARTTLS Configuration (Port 587 — Explicit TLS)

For email providers like Gmail and Outlook that support STARTTLS:

```java
MailAccount account = new MailAccount()
    .setHost("smtp.gmail.com")
    .setPort("587")
    .setStartTlsEnable(true)
    .setAuth(true)
    .setFrom("your-email@gmail.com")
    .setUser("your-email@gmail.com")
    .setPass("your-app-password");
```

When `starttlsEnable(true)` is set, the library automatically:
- Uses the standard `smtp` transport protocol
- Enables `mail.smtp.starttls.enable`
- Sets SSL protocols and trust properties for the upgrade

### Custom SSL Protocol Version

You can specify a particular TLS/SSL protocol version to comply with security requirements or server constraints:

```java
MailAccount account = new MailAccount()
    .setHost("smtp.example.com")
    .setPort("465")
    .setSslEnable(true)
    .setSslProtocols("TLSv1.2")
    .setAuth(true)
    .setFrom("your-email@example.com")
    .setUser("your-email@example.com")
    .setPass("your-password");
```

You can also combine custom protocols with STARTTLS:

```java
MailAccount account = new MailAccount()
    .setHost("smtp.gmail.com")
    .setPort("587")
    .setStartTlsEnable(true)
    .setSslProtocols("TLSv1.2")
    .setAuth(true)
    .setFrom("your-email@gmail.com")
    .setUser("your-email@gmail.com")
    .setPass("your-app-password");
```

Common SSL protocol values:
- `"TLSv1"` — TLS 1.0 (legacy, not recommended)
- `"TLSv1.1"` — TLS 1.1 (legacy, not recommended)
- `"TLSv1.2"` — TLS 1.2 (current default, widely supported)
- `"TLSv1.3"` — TLS 1.3 (latest, requires Java 11+)

> **Note:** If `sslProtocols` is not set, the library defaults to `"TLSv1.2"` for both SSL and STARTTLS modes.

## ⚠️ Error Handling

### Exception Handling Overview

The library uses runtime exceptions for error reporting, making it easy to handle failures without checked exception boilerplate.

#### How Exceptions Are Thrown

The library wraps all checked exceptions (such as `EmailException` from Apache Commons Email) into unchecked `RuntimeException`:

- **`MailUtil.send()`** methods throw `RuntimeException` wrapping `EmailException` when sending fails
- **`MailBuilder.send()`** method throws `RuntimeException` with descriptive messages:
  - `"Failed to send email"` — general sending failure
  - `"Failed to send email with encoding: {encoding}"` — encoding-specific failure in `forceEncodingAndSend`
  - `"Attachment file not found: {path}"` — attachment file does not exist
  - `"Cannot read attachment file: {path}"` — attachment file is unreadable
- **`MailBuilder.sendMultipart()`** and **`MailUtil.send()`** throw `IllegalArgumentException` for invalid configuration (null account, missing host, user, or password)

#### Using try-catch with MailUtil

```java
try {
    MailUtil.send(account, recipients, subject, body, false);
} catch (RuntimeException e) {
    System.err.println("Failed to send email: " + e.getMessage());
    Throwable cause = e.getCause();
    if (cause != null) {
        System.err.println("Root cause: " + cause.getMessage());
    }
}
```

#### Using try-catch with MailBuilder

```java
try {
    MailBuilder.create(account)
        .to("recipient@example.com")
        .setTitle("Test Email")
        .setContent("Hello!")
        .send();
} catch (RuntimeException e) {
    System.err.println("Failed to send email: " + e.getMessage());
}
```

#### The MailException Class

`MailException` extends `RuntimeException` and is available as a dedicated exception type for custom implementations. It provides three constructors:

```java
throw new MailException("Custom error message");
throw new MailException("Failed to process", originalException);
throw new MailException(originalException);
```

> **Note:** The library currently throws `RuntimeException` (not `MailException`) internally when email sending fails. `MailException` is available for user code to throw or catch in custom implementations.

#### Common Error Scenarios

| Error Message | Possible Cause |
|---------------|---------------|
| `"Failed to send email"` | Network failure, SMTP server error, or configuration issue |
| `"Failed to send email with encoding: quoted-printable"` | Encoding application failure, check root cause |
| `"Attachment file not found: {path}"` | File does not exist at the specified path |
| `"Cannot read attachment file: {path}"` | File permissions prevent reading |
| `IllegalArgumentException: "account must not be null"` | Null account passed to `MailBuilder` |
| `IllegalArgumentException: "account host must not be null or empty"` | SMTP host not configured |

## 🔧 Build and Development

### Environment Requirements

- **Java**: JDK 1.8 or higher
- **Gradle**: 8.14 (included via Gradle Wrapper)

### Build Commands

```bash
# Build project
./gradlew build

# Run tests
./gradlew test

# Generate all artifacts (JAR, sources, javadoc)
./gradlew assemble

# Publish to local Maven repository
./gradlew publishToMavenLocal

# Clean build
./gradlew clean build

# List all available tasks
./gradlew tasks
```

### Build Output

After successful build, the following artifacts are generated in `build/libs/`:

| Artifact | Description |
|----------|-------------|
| `mail-helper-1.1.1.jar` | Main JAR file |
| `mail-helper-1.1.1-sources.jar` | Source code JAR |
| `mail-helper-1.1.1-javadoc.jar` | Javadoc JAR |

## 📤 Release to Maven Central

### Prerequisites

1. **Sonatype Central Portal Account**: Register at [https://central.sonatype.com/](https://central.sonatype.com/)
2. **Project Permission**: Ensure your account has permission to publish under `cn.ocvo.tool`
3. **GPG Key**: Required for signing release versions

### Configuration

Create or update `GRADLE_USER_HOME/gradle.properties` (typically `C:\Users\<username>\.gradle\gradle.properties`):

```properties
# Sonatype Central Portal Authentication
mavenCentralUsername=your_token_username
mavenCentralPassword=your_token_password
sonatypeUsername=your_token_username
sonatypePassword=your_token_password

# GPG Signing Configuration (required for release versions)
signing.gnupg.keyName=YOUR_GPG_KEY_ID
signing.gnupg.passphrase=YOUR_GPG_PASSPHRASE
signing.gnupg.executable=C:/Program Files/GnuPG/bin/gpg.exe
org.gradle.signing.gnupg.executable=C:/Program Files/GnuPG/bin/gpg.exe
```

### GPG Setup (Windows)

1. **Install GPG**: Download from [https://www.gnupg.org/download/](https://www.gnupg.org/download/)
2. **Generate Key**:
   ```bash
   gpg --gen-key
   ```
3. **List Keys**:
   ```bash
   gpg --list-keys
   ```
4. **Upload Public Key**:
   ```bash
   gpg --keyserver keyserver.ubuntu.com --send-keys YOUR_KEY_ID
   ```

### Release Commands

```bash
# Publish snapshot version (no GPG signing required)
./gradlew publishToSonatype

# Publish release version (with GPG signing and auto close/release)
./gradlew publishToSonatype closeAndReleaseSonatypeStagingRepository
```

### Version Control

| Version Type | Format | Example |
|--------------|--------|---------|
| **Snapshot** | `X.Y.Z-SNAPSHOT` | `1.0.6-SNAPSHOT` |
| **Release** | `X.Y.Z` | `1.0.6` |

### Verification

After release:
1. Check [Central Portal Deployments](https://central.sonatype.com/publish/deployments)
2. Search on [Maven Central Search](https://search.maven.org/)
3. Verify dependency can be resolved in your project

## 📁 Project Structure

```
mail-helper/
├── src/main/java/cn/ocvo/
│   ├── tool/
│   │   ├── MailHelper.java                 # Main entry class
│   │   └── mail/
│   │       ├── account/
│   │       │   ├── MailAccount.java        # Mail account configuration
│   │       │   ├── SmtpConnectivityResult.java # SMTP connectivity test result
│   │       │   └── DefaultMailAccounts.java # Preset email configurations
│   │       ├── builder/
│   │       │   └── MailBuilder.java        # Fluent email builder
│   │       ├── core/
│   │       │   └── MailUtil.java           # Core email sending utility
│   │       ├── enums/
│   │       │   ├── ContentTransferEncoding.java # Content-transfer-encoding enumeration
│   │       │   └── MailType.java           # Mail type enumeration
│   │       └── exception/
│   │           └── MailException.java      # Mail exception
│   └── example/
│       ├── QqMailTest.java                 # QQ mail test example
│       ├── CorrectQqMailConfig.java        # QQ mail correct config example
│       ├── MailExamples.java               # Mail usage examples
│       └── MailApiDemo.java                # Mail API demo
├── src/test/java/                      # Test cases
├── build.gradle                        # Build configuration
├── gradle.properties                   # Project properties
├── gradlew                             # Gradle Wrapper (Unix)
├── gradlew.bat                         # Gradle Wrapper (Windows)
└── settings.gradle                     # Project settings
```

## ❓ Common Issues

### Q: Cannot find mail-helper dependency

**A**: After release, Maven Central needs time to sync (typically 1-2 hours). If still unavailable, verify:
- Version number is correct
- Repository is configured to include Maven Central

### Q: GPG signing error: "A problem occurred starting process 'command 'gpg.exe''"

**A**: Configure GPG executable path in `gradle.properties`:
```properties
signing.gnupg.executable=C:/Program Files/GnuPG/bin/gpg.exe
org.gradle.signing.gnupg.executable=C:/Program Files/GnuPG/bin/gpg.exe
```

### Q: Authentication error 401

**A**: Verify credentials in `GRADLE_USER_HOME/gradle.properties`. Ensure:
- Using Sonatype User Token (not password)
- `mavenCentralUsername` and `mavenCentralPassword` are correct
- `GRADLE_USER_HOME` environment variable points to the correct directory

### Q: SSL connection error

**A**: For email providers requiring SSL (like QQ, Gmail), enable SSL:
```java
MailAccount account = new MailAccount()
    .setHost("smtp.qq.com")
    .setPort("465")
    .setSslEnable(true)
    // ... other config
```

### Q: Gradle compatibility issue with Java 8

**A**: Gradle 9.x requires Java 17+. Use Gradle 8.14 for Java 8 compatibility. The project is configured with Gradle 8.14 via wrapper.

### Q: "Could not connect to SMTP host, port 465, response: -1" — SSL connection failure

**A**: This error occurs when the library tries to connect to an SMTP server on port 465 without the proper SSL transport protocol. The fix is to enable SSL with `setSslEnable(true)`. When enabled, the library automatically uses the `smtps` transport protocol:

```java
MailAccount account = new MailAccount()
    .setHost("smtp.qq.com")
    .setPort("465")
    .setSslEnable(true)
    .setAuth(true)
    .setFrom("your-email@qq.com")
    .setUser("your-email@qq.com")
    .setPass("your-authorization-code");
```

### Q: SSL handshake failure or certificate errors

**A**: Some SMTP servers may require a specific TLS version or have certificate trust issues. You can configure the SSL protocol and trust settings:

```java
MailAccount account = new MailAccount()
    .setHost("smtp.example.com")
    .setPort("465")
    .setSslEnable(true)
    .setSslProtocols("TLSv1.2")
    .setAuth(true)
    .setFrom("your-email@example.com")
    .setUser("your-email@example.com")
    .setPass("your-password");
```

The library automatically sets `mail.smtp.ssl.trust` to `*` when SSL is enabled, which trusts all certificates. For production environments, consider specifying a trusted certificate instead.

### Q: Authentication failed (535 Error)

**A**: QQ Mail (and some other providers like Gmail) requires an authorization code (also known as an app password), not your regular login password. To get an authorization code for QQ Mail:

1. Log in to [QQ Mail](https://mail.qq.com/)
2. Go to **Settings** → **Account**
3. Enable **SMTP service** under "POP3/IMAP/SMTP/Exchange/CardDAV/CalDAV Service"
4. Follow the verification process to generate an authorization code
5. Use this authorization code as the password in your configuration:

```java
MailAccount account = new MailAccount()
    .setHost("smtp.qq.com")
    .setPort("465")
    .setSslEnable(true)
    .setAuth(true)
    .setFrom("your-email@qq.com")
    .setUser("your-email@qq.com")
    .setPass("your-authorization-code");
```

### Q: "Failed to send email with encoding: quoted-printable"

**A**: This is a wrapper exception thrown by `forceEncodingAndSend()`. It indicates that the encoding application failed during the send process. To find the actual cause, check the root cause of the exception:

```java
try {
    MailBuilder.create(account)
        .to("recipient@example.com")
        .setTitle("Test Email")
        .setContent("Hello!")
        .setContentTransferEncoding(ContentTransferEncoding.QUOTED_PRINTABLE)
        .send();
} catch (RuntimeException e) {
    System.err.println("Error: " + e.getMessage());
    Throwable rootCause = e.getCause();
    if (rootCause != null) {
        System.err.println("Root cause: " + rootCause.getMessage());
        rootCause.printStackTrace();
    }
}
```

The root cause is typically an SMTP server error, a `MessagingException`, or a `ReflectiveOperationException` when accessing the Apache Commons Email internals via reflection.

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🤝 Contributing

Contributions are welcome! Please feel free to submit issues and pull requests.

## 📧 Contact

- **Email**: xiaojiangzt@gmail.com
- **GitHub**: [https://github.com/defaultw/mail-helper](https://github.com/defaultw/mail-helper)