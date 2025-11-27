package RESTServerSide.beans;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Robot {
    private int id;
    private int port;
    private String ip;

    public Robot(int id, int port, String ip) {
        this.id = id;
        this.port = port;
        this.ip = ip;
    }

    public Robot(){}

    // Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    // Getter
    public int getId() {
        return id;
    }

    public int getPort() {
        return port;
    }

    public String getIp() {
        return ip;
    }

}
