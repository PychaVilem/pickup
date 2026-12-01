package cz.esnhk.pickup.student;

import cz.esnhk.pickup.common.Location;
import cz.esnhk.pickup.planning.Trip;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String surname;
    private String phonePrefix;
    private String phoneNumber;
    private String email;
    private String country;
    private String department;
    private LocalDateTime arrivalDateTime;
    private String flightNumber;

    @ManyToOne
    private Trip trip;

    @ManyToOne
    private Location location;

    private String accommodation;

    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    public Student(String name,String surname,String phonePrefix,String phoneNumber,String email,String country,String department,LocalDateTime arrivalDateTime,String flightNumber,Trip trip,String accommodation,StudentStatus status, Location location) {
        this.name = name;
        this.surname = surname;
        this.phonePrefix = phonePrefix;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.country = country;
        this.department = department;
        this.arrivalDateTime = arrivalDateTime;
        this.flightNumber = flightNumber;
        this.trip = trip;
        this.accommodation = accommodation;
        this.status = status;
        this.location = location;

    }

    protected Student() {
    }

    public Location getLocation() {
        return location;
    }

    public String getAccommodation() {
        return accommodation;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public String getSurname() {
        return surname;
    }

    public String getPhonePrefix() {
        return phonePrefix;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getCountry() {
        return country;
    }

    public String getDepartment() {
        return department;
    }

    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public Trip getTrip() {
        return trip;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setPhonePrefix(String phonePrefix) {
        this.phonePrefix = phonePrefix;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setArrivalDateTime(LocalDateTime arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

}
