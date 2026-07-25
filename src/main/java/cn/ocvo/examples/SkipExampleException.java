package cn.ocvo.examples;

public class SkipExampleException extends RuntimeException {
    
    private final String reason;
    
    public SkipExampleException(String reason) {
        super(reason);
        this.reason = reason;
    }
    
    public String getReason() {
        return reason;
    }
}