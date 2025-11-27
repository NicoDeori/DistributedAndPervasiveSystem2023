package RESTServerSide.beans;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Statistic {
    private double value;
    private long timestamp;
    private int senderID;

    public Statistic(double value, long timestamp, int senderID) {
        this.value = value;
        this.timestamp = timestamp;
        this.senderID = senderID;
    }

    // Getter
    public long getTimestamp() {
        return timestamp;
    }

    public double getValue() {
        return value;
    }

    public int getSenderID() {
        return senderID;
    }

    // Setter
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public void setSender(int senderID) {
        this.senderID = senderID;
    }
}
