package FlightControl.domain;
public class Flight {
    private Airplane plane;
    private Place departureAirport;
    private Place targetAirport;

    public Flight(Airplane plane, Place departureAirport, Place targetAirport){
        this.plane = plane;
        this.departureAirport = departureAirport;
        this.targetAirport = targetAirport;
    }

    public Airplane getAirplane(){
        return this.plane;
    }

    public Place getDepartureAirport(){
        return this.departureAirport;
    }

    public Place getTargetedAirport(){
        return this.targetAirport;
    }
    @Override
    public String toString(){
        return this.plane.toString() + " (" + this.departureAirport + "-" + this.targetAirport + ")";
    }
}
