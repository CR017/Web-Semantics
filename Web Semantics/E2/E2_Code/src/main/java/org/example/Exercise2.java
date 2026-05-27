package org.example;

import org.apache.jena.rdf.model.*;
import org.apache.jena.vocabulary.RDF;
import org.apache.jena.vocabulary.RDFS;
import org.apache.jena.vocabulary.XSD;

/**
 * Exercise 2 - Modelling an International Airline with RDF / RDF Schema
 *
 * This program models an airline that operates across 4 airports:
 * Berlin (BER), New York (JFK), Rome (FCO), and London (LHR).
 *
 * We model:
 * - Airports and their details
 * - Connections between airports
 * - Customers who book trips
 * - Trips made up of individual flights
 * - Seats booked for each flight
 */
public class Exercise2 {

    public static void main(String[] args) {

        // Create an empty RDF model - this is like an empty database
        // where we will store all our facts (triples)
        Model model = ModelFactory.createDefaultModel();

        // ============================================================
        // NAMESPACE
        // A namespace is just a base URI prefix we use to make sure
        // all our property and class names are globally unique.
        // Think of it like a package name in Java.
        // ============================================================
        String ns = "http://example.org/airline#";
        model.setNsPrefix("airline", ns);

        // ============================================================
        // CLASSES
        // Classes are like blueprints - they define the types of things
        // that exist in our model (similar to classes in Java).
        // ============================================================

        // An airport is a location where the airline operates
        Resource Airport = model.createResource(ns + "Airport");
        model.add(Airport, RDF.type, RDFS.Class);
        model.add(Airport, RDFS.comment, "An airport where the airline operates.");

        // A connection is a route between two airports (works in both directions)
        Resource Connection = model.createResource(ns + "Connection");
        model.add(Connection, RDF.type, RDFS.Class);
        model.add(Connection, RDFS.comment, "A flight route between two airports. One connection covers both directions.");

        // A trip is a full journey booked by a customer, made up of multiple flights
        Resource Trip = model.createResource(ns + "Trip");
        model.add(Trip, RDF.type, RDFS.Class);
        model.add(Trip, RDFS.comment, "A trip booked by a customer. It consists of multiple connected flights.");

        // A flight is a single leg within a trip (e.g. Berlin to Rome)
        Resource Flight = model.createResource(ns + "Flight");
        model.add(Flight, RDF.type, RDFS.Class);
        model.add(Flight, RDFS.comment, "A single flight leg within a trip (e.g. Berlin to Rome).");

        // A customer is the person who books a trip
        Resource Customer = model.createResource(ns + "Customer");
        model.add(Customer, RDF.type, RDFS.Class);
        model.add(Customer, RDFS.comment, "A customer who books a trip with the airline.");

        // A seat is what the customer books on each individual flight
        Resource Seat = model.createResource(ns + "Seat");
        model.add(Seat, RDF.type, RDFS.Class);
        model.add(Seat, RDFS.comment, "A seat booked by a customer for a specific flight. Can be economy or business class.");

        // ============================================================
        // PROPERTIES FOR AIRPORT
        // Properties describe what information we store about airports.
        // domain = which class this property belongs to
        // range  = what type of value it holds
        // ============================================================

        // The 3-letter IATA code that identifies the airport (e.g. BER, JFK)
        Property iataCode = model.createProperty(ns + "iataCode");
        model.add(iataCode, RDF.type, RDF.Property);
        model.add(iataCode, RDFS.domain, Airport);
        model.add(iataCode, RDFS.range, XSD.xstring);
        model.add(iataCode, RDFS.comment, "The 3-letter IATA code that uniquely identifies the airport (e.g. BER, JFK).");

        // The city the airport is located in
        Property locatedInCity = model.createProperty(ns + "locatedInCity");
        model.add(locatedInCity, RDF.type, RDF.Property);
        model.add(locatedInCity, RDFS.domain, Airport);
        model.add(locatedInCity, RDFS.range, XSD.xstring);
        model.add(locatedInCity, RDFS.comment, "The city where the airport is located.");

        // How many people work at this airport for the airline
        Property numberOfEmployees = model.createProperty(ns + "numberOfEmployees");
        model.add(numberOfEmployees, RDF.type, RDF.Property);
        model.add(numberOfEmployees, RDFS.domain, Airport);
        model.add(numberOfEmployees, RDFS.range, XSD.integer);
        model.add(numberOfEmployees, RDFS.comment, "The number of airline employees working at this airport.");

        // The name of the person managing this airport for the airline
        // We use a literal (plain text) since we don't need a separate resource for the manager
        Property manager = model.createProperty(ns + "manager");
        model.add(manager, RDF.type, RDF.Property);
        model.add(manager, RDFS.domain, Airport);
        model.add(manager, RDFS.range, XSD.xstring);
        model.add(manager, RDFS.comment, "The name of the manager in charge of airline operations at this airport.");

        // The year the airline first started flying to/from this airport
        Property operationStartYear = model.createProperty(ns + "operationStartYear");
        model.add(operationStartYear, RDF.type, RDF.Property);
        model.add(operationStartYear, RDFS.domain, Airport);
        model.add(operationStartYear, RDFS.range, XSD.gYear);
        model.add(operationStartYear, RDFS.comment, "The year the airline started operations at this airport.");

        // ============================================================
        // PROPERTIES FOR CONNECTION
        // A connection links two airports and describes the flight route.
        // ============================================================

        // Which airports are connected - this property is used twice per connection
        // (once for each airport at either end of the route)
        Property connectsAirport = model.createProperty(ns + "connectsAirport");
        model.add(connectsAirport, RDF.type, RDF.Property);
        model.add(connectsAirport, RDFS.domain, Connection);
        model.add(connectsAirport, RDFS.range, Airport);
        model.add(connectsAirport, RDFS.comment, "One of the two airports connected by this route. Used twice per connection.");

        // How long the flight takes in minutes
        Property flightDuration = model.createProperty(ns + "flightDuration");
        model.add(flightDuration, RDF.type, RDF.Property);
        model.add(flightDuration, RDFS.domain, Connection);
        model.add(flightDuration, RDFS.range, XSD.integer);
        model.add(flightDuration, RDFS.comment, "The duration of the flight in minutes.");

        // Which aircraft type is used on this route
        Property planeModel = model.createProperty(ns + "planeModel");
        model.add(planeModel, RDF.type, RDF.Property);
        model.add(planeModel, RDFS.domain, Connection);
        model.add(planeModel, RDFS.range, XSD.xstring);
        model.add(planeModel, RDFS.comment, "The aircraft model used on this connection (e.g. Boeing 747, Airbus A320).");

        // The maximum number of passengers the plane can carry
        Property maxPassengers = model.createProperty(ns + "maxPassengers");
        model.add(maxPassengers, RDF.type, RDF.Property);
        model.add(maxPassengers, RDFS.domain, Connection);
        model.add(maxPassengers, RDFS.range, XSD.integer);
        model.add(maxPassengers, RDFS.comment, "The maximum number of passengers this connection can carry.");

        // ============================================================
        // PROPERTIES FOR TRIP
        // A trip is the full journey a customer books, with a price,
        // booking time, and a list of flights.
        // ============================================================

        // Which customer booked this trip
        Property bookedBy = model.createProperty(ns + "bookedBy");
        model.add(bookedBy, RDF.type, RDF.Property);
        model.add(bookedBy, RDFS.domain, Trip);
        model.add(bookedBy, RDFS.range, Customer);
        model.add(bookedBy, RDFS.comment, "The customer who booked this trip.");

        // When the booking was made (not when the trip starts)
        Property bookingTimestamp = model.createProperty(ns + "bookingTimestamp");
        model.add(bookingTimestamp, RDF.type, RDF.Property);
        model.add(bookingTimestamp, RDFS.domain, Trip);
        model.add(bookingTimestamp, RDFS.range, XSD.dateTime);
        model.add(bookingTimestamp, RDFS.comment, "The date and time when the customer made the booking.");

        // The total cost of the trip
        Property price = model.createProperty(ns + "price");
        model.add(price, RDF.type, RDF.Property);
        model.add(price, RDFS.domain, Trip);
        model.add(price, RDFS.range, XSD.decimal);
        model.add(price, RDFS.comment, "The total price of the trip in euros.");

        // When the trip or flight begins
        // Note: no domain set here because both Trip and Flight use this property
        Property hasStartTime = model.createProperty(ns + "hasStartTime");
        model.add(hasStartTime, RDF.type, RDF.Property);
        model.add(hasStartTime, RDFS.range, XSD.dateTime);
        model.add(hasStartTime, RDFS.comment, "The start date and time. Used for both trips and individual flights.");

        // When the trip or flight ends
        // Note: no domain set here because both Trip and Flight use this property
        Property hasEndTime = model.createProperty(ns + "hasEndTime");
        model.add(hasEndTime, RDF.type, RDF.Property);
        model.add(hasEndTime, RDFS.range, XSD.dateTime);
        model.add(hasEndTime, RDFS.comment, "The end date and time. Used for both trips and individual flights.");

        // Links a trip to each of its individual flights
        Property includesFlight = model.createProperty(ns + "includesFlight");
        model.add(includesFlight, RDF.type, RDF.Property);
        model.add(includesFlight, RDFS.domain, Trip);
        model.add(includesFlight, RDFS.range, Flight);
        model.add(includesFlight, RDFS.comment, "Links a trip to one of its flights. A trip can include multiple flights.");

        // The order of the flight within the trip (1st, 2nd, 3rd...)
        // This tells us the sequence of flights since RDF has no ordering by default
        Property flightOrder = model.createProperty(ns + "flightOrder");
        model.add(flightOrder, RDF.type, RDF.Property);
        model.add(flightOrder, RDFS.domain, Flight);
        model.add(flightOrder, RDFS.range, XSD.integer);
        model.add(flightOrder, RDFS.comment, "The position of this flight in the trip sequence (1 = first flight, 2 = second, etc.).");

        // ============================================================
        // PROPERTIES FOR FLIGHT
        // A flight uses a connection and has a seat assigned to it.
        // ============================================================

        // Which connection (route) this flight operates on
        Property usesConnection = model.createProperty(ns + "usesConnection");
        model.add(usesConnection, RDF.type, RDF.Property);
        model.add(usesConnection, RDFS.domain, Flight);
        model.add(usesConnection, RDFS.range, Connection);
        model.add(usesConnection, RDFS.comment, "The route/connection this flight operates on.");

        // The seat the customer is assigned for this flight
        Property hasSeat = model.createProperty(ns + "hasSeat");
        model.add(hasSeat, RDF.type, RDF.Property);
        model.add(hasSeat, RDFS.domain, Flight);
        model.add(hasSeat, RDFS.range, Seat);
        model.add(hasSeat, RDFS.comment, "The seat assigned to the customer for this flight.");

        // ============================================================
        // PROPERTIES FOR SEAT
        // ============================================================

        // The actual seat number (e.g. 12A, 5B)
        Property seatNumber = model.createProperty(ns + "seatNumber");
        model.add(seatNumber, RDF.type, RDF.Property);
        model.add(seatNumber, RDFS.domain, Seat);
        model.add(seatNumber, RDFS.range, XSD.xstring);
        model.add(seatNumber, RDFS.comment, "The seat number on the plane (e.g. 12A, 5B).");

        // Whether the seat is economy or business class
        Property seatClass = model.createProperty(ns + "seatClass");
        model.add(seatClass, RDF.type, RDF.Property);
        model.add(seatClass, RDFS.domain, Seat);
        model.add(seatClass, RDFS.range, XSD.xstring);
        model.add(seatClass, RDFS.comment, "The class of the seat: either 'economy' or 'business'.");

        // ============================================================
        // PROPERTIES FOR CUSTOMER
        // ============================================================

        // The full name of the customer
        Property customerName = model.createProperty(ns + "customerName");
        model.add(customerName, RDF.type, RDF.Property);
        model.add(customerName, RDFS.domain, Customer);
        model.add(customerName, RDFS.range, XSD.xstring);
        model.add(customerName, RDFS.comment, "The full name of the customer.");

        // The customer's passport number (used to identify them internationally)
        Property passportNumber = model.createProperty(ns + "passportNumber");
        model.add(passportNumber, RDF.type, RDF.Property);
        model.add(passportNumber, RDFS.domain, Customer);
        model.add(passportNumber, RDFS.range, XSD.xstring);
        model.add(passportNumber, RDFS.comment, "The passport number of the customer for identification.");

        // ============================================================
        // AIRPORTS
        // Now we create the actual airport instances with real data.
        // Each airport gets an IATA code, city, employee count,
        // manager name, and the year operations started.
        // ============================================================

        Resource berlin = model.createResource(ns + "BER");
        model.add(berlin, RDF.type, Airport);
        model.add(berlin, iataCode, "BER");
        model.add(berlin, locatedInCity, "Berlin");
        model.add(berlin, numberOfEmployees, model.createTypedLiteral(1200));
        model.add(berlin, manager, "Anna Müller");
        model.add(berlin, operationStartYear, model.createTypedLiteral("2020", XSD.gYear.getURI()));

        Resource newYork = model.createResource(ns + "JFK");
        model.add(newYork, RDF.type, Airport);
        model.add(newYork, iataCode, "JFK");
        model.add(newYork, locatedInCity, "New York");
        model.add(newYork, numberOfEmployees, model.createTypedLiteral(3500));
        model.add(newYork, manager, "John Smith");
        model.add(newYork, operationStartYear, model.createTypedLiteral("2015", XSD.gYear.getURI()));

        Resource rome = model.createResource(ns + "FCO");
        model.add(rome, RDF.type, Airport);
        model.add(rome, iataCode, "FCO");
        model.add(rome, locatedInCity, "Rome");
        model.add(rome, numberOfEmployees, model.createTypedLiteral(900));
        model.add(rome, manager, "Marco Rossi");
        model.add(rome, operationStartYear, model.createTypedLiteral("2018", XSD.gYear.getURI()));

        Resource london = model.createResource(ns + "LHR");
        model.add(london, RDF.type, Airport);
        model.add(london, iataCode, "LHR");
        model.add(london, locatedInCity, "London");
        model.add(london, numberOfEmployees, model.createTypedLiteral(4000));
        model.add(london, manager, "James Brown");
        model.add(london, operationStartYear, model.createTypedLiteral("2010", XSD.gYear.getURI()));

        // ============================================================
        // CONNECTIONS
        // We create one connection per pair of airports.
        // Since the assignment says one connection covers both directions,
        // we use connectsAirport twice (once per airport on the route).
        // There are 6 connections total for 4 airports (all combinations).
        // ============================================================

        // Berlin <-> New York (long haul, ~8.5 hours)
        Resource connBerlinNewYork = model.createResource(ns + "conn_BER_JFK");
        model.add(connBerlinNewYork, RDF.type, Connection);
        model.add(connBerlinNewYork, connectsAirport, berlin);
        model.add(connBerlinNewYork, connectsAirport, newYork);
        model.add(connBerlinNewYork, flightDuration, model.createTypedLiteral(510));
        model.add(connBerlinNewYork, planeModel, "Boeing 747");
        model.add(connBerlinNewYork, maxPassengers, model.createTypedLiteral(400));

        // Berlin <-> Rome (~2.5 hours)
        Resource connBerlinRome = model.createResource(ns + "conn_BER_FCO");
        model.add(connBerlinRome, RDF.type, Connection);
        model.add(connBerlinRome, connectsAirport, berlin);
        model.add(connBerlinRome, connectsAirport, rome);
        model.add(connBerlinRome, flightDuration, model.createTypedLiteral(150));
        model.add(connBerlinRome, planeModel, "Airbus A320");
        model.add(connBerlinRome, maxPassengers, model.createTypedLiteral(180));

        // Berlin <-> London (~2 hours)
        Resource connBerlinLondon = model.createResource(ns + "conn_BER_LHR");
        model.add(connBerlinLondon, RDF.type, Connection);
        model.add(connBerlinLondon, connectsAirport, berlin);
        model.add(connBerlinLondon, connectsAirport, london);
        model.add(connBerlinLondon, flightDuration, model.createTypedLiteral(120));
        model.add(connBerlinLondon, planeModel, "Airbus A319");
        model.add(connBerlinLondon, maxPassengers, model.createTypedLiteral(150));

        // New York <-> Rome (long haul, ~9 hours)
        Resource connNewYorkRome = model.createResource(ns + "conn_JFK_FCO");
        model.add(connNewYorkRome, RDF.type, Connection);
        model.add(connNewYorkRome, connectsAirport, newYork);
        model.add(connNewYorkRome, connectsAirport, rome);
        model.add(connNewYorkRome, flightDuration, model.createTypedLiteral(540));
        model.add(connNewYorkRome, planeModel, "Boeing 777");
        model.add(connNewYorkRome, maxPassengers, model.createTypedLiteral(350));

        // New York <-> London (~7 hours)
        Resource connNewYorkLondon = model.createResource(ns + "conn_JFK_LHR");
        model.add(connNewYorkLondon, RDF.type, Connection);
        model.add(connNewYorkLondon, connectsAirport, newYork);
        model.add(connNewYorkLondon, connectsAirport, london);
        model.add(connNewYorkLondon, flightDuration, model.createTypedLiteral(420));
        model.add(connNewYorkLondon, planeModel, "Boeing 787");
        model.add(connNewYorkLondon, maxPassengers, model.createTypedLiteral(300));

        // Rome <-> London (~2.5 hours)
        Resource connRomeLondon = model.createResource(ns + "conn_FCO_LHR");
        model.add(connRomeLondon, RDF.type, Connection);
        model.add(connRomeLondon, connectsAirport, rome);
        model.add(connRomeLondon, connectsAirport, london);
        model.add(connRomeLondon, flightDuration, model.createTypedLiteral(145));
        model.add(connRomeLondon, planeModel, "Airbus A321");
        model.add(connRomeLondon, maxPassengers, model.createTypedLiteral(200));

        // ============================================================
        // CUSTOMERS
        // Three customers who each book a trip.
        // ============================================================

        Resource customer1 = model.createResource(ns + "customer_1");
        model.add(customer1, RDF.type, Customer);
        model.add(customer1, customerName, "Alice Johnson");
        model.add(customer1, passportNumber, "A12345678");

        Resource customer2 = model.createResource(ns + "customer_2");
        model.add(customer2, RDF.type, Customer);
        model.add(customer2, customerName, "Bob Weber");
        model.add(customer2, passportNumber, "B98765432");

        Resource customer3 = model.createResource(ns + "customer_3");
        model.add(customer3, RDF.type, Customer);
        model.add(customer3, customerName, "Clara Bianchi");
        model.add(customer3, passportNumber, "C11223344");

        // ============================================================
        // TRIP 1 - Alice Johnson
        // Route: Rome -> Berlin -> London -> New York
        // Trip starts 01.05.2025 at 0:00 (as required by the assignment)
        // ============================================================

        Resource trip1 = model.createResource(ns + "trip_1");
        model.add(trip1, RDF.type, Trip);
        model.add(trip1, bookedBy, customer1);
        model.add(trip1, bookingTimestamp, model.createTypedLiteral("2025-04-01T10:00:00", XSD.dateTime.getURI()));
        model.add(trip1, price, model.createTypedLiteral("1250.00", XSD.decimal.getURI()));
        model.add(trip1, hasStartTime, model.createTypedLiteral("2025-05-01T00:00:00", XSD.dateTime.getURI()));
        model.add(trip1, hasEndTime, model.createTypedLiteral("2025-05-02T06:00:00", XSD.dateTime.getURI()));

        // Flight 1: Rome -> Berlin (uses the BER-FCO connection)
        Resource t1f1 = model.createResource(ns + "trip1_flight1");
        model.add(t1f1, RDF.type, Flight);
        model.add(t1f1, usesConnection, connBerlinRome);
        model.add(t1f1, flightOrder, model.createTypedLiteral(1));
        model.add(t1f1, hasStartTime, model.createTypedLiteral("2025-05-01T00:00:00", XSD.dateTime.getURI()));
        model.add(t1f1, hasEndTime, model.createTypedLiteral("2025-05-01T02:30:00", XSD.dateTime.getURI()));
        Resource seat_t1f1 = model.createResource(ns + "seat_trip1_flight1");
        model.add(seat_t1f1, RDF.type, Seat);
        model.add(seat_t1f1, seatNumber, "12A");
        model.add(seat_t1f1, seatClass, "economy");
        model.add(t1f1, hasSeat, seat_t1f1);
        model.add(trip1, includesFlight, t1f1);

        // Flight 2: Berlin -> London (uses the BER-LHR connection)
        Resource t1f2 = model.createResource(ns + "trip1_flight2");
        model.add(t1f2, RDF.type, Flight);
        model.add(t1f2, usesConnection, connBerlinLondon);
        model.add(t1f2, flightOrder, model.createTypedLiteral(2));
        model.add(t1f2, hasStartTime, model.createTypedLiteral("2025-05-01T06:00:00", XSD.dateTime.getURI()));
        model.add(t1f2, hasEndTime, model.createTypedLiteral("2025-05-01T08:00:00", XSD.dateTime.getURI()));
        Resource seat_t1f2 = model.createResource(ns + "seat_trip1_flight2");
        model.add(seat_t1f2, RDF.type, Seat);
        model.add(seat_t1f2, seatNumber, "5B");
        model.add(seat_t1f2, seatClass, "business");
        model.add(t1f2, hasSeat, seat_t1f2);
        model.add(trip1, includesFlight, t1f2);

        // Flight 3: London -> New York (uses the JFK-LHR connection)
        Resource t1f3 = model.createResource(ns + "trip1_flight3");
        model.add(t1f3, RDF.type, Flight);
        model.add(t1f3, usesConnection, connNewYorkLondon);
        model.add(t1f3, flightOrder, model.createTypedLiteral(3));
        model.add(t1f3, hasStartTime, model.createTypedLiteral("2025-05-01T12:00:00", XSD.dateTime.getURI()));
        model.add(t1f3, hasEndTime, model.createTypedLiteral("2025-05-01T19:00:00", XSD.dateTime.getURI()));
        Resource seat_t1f3 = model.createResource(ns + "seat_trip1_flight3");
        model.add(seat_t1f3, RDF.type, Seat);
        model.add(seat_t1f3, seatNumber, "20C");
        model.add(seat_t1f3, seatClass, "economy");
        model.add(t1f3, hasSeat, seat_t1f3);
        model.add(trip1, includesFlight, t1f3);

        // Flight 4: New York -> Berlin (uses the BER-JFK connection)
        Resource t1f4 = model.createResource(ns + "trip1_flight4");
        model.add(t1f4, RDF.type, Flight);
        model.add(t1f4, usesConnection, connBerlinNewYork);
        model.add(t1f4, flightOrder, model.createTypedLiteral(4));
        model.add(t1f4, hasStartTime, model.createTypedLiteral("2025-05-02T00:00:00", XSD.dateTime.getURI()));
        model.add(t1f4, hasEndTime, model.createTypedLiteral("2025-05-02T08:30:00", XSD.dateTime.getURI()));
        Resource seat_t1f4 = model.createResource(ns + "seat_trip1_flight4");
        model.add(seat_t1f4, RDF.type, Seat);
        model.add(seat_t1f4, seatNumber, "1A");
        model.add(seat_t1f4, seatClass, "business");
        model.add(t1f4, hasSeat, seat_t1f4);
        model.add(trip1, includesFlight, t1f4);

        // ============================================================
        // TRIP 2 - Bob Weber
        // Route: New York -> Berlin -> Rome -> London
        // Trip starts 01.05.2025 at 0:00 (as required by the assignment)
        // ============================================================

        Resource trip2 = model.createResource(ns + "trip_2");
        model.add(trip2, RDF.type, Trip);
        model.add(trip2, bookedBy, customer2);
        model.add(trip2, bookingTimestamp, model.createTypedLiteral("2025-04-10T14:00:00", XSD.dateTime.getURI()));
        model.add(trip2, price, model.createTypedLiteral("980.00", XSD.decimal.getURI()));
        model.add(trip2, hasStartTime, model.createTypedLiteral("2025-05-01T00:00:00", XSD.dateTime.getURI()));
        model.add(trip2, hasEndTime, model.createTypedLiteral("2025-05-01T22:00:00", XSD.dateTime.getURI()));

        // Flight 1: New York -> Berlin
        Resource t2f1 = model.createResource(ns + "trip2_flight1");
        model.add(t2f1, RDF.type, Flight);
        model.add(t2f1, usesConnection, connBerlinNewYork);
        model.add(t2f1, flightOrder, model.createTypedLiteral(1));
        model.add(t2f1, hasStartTime, model.createTypedLiteral("2025-05-01T00:00:00", XSD.dateTime.getURI()));
        model.add(t2f1, hasEndTime, model.createTypedLiteral("2025-05-01T08:30:00", XSD.dateTime.getURI()));
        Resource seat_t2f1 = model.createResource(ns + "seat_trip2_flight1");
        model.add(seat_t2f1, RDF.type, Seat);
        model.add(seat_t2f1, seatNumber, "15D");
        model.add(seat_t2f1, seatClass, "economy");
        model.add(t2f1, hasSeat, seat_t2f1);
        model.add(trip2, includesFlight, t2f1);

        // Flight 2: Berlin -> Rome
        Resource t2f2 = model.createResource(ns + "trip2_flight2");
        model.add(t2f2, RDF.type, Flight);
        model.add(t2f2, usesConnection, connBerlinRome);
        model.add(t2f2, flightOrder, model.createTypedLiteral(2));
        model.add(t2f2, hasStartTime, model.createTypedLiteral("2025-05-01T11:00:00", XSD.dateTime.getURI()));
        model.add(t2f2, hasEndTime, model.createTypedLiteral("2025-05-01T13:30:00", XSD.dateTime.getURI()));
        Resource seat_t2f2 = model.createResource(ns + "seat_trip2_flight2");
        model.add(seat_t2f2, RDF.type, Seat);
        model.add(seat_t2f2, seatNumber, "8C");
        model.add(seat_t2f2, seatClass, "business");
        model.add(t2f2, hasSeat, seat_t2f2);
        model.add(trip2, includesFlight, t2f2);

        // Flight 3: Rome -> London
        Resource t2f3 = model.createResource(ns + "trip2_flight3");
        model.add(t2f3, RDF.type, Flight);
        model.add(t2f3, usesConnection, connRomeLondon);
        model.add(t2f3, flightOrder, model.createTypedLiteral(3));
        model.add(t2f3, hasStartTime, model.createTypedLiteral("2025-05-01T16:00:00", XSD.dateTime.getURI()));
        model.add(t2f3, hasEndTime, model.createTypedLiteral("2025-05-01T18:25:00", XSD.dateTime.getURI()));
        Resource seat_t2f3 = model.createResource(ns + "seat_trip2_flight3");
        model.add(seat_t2f3, RDF.type, Seat);
        model.add(seat_t2f3, seatNumber, "22F");
        model.add(seat_t2f3, seatClass, "economy");
        model.add(t2f3, hasSeat, seat_t2f3);
        model.add(trip2, includesFlight, t2f3);

        // Flight 4: London -> New York
        Resource t2f4 = model.createResource(ns + "trip2_flight4");
        model.add(t2f4, RDF.type, Flight);
        model.add(t2f4, usesConnection, connNewYorkLondon);
        model.add(t2f4, flightOrder, model.createTypedLiteral(4));
        model.add(t2f4, hasStartTime, model.createTypedLiteral("2025-05-01T20:00:00", XSD.dateTime.getURI()));
        model.add(t2f4, hasEndTime, model.createTypedLiteral("2025-05-02T03:00:00", XSD.dateTime.getURI()));
        Resource seat_t2f4 = model.createResource(ns + "seat_trip2_flight4");
        model.add(seat_t2f4, RDF.type, Seat);
        model.add(seat_t2f4, seatNumber, "3B");
        model.add(seat_t2f4, seatClass, "business");
        model.add(t2f4, hasSeat, seat_t2f4);
        model.add(trip2, includesFlight, t2f4);

        // ============================================================
        // TRIP 3 - Clara Bianchi
        // Route: Berlin -> Rome -> London -> New York -> Berlin
        // Trip starts 01.05.2025 at 0:00 (as required by the assignment)
        // ============================================================

        Resource trip3 = model.createResource(ns + "trip_3");
        model.add(trip3, RDF.type, Trip);
        model.add(trip3, bookedBy, customer3);
        model.add(trip3, bookingTimestamp, model.createTypedLiteral("2025-04-15T09:00:00", XSD.dateTime.getURI()));
        model.add(trip3, price, model.createTypedLiteral("1750.00", XSD.decimal.getURI()));
        model.add(trip3, hasStartTime, model.createTypedLiteral("2025-05-01T00:00:00", XSD.dateTime.getURI()));
        model.add(trip3, hasEndTime, model.createTypedLiteral("2025-05-02T10:00:00", XSD.dateTime.getURI()));

        // Flight 1: Berlin -> Rome
        Resource t3f1 = model.createResource(ns + "trip3_flight1");
        model.add(t3f1, RDF.type, Flight);
        model.add(t3f1, usesConnection, connBerlinRome);
        model.add(t3f1, flightOrder, model.createTypedLiteral(1));
        model.add(t3f1, hasStartTime, model.createTypedLiteral("2025-05-01T00:00:00", XSD.dateTime.getURI()));
        model.add(t3f1, hasEndTime, model.createTypedLiteral("2025-05-01T02:30:00", XSD.dateTime.getURI()));
        Resource seat_t3f1 = model.createResource(ns + "seat_trip3_flight1");
        model.add(seat_t3f1, RDF.type, Seat);
        model.add(seat_t3f1, seatNumber, "10A");
        model.add(seat_t3f1, seatClass, "economy");
        model.add(t3f1, hasSeat, seat_t3f1);
        model.add(trip3, includesFlight, t3f1);

        // Flight 2: Rome -> London
        Resource t3f2 = model.createResource(ns + "trip3_flight2");
        model.add(t3f2, RDF.type, Flight);
        model.add(t3f2, usesConnection, connRomeLondon);
        model.add(t3f2, flightOrder, model.createTypedLiteral(2));
        model.add(t3f2, hasStartTime, model.createTypedLiteral("2025-05-01T05:00:00", XSD.dateTime.getURI()));
        model.add(t3f2, hasEndTime, model.createTypedLiteral("2025-05-01T07:25:00", XSD.dateTime.getURI()));
        Resource seat_t3f2 = model.createResource(ns + "seat_trip3_flight2");
        model.add(seat_t3f2, RDF.type, Seat);
        model.add(seat_t3f2, seatNumber, "18B");
        model.add(seat_t3f2, seatClass, "economy");
        model.add(t3f2, hasSeat, seat_t3f2);
        model.add(trip3, includesFlight, t3f2);

        // Flight 3: London -> New York
        Resource t3f3 = model.createResource(ns + "trip3_flight3");
        model.add(t3f3, RDF.type, Flight);
        model.add(t3f3, usesConnection, connNewYorkLondon);
        model.add(t3f3, flightOrder, model.createTypedLiteral(3));
        model.add(t3f3, hasStartTime, model.createTypedLiteral("2025-05-01T10:00:00", XSD.dateTime.getURI()));
        model.add(t3f3, hasEndTime, model.createTypedLiteral("2025-05-01T17:00:00", XSD.dateTime.getURI()));
        Resource seat_t3f3 = model.createResource(ns + "seat_trip3_flight3");
        model.add(seat_t3f3, RDF.type, Seat);
        model.add(seat_t3f3, seatNumber, "7D");
        model.add(seat_t3f3, seatClass, "business");
        model.add(t3f3, hasSeat, seat_t3f3);
        model.add(trip3, includesFlight, t3f3);

        // Flight 4: New York -> Berlin
        Resource t3f4 = model.createResource(ns + "trip3_flight4");
        model.add(t3f4, RDF.type, Flight);
        model.add(t3f4, usesConnection, connBerlinNewYork);
        model.add(t3f4, flightOrder, model.createTypedLiteral(4));
        model.add(t3f4, hasStartTime, model.createTypedLiteral("2025-05-02T01:30:00", XSD.dateTime.getURI()));
        model.add(t3f4, hasEndTime, model.createTypedLiteral("2025-05-02T10:00:00", XSD.dateTime.getURI()));
        Resource seat_t3f4 = model.createResource(ns + "seat_trip3_flight4");
        model.add(seat_t3f4, RDF.type, Seat);
        model.add(seat_t3f4, seatNumber, "2C");
        model.add(seat_t3f4, seatClass, "business");
        model.add(t3f4, hasSeat, seat_t3f4);
        model.add(trip3, includesFlight, t3f4);

        // ============================================================
        // OUTPUT
        // Printing the model in two formats:
        // 1. Turtle  - human-readable, good for checking the data
        // 2. RDF/XML - needed for the W3C Validator to generate the graph
        // ============================================================

        System.out.println("=== TURTLE ===");
        model.write(System.out, "TURTLE");

        System.out.println("\n=== RDF/XML ===");
        model.write(System.out, "RDF/XML");
    }
}