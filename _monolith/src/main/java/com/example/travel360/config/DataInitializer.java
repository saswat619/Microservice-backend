package com.example.travel360.config;

import com.example.travel360.entity.Inventory;
import com.example.travel360.entity.Partner;
import com.example.travel360.entity.User;
import com.example.travel360.repository.InventoryRepository;
import com.example.travel360.repository.PartnerRepository;
import com.example.travel360.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Profile("!test")
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepo;
    @Autowired private PartnerRepository partnerRepo;
    @Autowired private InventoryRepository inventoryRepo;
    @Autowired private PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) return;

        seedUsers();
        seedPartners();
        seedInventories();
        System.out.println(">>> Demo data seeded successfully <<<");
    }

    private void seedUsers() {
        String hash = encoder.encode("demo123");
        userRepo.saveAll(List.of(
            new User(null, "Demo Traveler",   User.Role.TRAVELER,           "traveler@demo.com",   "9000000001", hash),
            new User(null, "Demo Agent",      User.Role.TRAVEL_AGENT,       "agent@demo.com",      "9000000002", hash),
            new User(null, "Demo Corporate",  User.Role.CORPORATE_MANAGER,  "corporate@demo.com",  "9000000003", hash),
            new User(null, "Demo Finance",    User.Role.FINANCE_OFFICER,    "finance@demo.com",    "9000000004", hash),
            new User(null, "Demo Compliance", User.Role.COMPLIANCE_OFFICER, "compliance@demo.com", "9000000005", hash),
            new User(null, "Demo Admin",      User.Role.ADMIN,              "admin@demo.com",      "9000000006", hash)
        ));
    }

    private void seedPartners() {
        partnerRepo.saveAll(List.of(
            mkPartner("IndiGo",        Partner.Type.AIRLINE,   Partner.Status.ACTIVE),
            mkPartner("Air India",     Partner.Type.AIRLINE,   Partner.Status.ACTIVE),
            mkPartner("SpiceJet",      Partner.Type.AIRLINE,   Partner.Status.ACTIVE),
            mkPartner("Vistara",       Partner.Type.AIRLINE,   Partner.Status.ACTIVE),
            mkPartner("Akasa Air",     Partner.Type.AIRLINE,   Partner.Status.ACTIVE),
            mkPartner("Taj Hotels",    Partner.Type.HOTEL,     Partner.Status.ACTIVE),
            mkPartner("Marriott",      Partner.Type.HOTEL,     Partner.Status.ACTIVE),
            mkPartner("Leela Palaces", Partner.Type.HOTEL,     Partner.Status.ACTIVE),
            mkPartner("Oberoi Group",  Partner.Type.HOTEL,     Partner.Status.ACTIVE),
            mkPartner("ITC Hotels",    Partner.Type.HOTEL,     Partner.Status.ACTIVE),
            mkPartner("Ola",           Partner.Type.TRANSPORT, Partner.Status.ACTIVE),
            mkPartner("Uber",          Partner.Type.TRANSPORT, Partner.Status.ACTIVE),
            mkPartner("Meru Cabs",     Partner.Type.TRANSPORT, Partner.Status.ACTIVE)
        ));
    }

    private Partner mkPartner(String name, Partner.Type type, Partner.Status status) {
        Partner p = new Partner();
        p.setName(name);
        p.setType(type);
        p.setStatus(status);
        return p;
    }

    private void seedInventories() {
        Map<String, Partner> byName = partnerRepo.findAll().stream()
            .collect(Collectors.toMap(Partner::getName, p -> p));

        // ── FLIGHTS: 4 routes × 5 airlines = 20 flights ──
        // BOM → DEL
        addFlight(byName.get("IndiGo"),    "IndiGo 6E2341 Mumbai → Delhi",     4499, "BOM","Mumbai","DEL","Delhi","06:30","08:45","6E2341",135);
        addFlight(byName.get("Air India"), "Air India AI805 Mumbai → Delhi",    5299, "BOM","Mumbai","DEL","Delhi","08:15","10:30","AI805",135);
        addFlight(byName.get("Vistara"),   "Vistara UK945 Mumbai → Delhi",      6199, "BOM","Mumbai","DEL","Delhi","14:20","16:35","UK945",135);
        addFlight(byName.get("SpiceJet"),  "SpiceJet SG8169 Mumbai → Delhi",    3899, "BOM","Mumbai","DEL","Delhi","10:45","13:00","SG8169",135);
        addFlight(byName.get("Akasa Air"), "Akasa QP1301 Mumbai → Delhi",       3599, "BOM","Mumbai","DEL","Delhi","16:55","19:10","QP1301",135);

        // DEL → BOM
        addFlight(byName.get("IndiGo"),    "IndiGo 6E2342 Delhi → Mumbai",      4299, "DEL","Delhi","BOM","Mumbai","07:00","09:15","6E2342",135);
        addFlight(byName.get("Air India"), "Air India AI806 Delhi → Mumbai",     5099, "DEL","Delhi","BOM","Mumbai","09:30","11:45","AI806",135);
        addFlight(byName.get("Vistara"),   "Vistara UK946 Delhi → Mumbai",       5899, "DEL","Delhi","BOM","Mumbai","15:00","17:15","UK946",135);
        addFlight(byName.get("SpiceJet"),  "SpiceJet SG8170 Delhi → Mumbai",     3699, "DEL","Delhi","BOM","Mumbai","11:30","13:45","SG8170",135);
        addFlight(byName.get("Akasa Air"), "Akasa QP1302 Delhi → Mumbai",        3499, "DEL","Delhi","BOM","Mumbai","18:00","20:15","QP1302",135);

        // BOM → BLR
        addFlight(byName.get("IndiGo"),    "IndiGo 6E5103 Mumbai → Bangalore",   3799, "BOM","Mumbai","BLR","Bangalore","05:45","07:30","6E5103",105);
        addFlight(byName.get("Air India"), "Air India AI501 Mumbai → Bangalore",  4599, "BOM","Mumbai","BLR","Bangalore","08:00","09:45","AI501",105);
        addFlight(byName.get("Vistara"),   "Vistara UK851 Mumbai → Bangalore",    5499, "BOM","Mumbai","BLR","Bangalore","12:30","14:15","UK851",105);
        addFlight(byName.get("SpiceJet"),  "SpiceJet SG401 Mumbai → Bangalore",   2999, "BOM","Mumbai","BLR","Bangalore","17:00","18:45","SG401",105);
        addFlight(byName.get("Akasa Air"), "Akasa QP1501 Mumbai → Bangalore",     2799, "BOM","Mumbai","BLR","Bangalore","20:15","22:00","QP1501",105);

        // BLR → BOM
        addFlight(byName.get("IndiGo"),    "IndiGo 6E5104 Bangalore → Mumbai",   3899, "BLR","Bangalore","BOM","Mumbai","06:00","07:45","6E5104",105);
        addFlight(byName.get("Air India"), "Air India AI502 Bangalore → Mumbai",  4699, "BLR","Bangalore","BOM","Mumbai","09:15","11:00","AI502",105);
        addFlight(byName.get("Vistara"),   "Vistara UK852 Bangalore → Mumbai",    5599, "BLR","Bangalore","BOM","Mumbai","13:45","15:30","UK852",105);
        addFlight(byName.get("SpiceJet"),  "SpiceJet SG402 Bangalore → Mumbai",   3099, "BLR","Bangalore","BOM","Mumbai","16:30","18:15","SG402",105);
        addFlight(byName.get("Akasa Air"), "Akasa QP1502 Bangalore → Mumbai",     2899, "BLR","Bangalore","BOM","Mumbai","21:00","22:45","QP1502",105);

        // ── HOTELS: 15 across 5 cities ──
        addHotel(byName.get("Taj Hotels"),    "Taj Lands End Mumbai - Deluxe Room",        8500, "Mumbai","Bandra West",5, List.of("wifi","pool","breakfast","gym","spa"));
        addHotel(byName.get("Marriott"),      "Mumbai Marriott Juhu - Superior Room",      6800, "Mumbai","Juhu",5, List.of("wifi","pool","breakfast","gym"));
        addHotel(byName.get("Oberoi Group"),  "The Oberoi Mumbai - Premier Ocean View",   12000, "Mumbai","Nariman Point",5, List.of("wifi","pool","breakfast","gym","spa","lounge"));
        addHotel(byName.get("Marriott"),      "Marriott New Delhi Aerocity",               7200, "Delhi","Aerocity",5, List.of("wifi","pool","breakfast","gym"));
        addHotel(byName.get("Taj Hotels"),    "Taj Palace New Delhi - Luxury Room",        9500, "Delhi","Diplomatic Enclave",5, List.of("wifi","pool","breakfast","gym","spa","lounge"));
        addHotel(byName.get("ITC Hotels"),    "ITC Maurya New Delhi - Towers Suite",      11000, "Delhi","Chanakyapuri",5, List.of("wifi","pool","breakfast","gym","spa"));
        addHotel(byName.get("Leela Palaces"), "Leela Palace Bangalore - Royal Suite",     10500, "Bangalore","HAL Old Airport Rd",5, List.of("wifi","pool","breakfast","gym","spa"));
        addHotel(byName.get("Oberoi Group"),  "Oberoi Bangalore - Premier Room",           8900, "Bangalore","MG Road",5, List.of("wifi","pool","breakfast","gym"));
        addHotel(byName.get("ITC Hotels"),    "ITC Gardenia Bangalore - Towers Room",      7800, "Bangalore","Residency Road",5, List.of("wifi","pool","breakfast","gym","spa"));
        addHotel(byName.get("Leela Palaces"), "Leela Goa Resort - Royal Villa",           14500, "Goa","Mobor Beach",5, List.of("wifi","pool","breakfast","beach","spa","kids-club"));
        addHotel(byName.get("Taj Hotels"),    "Taj Fort Aguada Goa - Deluxe Sea View",     9200, "Goa","Sinquerim",5, List.of("wifi","pool","breakfast","beach","gym"));
        addHotel(byName.get("Marriott"),      "Goa Marriott Resort - Garden Room",         6500, "Goa","Miramar",4, List.of("wifi","pool","breakfast","beach"));
        addHotel(byName.get("Oberoi Group"),  "Oberoi Rajvilas Jaipur - Premier Room",    13000, "Jaipur","Goner Road",5, List.of("wifi","pool","breakfast","spa","gym"));
        addHotel(byName.get("Taj Hotels"),    "Taj Rambagh Palace Jaipur - Palace Room",  15000, "Jaipur","Bhawani Singh Rd",5, List.of("wifi","pool","breakfast","spa","gym","lounge"));
        addHotel(byName.get("ITC Hotels"),    "ITC Rajputana Jaipur - Executive Room",     5800, "Jaipur","MI Road",4, List.of("wifi","pool","breakfast","gym"));

        // ── TRANSPORT: 10 routes ──
        addTransport(byName.get("Ola"),       "Ola Sedan - Mumbai Airport to Bandra",        480, "Mumbai Airport (BOM)","Bandra West","Sedan",4,45,22);
        addTransport(byName.get("Uber"),      "Uber Premier - Delhi Airport to CP",          650, "Delhi Airport (DEL)","Connaught Place","Premium Sedan",4,40,18);
        addTransport(byName.get("Meru Cabs"), "Meru SUV - Mumbai Airport to Powai",          620, "Mumbai Airport (BOM)","Powai","SUV",6,50,28);
        addTransport(byName.get("Ola"),       "Ola Mini - Bangalore Airport to Koramangala", 550, "Bangalore Airport (BLR)","Koramangala","Mini",4,65,35);
        addTransport(byName.get("Uber"),      "Uber XL - Bangalore Airport to Whitefield",   780, "Bangalore Airport (BLR)","Whitefield","XL SUV",6,75,42);
        addTransport(byName.get("Meru Cabs"), "Meru Sedan - Delhi Airport to Gurgaon",       500, "Delhi Airport (DEL)","Gurgaon Cyber City","Sedan",4,35,15);
        addTransport(byName.get("Ola"),       "Ola Prime - Goa Airport to Calangute",        350, "Goa Airport (GOI)","Calangute","Sedan",4,40,20);
        addTransport(byName.get("Uber"),      "Uber Go - Jaipur Airport to City Palace",     300, "Jaipur Airport (JAI)","City Palace","Hatchback",4,25,12);
        addTransport(byName.get("Meru Cabs"), "Meru Premium - Mumbai CST to BKC",            380, "Mumbai CST Station","BKC",  "Premium Sedan",4,30,10);
        addTransport(byName.get("Ola"),       "Ola Outstation - Delhi to Jaipur",            4500, "Delhi (Connaught Place)","Jaipur (MI Road)","Sedan",4,300,270);
    }

    private void addFlight(Partner p, String name, int price, String from, String fromCity,
                           String to, String toCity, String dep, String arr, String flightNum, int duration) {
        String details = String.format(
            "{\"from\":\"%s\",\"fromCity\":\"%s\",\"to\":\"%s\",\"toCity\":\"%s\","
            + "\"departureTime\":\"%s\",\"arrivalTime\":\"%s\",\"durationMin\":%d,"
            + "\"flightNumber\":\"%s\",\"stops\":0,\"aircraft\":\"A320\","
            + "\"baggageKg\":15,\"cabin\":\"Economy\"}",
            from, fromCity, to, toCity, dep, arr, duration, flightNum);
        saveInventory(p, "FLIGHT", name, price, details);
    }

    private void addHotel(Partner p, String name, int price, String city, String area,
                          int starRating, List<String> amenities) {
        String amenitiesJson = amenities.stream()
            .map(a -> "\"" + a + "\"")
            .collect(Collectors.joining(",", "[", "]"));
        String details = String.format(
            "{\"city\":\"%s\",\"area\":\"%s\",\"starRating\":%d,\"amenities\":%s,"
            + "\"roomType\":\"Deluxe\",\"cancellable\":true,"
            + "\"imageUrl\":\"https://images.unsplash.com/photo-1566073771259-6a8506099945?w=400\"}",
            city, area, starRating, amenitiesJson);
        saveInventory(p, "HOTEL", name, price, details);
    }

    private void addTransport(Partner p, String name, int price, String pickup, String drop,
                              String vehicle, int capacity, int duration, int distanceKm) {
        String details = String.format(
            "{\"pickup\":\"%s\",\"drop\":\"%s\",\"vehicleType\":\"%s\","
            + "\"capacity\":%d,\"durationMin\":%d,\"distanceKm\":%d,\"ac\":true}",
            pickup, drop, vehicle, capacity, duration, distanceKm);
        saveInventory(p, "TRANSPORT", name, price, details);
    }

    private void saveInventory(Partner p, String itemType, String name, int price, String details) {
        Inventory inv = new Inventory();
        inv.setPartner(p);
        inv.setItemType(itemType);
        inv.setName(name);
        inv.setPrice(BigDecimal.valueOf(price));
        inv.setAvailability(30 + (int)(Math.random() * 20));
        inv.setStatus(Inventory.Status.AVAILABLE);
        inv.setDetails(details);
        inventoryRepo.save(inv);
    }
}

