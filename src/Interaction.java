public class Interaction {
    private String sourceId;
    private String targetId;
    private double confidence_Score;
    private int rawScore;

    public Interaction(String sourceId,String targetId,int score){
        this.sourceId= sourceId;
        this.targetId = targetId;
        this.rawScore=score;//new
        this.confidence_Score = score/1000.0;//string assigned for confidence score between 0 to 1
    }

    public String getTargetId() {
        return targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public String getSourceId() {
        return sourceId;
    }

    public void setSourceId(String sourceId) {
        this.sourceId = sourceId;
    }

    public double getConfidence_Score() {
        return confidence_Score;
    }

    public int getRawScore() {
        return rawScore;
    }

    public void setConfidence_Score(double confidence_Score) {
        this.confidence_Score = confidence_Score;
    }
}
