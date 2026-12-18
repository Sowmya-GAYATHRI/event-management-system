package com.eventmanager.model;

import java.time.LocalDateTime;

public class Event {
    private long id;
    private String title, category, description, venue, status;
    private LocalDateTime startAt, endAt;
    private int capacity;
    public long getId(){return id;} public void setId(long v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getVenue(){return venue;} public void setVenue(String v){venue=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDateTime getStartAt(){return startAt;} public void setStartAt(LocalDateTime v){startAt=v;}
    public LocalDateTime getEndAt(){return endAt;} public void setEndAt(LocalDateTime v){endAt=v;}
    public int getCapacity(){return capacity;} public void setCapacity(int v){capacity=v;}
}
