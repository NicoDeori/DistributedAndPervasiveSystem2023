package RESTServerSide.services;

import RESTServerSide.beans.Robot;
import RESTServerSide.beans.RobotData;
import RESTServerSide.beans.Robots;

import javax.ws.rs.*;
import javax.ws.rs.core.Response;


@Path("cleaningrobots")
public class RobotServices {

    // Restituisce la lista dei robot
    @GET
    @Produces({"application/json", "application/xml"})
    public Response getRobotsList(){
        return Response.ok(Robots.getInstance().getRobotlist()).build();
    }


    // Inserimento nuovo CleaningRobot
    @Path("add")
    @POST
    @Consumes({"application/json", "application/xml"})
    @Produces({"application/json", "application/xml"})
    public Response addCleaningRobot(Robot robot){
        System.out.println("AAA");
        RobotData infoRobot = Robots.getInstance().add(robot);
        if(infoRobot != null)
            return Response.ok(infoRobot).build();
        else
            return Response.status(Response.Status.CONFLICT).build();
    }


    // Rimozione di un CleaningRobot
    @Path("remove/{id}")
    @DELETE
    @Produces({"application/json", "application/xml"})
    public Response deleteCleaningRobotById(@PathParam("id") int id){
        Robot r = Robots.getInstance().removeRobot(id);
        if(r!=null)
            return Response.ok(r).build();
        else
            return Response.status(Response.Status.NOT_FOUND).build();
    }


}
