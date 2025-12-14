package main;

public class DetectionResult {
    private final int count;
    private final double confidence; // 0..1 or -1 if not applicable
    private final String message;

    public DetectionResult(int count, double confidence, String message) {
        this.count = count;
        this.confidence = confidence;
        this.message = message;
    }

    public int getCount() { 
        return count; 
    }

    public double getConfidence() { 
        return confidence; 
    }

    public String getMessage() { 
        return message; 
    }

    @Override
    public String toString() {
        if (confidence >= 0) {
            return String.format("Count: %d (confidence %.2f) — %s", count, confidence, message);
        } else {
            return String.format("Count: %d — %s", count, message);
        }
    }
}