package com.afterApp.after.loader;

import com.afterApp.after.entity.Events;
import com.afterApp.after.enums.EventType;
import com.afterApp.after.enums.MusicStyle;
import com.afterApp.after.exceptions.NotFoundException;
import com.afterApp.after.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EventLoader {
    @Autowired
    private EventRepository eventRepository;

    public List<Events> getAllEvents(){
        return eventRepository.findAll();
    }

    public Events getEventById(Long id){
        return eventRepository.findById(id).orElseThrow(() -> new NotFoundException("Event not found"));
    }

    public List<Events> getEventsByType(EventType type){
        return eventRepository.findByEventType(type);
    }

    public List<Events> getEventsByMusicStyle(MusicStyle style){
        return eventRepository.findByMusicStyle(style);
    }

    public List<Events> getEventsByTypeAndStyle(EventType type, MusicStyle style){
        return eventRepository.findByEventTypeAndMusicStyle(type, style);
    }

    public Events saveEvent(Events e){
        return eventRepository.save(e);
    }

    public void deleteEvent(Events e){
        eventRepository.delete(e);
    }

    public List<Events> findHostedByUserId(Long userId){
        return eventRepository.findDistinctByHost_Id(userId);
    }

    public List<Events> findAttendedByUserId(Long userId){
        return eventRepository.findDistinctByUsers_Id(userId);
    }

    public void saveAllAndFlush(List<Events> events){
        eventRepository.saveAllAndFlush(events);
    }

    public void deleteAllAndFlush(List<Events> events) {
        eventRepository.deleteAll(events);
        eventRepository.flush();
    }

    public Events getEventForUpdate(Long id){
       return eventRepository.findByIdForUpdate(id).orElseThrow(() -> new NotFoundException("Event not Found"));
    }

    public Optional<Events> findEventForUpdate(Long id){
        return eventRepository.findByIdForUpdate(id);
    }
}
