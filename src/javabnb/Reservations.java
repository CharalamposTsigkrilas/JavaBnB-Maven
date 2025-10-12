package javabnb;

import java.time.LocalDate;

public class Reservations {

    private String AFM;
    private LocalDate start;
    private LocalDate end;
    private String reservationCode;
    private int reservYear;
    private String municipality;
    private double totalCost;
    private String uniqueIDnumber;
    private long daysDuration;
    private String StartDate;
    private String EndDate;

    public Reservations() {
    }

    public Reservations(String AFM, LocalDate start, LocalDate end, int reservYear, String municipality,
            String uniqueIDnumber, long daysDuration, String StartDate, String EndDate) {
        this.AFM = AFM;
        this.start = start;
        this.end = end;
        this.reservYear = reservYear;
        this.municipality = municipality;
        this.uniqueIDnumber = uniqueIDnumber;
        this.daysDuration = daysDuration;
        this.StartDate = StartDate;
        this.EndDate = EndDate;

    }

    public String getAFM() {
        return AFM;
    }

    public void setAFM(String AFM) {
        this.AFM = AFM;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    public String getReservationCode() {
        return reservationCode;
    }

    public void setReservationCode(int fiveDigit) {
        reservationCode = municipality.substring(0, 2) + "-" + reservYear + "-" + String.format("%05d", fiveDigit);
    }

    public int getReservYear() {
        return reservYear;
    }

    public void setReservYear(int reservYear) {
        this.reservYear = reservYear;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public String getUniqueIDnumber() {
        return uniqueIDnumber;
    }

    public void setUniqueIDnumber(String uniqueIDnumber) {
        this.uniqueIDnumber = uniqueIDnumber;
    }

    public long getDaysDuration() {
        return daysDuration;
    }

    public void setDaysDuration(long daysDuration) {
        this.daysDuration = daysDuration;
    }

    public String getStartDate() {
        return StartDate;
    }

    public String getEndDate() {
        return EndDate;
    }

    public void setReservationCode(String reservationCode) {
        this.reservationCode = reservationCode;
    }

    public void setStartDate(String StartDate) {
        this.StartDate = StartDate;
    }

    public void setEndDate(String EndDate) {
        this.EndDate = EndDate;
    }
}