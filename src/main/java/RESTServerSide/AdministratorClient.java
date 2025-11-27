package RESTServerSide;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import java.util.Scanner;

public class AdministratorClient {
    public static String restAddressRobots = "http://localhost:1337/cleaningrobots/";
    public static String restAddressStatistics = "http://localhost:1337/statistics/";
    public static Client client = Client.create();
    public static Scanner sc=new Scanner(System.in);

    static String commandList = "\nCommand list:\n\n" +
            "\t1. Get cleaning robots list in the city\n" +
            "\t2. Get the average of the last n air pollution levels sent to the server by a\n" +
            "robot\n" +
            "\t3. Get the average of the air pollution levels sent by all the robots to the\n" +
            "server and occurred from timestamps t1 and t2\n" +
            "\t4. Quit\n\n" +
            "Insert a command between 1 and 4: ";

    // Get robot list

    private static void getRobotList(){
        WebResource webResource = client.resource(restAddressRobots + "get");
        ClientResponse response = webResource.type("application/json").get(ClientResponse.class);
        try {
            JSONArray r = new JSONArray(response.getEntity(String.class));
            System.out.println( (r.length() > 0)? "Robots in the city: \n" : "No robots found\n");
            for (int i = 0; i < r.length(); i++) {
                JSONObject o = r.getJSONObject(i);
                System.out.println((i+1)+". robot: " + "\n\t- id: "+ o.getInt("id")
                        + "\n\t- ip: " + o.getString("ip") + "\n\t- port: " + o.getInt("port") + '\n');
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    // Ottiene la media della pollution tra due ts
    private static void getAvgTS(){
        System.out.print("\nEnter first timestamp: ");
        long t1 = sc.nextLong();
        System.out.print("Enter second timestamp: ");
        long t2 = sc.nextLong();
        WebResource webResource = client
                .resource(restAddressStatistics + "get/avgts/" + t1 + "-" + t2);
        ClientResponse response = webResource.type("application/json")
                .get(ClientResponse.class);
        System.out.println("Average air pollution " +
                "between " + t1 + " and " + t2 + ": " +
                response.getEntity(String.class));
    }

    // Ottiene la media della pollution delle ultime n misurazioni di un robot
    private static void getLastNStats(){
        System.out.print("\nEnter the number of statistics: ");
        int n = sc.nextInt();
        System.out.print("\nEnter the id of the robot: ");
        int id = sc.nextInt();
        WebResource webResource = client
                .resource(restAddressStatistics + "get/avgts/" + n + "-" + id);
        ClientResponse response = webResource.type("application/json")
                .get(ClientResponse.class);
        try {
            JSONArray r = new JSONArray(response.getEntity(String.class));
            System.out.println( (r.length() > 0)? "Average pollution of last" + n + "measurement from robot " + id +
                    "is": "No statistics found from robot " + id + response.getEntity(String.class) + "\n");

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    // Main
    public static void main(String[] args){
        System.out.println("ADMIN CLIENT\n");
        int command = 0;
        boolean exit = false;
        while (!exit) {
            System.out.print(commandList);
            try{
                command = sc.nextInt();
                switch (command) {
                    case 1: getRobotList(); break;
                    case 2: getLastNStats(); break;
                    case 3: getAvgTS(); break;
                    case 4: exit = true; break;
                    default:
                        System.out.println("Not a valid command.");
                }
            } catch (Exception e){
                command = 0;
                System.out.println("Please enter a valid command.");
            }
        }
        sc.close();
        System.exit(0);
    }

}
