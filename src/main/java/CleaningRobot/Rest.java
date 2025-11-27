package CleaningRobot;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

public class Rest {
    CleaningRobot cleaningRobot;

    public static String restAddressRobots = "http://localhost:1337/cleaningrobots/";

    public Rest(CleaningRobot cleaningRobot) {
        this.cleaningRobot = cleaningRobot;
    }

    public boolean initialize() {
        System.out.println("Initialization: ");
        try {
            Client client = Client.create();
            String url = restAddressRobots + "add";
            WebResource webResource = client.resource(url);

            String info = getInizializationInfo();

            ClientResponse response = webResource.type("application/json").post(ClientResponse.class, info);

            int status = response.getStatus();
            System.out.println(response);

            if (status == 200) {
                // Nessun conflitto
                if (setUpInitializeResponse(response.getEntity(String.class))) {
                    System.out.println("\t- Robot " + cleaningRobot.getId() + " initialization completed");
                    return true;
                }
            } else if (status == 409) {
                // Conflitto
                System.out.println("\t- The given ID " + cleaningRobot.getId() + " is already in the system, retry.");
            } else {
                // Non gesttita
                System.out.println("\t- Unhandled case: response.getStatus() = " + status);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    // Gestisce messaggo do inizializzazione e aggiorna la robot list
    private boolean setUpInitializeResponse(String response) {

        JSONObject input = null;
        try {
            input = new JSONObject(response);
            // Set up coordinates
            JSONArray coordinates = input.getJSONArray("coordinates");
            for (int i = 0; i < 2; i++)
                cleaningRobot.coordinates[i] = coordinates.getInt(i);

        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }

        // Robot list

        try {
            JSONArray list = input.getJSONArray("cleaningRobotList");
            for (int i = 0; i < list.length(); i++) {
                JSONObject current = list.getJSONObject(i);
                int id = current.getInt("id");
                String ip = current.getString("ip");
                int port = current.getInt("port");
                if (id != cleaningRobot.getId()) {
                    CleaningRobot r = new CleaningRobot(id, ip, port);
                    cleaningRobot.getRobotList().add(r);
                }
            }
        } catch (JSONException e) {
            return false;
        }

        return true;
    }

    public void quit() {
        System.out.println("Quitting Robot " + cleaningRobot.getId());
        try {
            Client client = Client.create();
            // Chiama remove/id
            WebResource webResource = client
                    .resource(restAddressRobots + "remove/" + cleaningRobot.getId());
            ClientResponse response = webResource.type("application/json")
                    .delete(ClientResponse.class);
            int status = response.getStatus();
            if (status == 200) {
                // Id trovato
                System.out.println("Robot " + cleaningRobot.getId() + " removed");
            } else if (status == 404) {
                // Conflitto
                System.out.println("Robot " + cleaningRobot.getId() + " was not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String getInizializationInfo() throws JSONException {
        JSONObject info = new JSONObject();
        info.put("id", cleaningRobot.getId());
        info.put("ip", cleaningRobot.getIp());
        info.put("port", cleaningRobot.getPort());
        System.out.println(info);
        return info.toString();
    }
}
