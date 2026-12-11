package Entities;

import Enums.SeatType;

public class Seat {
    private final int id;
    private final SeatType seatType;
    public Seat(int id, SeatType seatType) {
        this.id = id;
        this.seatType = seatType;
    }

    public SeatType getSeatType() {
        return seatType;
    }



    public int getId() {
        return id;
    }
}
