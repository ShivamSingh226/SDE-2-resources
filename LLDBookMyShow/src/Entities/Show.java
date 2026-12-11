package Entities;

import Enums.SeatStatus;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

// Assuming a Show is being showed on all screens so no need to put a separate field for Screens here
public class Show {
    private final LocalDate eventDate;
    private final LocalTime eventTime;
    private final Movie movie;
    HashMap<Integer, SeatStatus> seatStatusHashMap=new HashMap<>();
    HashMap<Integer, ReentrantLock> seatLockHashMap=new HashMap<>();
    public Show(LocalDate eventDate,Screen screen, LocalTime eventTime, Movie movie) {
        this.eventDate = eventDate;
        this.eventTime = eventTime;
        this.movie = movie;
        for(Seat seat:screen.getSeats()){
            seatStatusHashMap.put(seat.getId(),SeatStatus.AVAILABLE);
            seatLockHashMap.put(seat.getId(),new ReentrantLock());
        }
    }

    public LocalDate getShowDate() {
        return eventDate;
    }

    public LocalTime getEventTime() {
        return eventTime;
    }


    public Movie getMovie() {
        return movie;
    }
    public boolean lockSeats(List<Integer> seatIds){
        List<Integer> sorted=new ArrayList<>(seatIds);
        Collections.sort(sorted);

        List<ReentrantLock> locks=new ArrayList<>();
        try{
            for(int ids: sorted){
                ReentrantLock lock=seatLockHashMap.get(ids);
                lock.lock();
                locks.add(lock);
            }
            // ReentrantLock is acquired to make the below code atomic
            // Think it like a seatStatusMap as a whiteboard and ReentrantLock being the whiteboardMarker
            for(int ids:sorted){
                if(seatStatusHashMap.get(ids)!=SeatStatus.AVAILABLE){
                    return false;
                }
            }
            for(int ids:sorted){
                seatStatusHashMap.put(ids,SeatStatus.LOCKED);
            }
            return true;


        }finally {
            for(ReentrantLock lock:locks){
                lock.unlock();
            }
        }
    }
    public void confirmSeats(List<Integer> seatIds){
        for(int ids: seatIds){
            seatStatusHashMap.put(ids,SeatStatus.BOOKED);
        }
    }
    public void releaseSeats(List<Integer> seatIds){
        for(int ids: seatIds){
            seatStatusHashMap.put(ids,SeatStatus.AVAILABLE);
        }
    }


}
