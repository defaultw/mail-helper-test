package cn.ocvo.examples;

public class ExampleResult {
    
    public enum Status {
        PASS, FAIL, SKIP
    }
    
    private String methodName;
    private String description;
    private Status status;
    private long durationMs;
    private String errorMessage;
    private String details;
    
    public ExampleResult(String methodName, String description) {
        this.methodName = methodName;
        this.description = description;
        this.status = Status.SKIP;
        this.durationMs = 0;
        this.errorMessage = null;
        this.details = "";
    }
    
    public String getMethodName() {
        return methodName;
    }
    
    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Status getStatus() {
        return status;
    }
    
    public void setStatus(Status status) {
        this.status = status;
    }
    
    public long getDurationMs() {
        return durationMs;
    }
    
    public void setDurationMs(long durationMs) {
        this.durationMs = durationMs;
    }
    
    public String getErrorMessage() {
        return errorMessage;
    }
    
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
    
    public String getDetails() {
        return details;
    }
    
    public void setDetails(String details) {
        this.details = details;
    }
    
    @Override
    public String toString() {
        String statusIcon;
        switch (status) {
            case PASS: statusIcon = "✅ PASS"; break;
            case FAIL: statusIcon = "❌ FAIL"; break;
            case SKIP: statusIcon = "⏭️ SKIP"; break;
            default: statusIcon = "❓ UNKNOWN";
        }
        return String.format("%s | %s | %dms | %s",
            statusIcon, methodName, durationMs,
            errorMessage != null ? errorMessage : description);
    }
}