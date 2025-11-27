package RESTServerSide.beans;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Statistics {

    private ArrayList<Statistic> statisticsList;

    private static Statistics instance;

    private Statistics() { statisticsList = new ArrayList<Statistic>(); }
    public synchronized static Statistics getInstance(){
        if(instance==null)
            instance = new Statistics();
        return instance;
    }

    // Aggiunge stat
    public synchronized void add(Statistic s){
        statisticsList.add(s);
    }

    // Calcolo della media delle ultime n rilevazioni da un robot
    public synchronized double getAverageFromId(int n, int id){
        ArrayList<Statistic> list = getStatisticsList();
        int j = 0;
        double sum = 0;
        for( int i = list.size() - 1; i >= 0 || j == n; i--){
            if(list.get(i).getSenderID() == id){
                j++;
                sum += list.get(i).getValue();
            }
        }
        return sum/j;
    }

    // Calcolo della media delle rilevazioni tra due timestamp
    public synchronized double getAverageWithTS(long t1, long t2) {
        ArrayList<Statistic> list = getStatisticsList();

        double sum = 0;
        int j = 0;
        for (int i = 0; list.get(i).getTimestamp() < t2; i++) {
            Statistic s = list.get(i);
            if (s.getTimestamp() > t1) {
                j += 1;
                sum += s.getValue();
            }
        }
        return sum/j;
    }

    // Getter
    public ArrayList<Statistic> getStatisticsList() {
        return statisticsList;
    }

}
