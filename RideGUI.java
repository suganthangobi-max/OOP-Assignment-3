import java.awt.*;
import javax.swing.*;

public class RideGUI extends JFrame {
    // Car objects from Assignment 2
    SedanCar sedan = new SedanCar("Proton", "Saga", "Black", 2026, 100, 0, false, 450);
    SUVCar suv = new SUVCar("Honda", "CR-V", "White", 2025, 100, 0, false, 2);
    Driver driver = new Driver("Ali", 22, "D200", "0120000000", "Shah Alam", 2, 0);
    Passenger passenger = new Passenger("Aina", 20, "0130000000", "MSU", "Shopping Mall", 50.0, false);
    int bookingId = 101;

    // GUI components
    JTextField nameField = new JTextField("Aina");
    JTextField pickupField = new JTextField("MSU");
    JTextField destinationField = new JTextField("Shopping Mall");
    JTextField distanceField = new JTextField("6");
    JRadioButton sedanButton = new JRadioButton("Sedan", true);
    JRadioButton suvButton = new JRadioButton("SUV");
    JCheckBox termsBox = new JCheckBox("Confirm details");
    JButton fareButton = new JButton("Calculate Fare");
    JButton bookButton = new JButton("Book Ride");
    JButton topUpButton = new JButton("Top Up RM20");
    JLabel walletLabel = new JLabel("Wallet: RM50.0");
    JTextArea output = new JTextArea(10, 35);

    public RideGUI() {
        setTitle("Car Ride Booking System");

        // Only one car can be selected
        ButtonGroup group = new ButtonGroup();
        group.add(sedanButton);
        group.add(suvButton);

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.add(new JLabel("Name"));
        panel.add(nameField);
        panel.add(new JLabel("Pickup"));
        panel.add(pickupField);
        panel.add(new JLabel("Destination"));
        panel.add(destinationField);
        panel.add(new JLabel("Distance (km)"));
        panel.add(distanceField);
        panel.add(sedanButton);
        panel.add(suvButton);
        panel.add(termsBox);
        panel.add(walletLabel);
        panel.add(fareButton);
        panel.add(bookButton);
        panel.add(topUpButton);

        add(panel, BorderLayout.NORTH);
        add(output, BorderLayout.CENTER);

        // Button events
        fareButton.addActionListener(e -> showFare());
        bookButton.addActionListener(e -> bookRide());
        topUpButton.addActionListener(e -> topUp());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
    }

    // Polymorphism: a Car variable holds a SedanCar or SUVCar
    Car selectedCar() {
        if (sedanButton.isSelected()) {
            return sedan;
        } else {
            return suv;
        }
    }

    void showFare() {
        try {
            int km = Integer.parseInt(distanceField.getText());
            Car car = selectedCar();
            double fare = car.calculateFare(km);
            output.append(car.getModel() + " fare: RM" + fare + "\n");
        } catch (NumberFormatException ex) {
            output.append("Please enter a number for distance.\n");
        }
    }

    void bookRide() {
        if (!termsBox.isSelected()) {
            output.append("Please tick Confirm details.\n");
            return;
        }
        try {
            int km = Integer.parseInt(distanceField.getText());
            passenger.setName(nameField.getText());
            passenger.setPickup(pickupField.getText());
            passenger.setDestination(destinationField.getText());

            Car car = selectedCar();
            RideBooking booking = new RideBooking(bookingId, pickupField.getText(),
                    destinationField.getText(), km);
            booking.setFare(car.calculateFare(km));

            if (booking.confirmRide(passenger, driver, car)) {
                car.startEngine();
                car.drive();
                car.stopEngine();
                booking.finishRide(passenger, driver);
                car.setFuelLevel(100); // refuel for the next trip
                output.append("Booking #" + bookingId + " completed. Paid RM" + booking.getFare() + "\n");
                walletLabel.setText("Wallet: RM" + passenger.getWalletBalance());
                bookingId++;
                termsBox.setSelected(false);
            } else {
                output.append("Booking failed. Check the distance and wallet.\n");
            }
        } catch (NumberFormatException ex) {
            output.append("Please enter a number for distance.\n");
        }
    }

    void topUp() {
        passenger.setWalletBalance(passenger.getWalletBalance() + 20);
        walletLabel.setText("Wallet: RM" + passenger.getWalletBalance());
    }

    public static void main(String[] args) {
        new RideGUI().setVisible(true);
    }
}
