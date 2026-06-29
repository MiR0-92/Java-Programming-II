package FlightControl.logic;

import java.util.Collection;
import java.util.HashMap;
import FlightControl.domain.Flight;
import FlightControl.domain.Airplane;
import FlightControl.domain.Place;

public class FlightControl {
    private HashMap<String, Airplane> airplanes;
    private HashMap<String, Flight> flights;
    private HashMap<String, Place> places;

    public FlightControl() {
        this.airplanes = new HashMap<>();
        this.flights = new HashMap<>();
        this.places = new HashMap<>();
    }

    public void addAirplane(String id, int capacity) {
        Airplane plane = new Airplane(id, capacity);
        this.airplanes.put(id, plane);
    }

    public void addFlight(Airplane plane, String departureAirport, String targetAirport) {
        this.places.put(departureAirport, new Place(departureAirport));
        this.places.put(targetAirport, new Place(targetAirport));

        Flight flight = new Flight(plane, this.places.get(departureAirport), this.places.get(targetAirport));
        this.flights.put(flight.toString(), flight);
    }

    public Collection<Airplane> getAirplanes() {
        return this.airplanes.values();
    }

    public Collection<Flight> getFlights() {
        return this.flights.values();
    }

    public Airplane getAirplane(String id) {
        return this.airplanes.get(id);
    }

}
