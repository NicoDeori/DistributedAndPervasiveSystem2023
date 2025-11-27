package CleaningRobot;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class QuitModule extends Thread{
    private CleaningRobot cleaningRobot;
    private BufferedReader inFromUser;

    public QuitModule(CleaningRobot cleaningRobot) {
        this.cleaningRobot= cleaningRobot;
        this.inFromUser = new BufferedReader(new InputStreamReader(System.in));
    }


    public void run(){
        String message = "";
        do {
            try {
                message = inFromUser.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } while(!message.equals("quit"));
        cleaningRobot.stop();
    }
}
