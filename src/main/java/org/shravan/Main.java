package org.shravan;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.hibernate.query.Query;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Rentcar r1 = new Rentcar();
        Booking b1 = new Booking();
        Customer c1 = new Customer();
        Scanner sc = new Scanner(System.in);

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(org.shravan.Booking.class)
                .addAnnotatedClass(org.shravan.Customer.class)
                .addAnnotatedClass(org.shravan.Rentcar.class)
                .configure()
                .buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();


        transaction.commit();
        while(true)
        {
            System.out.println("\n===== CAR RENTAL SYSTEM =====");
            System.out.println("1. Add Car");
            System.out.println("2. Add Customer");
            System.out.println("3. Rent Car");
            System.out.println("4. Return Car");
            System.out.println("5. View Booking History");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:

                    Session session1 = sf.openSession();
                    Transaction tx1 = session1.beginTransaction();

                    Rentcar car = new Rentcar();

                    System.out.print("Enter Car ID : ");
                    car.setCarId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Brand : ");
                    car.setBrand(sc.nextLine());

                    System.out.print("Enter Model : ");
                    car.setModel(sc.nextLine());

                    System.out.print("Enter Price Per Day : ");
                    car.setPricePerDay(sc.nextInt());

                    car.setAvailable(true);

                    session1.persist(car);

                    tx1.commit();
                    session1.close();

                    System.out.println("Car Added Successfully...");
                    break;

                case 2:

                    Session session2 = sf.openSession();
                    Transaction tx2 = session2.beginTransaction();

                    Customer customer = new Customer();

                    System.out.print("Enter Customer ID : ");
                    customer.setCustomerId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Customer Name : ");
                    customer.setCustomerName(sc.nextLine());

                    System.out.print("Enter Email : ");
                    customer.setEmail(sc.nextLine());

                    System.out.print("Enter Phone : ");
                    customer.setPhone(sc.nextInt());

                    session2.persist(customer);

                    tx2.commit();
                    session2.close();

                    System.out.println("Customer Added Successfully...");
                    break;

                case 3:

                    // Rent Car Task (T3)

                    System.out.println("$$$$$$$$$$$$$  Renting Car $$$$$$$$$$$$$$$$$$");

                    Session session3 = sf.openSession();
                    Transaction tx3 = session3.beginTransaction();

                    System.out.println("Enter your customer id ");
                    int cusid = sc.nextInt();
                    Customer customer2 = session3.getReference(Customer.class,cusid);

                    System.out.println("Enter Car id ");
                    int ceid = sc.nextInt();
                    Rentcar rx = session3.find(Rentcar.class,ceid);


                    if(rx.isAvailable()) {
                        System.out.print("Enter Start Date (yyyy-mm-dd): ");
                        LocalDate startDate = LocalDate.parse(sc.next());

                        System.out.print("Enter End Date (yyyy-mm-dd): ");
                        LocalDate endDate = LocalDate.parse(sc.next());

                        long days = ChronoUnit.DAYS.between(startDate, endDate);

                        double tamount = days * rx.getPricePerDay();

                        Booking carbook = new Booking();
                        System.out.print("Enter Booking ID : ");
                        carbook.setBookingId(sc.nextInt());

                        carbook.setStartDate(startDate);
                        carbook.setEndDate(endDate);
                        carbook.setTotalAmount((int) tamount);
                        carbook.setStatus("ACTIVE");
                        carbook.setCustomer(customer2);
                        carbook.setCar(rx);

                        rx.setAvailable(false);
                        session3.persist(carbook);
                        tx3.commit();
                        System.out.println("Car RENTED Successfully");

                    }
                    else{
                        System.out.println("Car is not Available");
                    }
                    session3.close();


                    break;
                case 4:

                    // Return Car Task (T4)
                    Session s4 = sf.openSession();
                    Transaction t4 = s4.beginTransaction();

                    System.out.println("Enter booking id");
                    int bid = sc.nextInt();

                    Booking returncar = s4.find(Booking.class,bid);

                    if (returncar != null){
                        if ("ACTIVE".equals(returncar.getStatus())){
                            Rentcar rentedcar = returncar.getCar();
                            rentedcar.setAvailable(true);
                            returncar.setStatus("COMPLETED");
                            t4.commit();
                            System.out.println("Car return sucessfully");
                        }
                        else
                        {
                            System.out.println("Booking already completed.");
                        }
                    }
                    else{
                        System.out.println("Booking not found");
                    }
                    s4.close();
                    break;

                case 5:

                    // Booking History Task (T5)
                    Session s5 = sf.openSession();

                    Query<Booking> query = s5.createQuery(
                            "FROM Booking",
                            Booking.class
                    );

                    List<Booking> bookings = query.getResultList();

                    for(Booking b : bookings)
                    {
                        System.out.println("--------------------------------");
                        System.out.println("Booking ID : " + b.getBookingId());
                        System.out.println("Customer Name : " + b.getCustomer().getCustomerName());
                        System.out.println("Car Brand : " + b.getCar().getBrand());
                        System.out.println("Car Model : " + b.getCar().getModel());
                        System.out.println("Start Date : " + b.getStartDate());
                        System.out.println("End Date : " + b.getEndDate());
                        System.out.println("Amount : " + b.getTotalAmount());
                        System.out.println("Status : " + b.getStatus());
                    }

                    s5.close();

                    break;

                case 6:

                    System.out.println("Thank You...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");

            }
        }



//        session.close();
//        sf.close();


    }
}