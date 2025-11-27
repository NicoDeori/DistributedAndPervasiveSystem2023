package RESTServerSide.services;

import RESTServerSide.beans.Statistic;
import RESTServerSide.beans.Statistics;

import javax.ws.rs.*;
import javax.ws.rs.core.Response;


@Path("statistics")
public class StatisticsService {
    // Aggiunge una statistica
    // Probabilmente non necessaria
    @Path("add")
    @POST
    @Consumes({"application/json", "application/xml"})
    public Response addStatistic(Statistic statistic){
        Statistics.getInstance().add(statistic);
        return Response.ok().build();
    }

    // Richiede il calcolo della media di n misurazioni di un robot
    @Path("get/avgn/{n}-{id}")
    @GET
    @Produces({"application/json", "application/xml"})
    public Response getLastNStats(@PathParam("n") int n, @PathParam("id") int id) {
        double r = Statistics.getInstance().getAverageFromId(n, id);
        return Response.ok(r).build();
    }

    // Richiede il calcolo della media delle misurazioni tra due ts
    @Path("get/avgts/{t1}-{t2}")
    @GET
    @Produces({"application/json", "application/xml"})
    public Response getTSStats(@PathParam("t1") long t1, @PathParam("t2") long t2){
        double r = Statistics.getInstance().getAverageWithTS(t1, t2);
        return Response.ok(r).build();

    }
}
