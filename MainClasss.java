class Service 
{ 
void booking() 
{ 
System.out.println("IRCTC Service Booking"); 
} 
} 
//Train Ticket Booking 
class TrainTicket extends Service 
{ 
void booking() 
{ 
System.out.println("Train Ticket Booked Successfully"); 
} 
} 
//Flight Booking 
class FlightTicket extends Service 
{ 
void booking() 
{ 
System.out.println("Flight Ticket Booked Successfully"); 
} 
} 
//Hotel Booking 
class HotelBooking extends Service 
{ 
void booking() 
{ 
System.out.println("Hotel Room Reserved Successfully"); 
} 
} 
//Bus Booking 
class BusTicket extends Service 
{ 
void booking() 
{ 
System.out.println("Bus Ticket Booked Successfully"); 
} 
} 
//E-Catering Service 
class ECatering extends Service 
{ 
void booking() 
{ 
System.out.println("Food Ordered Successfully through E-Catering"); 
} 
} 
class IRCTC 
{ 
static void reservation(Service s1) 
{ 
s1.booking(); 
} 
} 
public class MainClasss 
{ 
public static void main(String[] args) 
{ 
TrainTicket t1 = new TrainTicket(); 
FlightTicket f1 = new FlightTicket(); 
HotelBooking h1 = new HotelBooking(); 
BusTicket b1 = new BusTicket(); 
ECatering e1 = new ECatering(); 
IRCTC.reservation(t1); 
IRCTC.reservation(f1); 
IRCTC.reservation(h1); 
IRCTC.reservation(b1); 
IRCTC.reservation(e1); 
} 
}
