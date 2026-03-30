package org.example.spring_homework003.repository;

import org.apache.ibatis.annotations.*;
import org.example.spring_homework003.model.entity.Event;
import org.example.spring_homework003.model.request.EventRequest;

import java.util.List;

@Mapper
public interface EventRepository {

    @Results(id = "eventMapper", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "date", column = "event_date"),

            @Result(property = "venue", column = "venue_id",
                    one = @One(select = "org.example.spring_homework003.repository.VenueRepository.getVenueById")),

            @Result(property = "attendees", column = "event_id",
                    many = @Many(select = "org.example.spring_homework003.repository.AttendeeRepository.getAttendeesByEventId"))
    })

    @Select("""
    SELECT * from events limit #{size} offset #{offset};
    """)
    List<Event> getAllEvents(int offset, Integer size);

    @ResultMap("eventMapper")
    @Select("""
        Select * from events where event_id = #{id};
    """)
    Event getEventById(Long id);

    @ResultMap("eventMapper")
    @Select("SELECT COUNT(*) > 0 FROM events WHERE event_name = #{name}")
    boolean existsByName(String name);

    @Select("""
INSERT INTO events(event_name, event_date, venue_id)
VALUES(#{req.eventName}, #{req.eventDate}, #{req.venueId})
RETURNING *;
""")
    @ResultMap("eventMapper")
    Event saveEvent(@Param("req") EventRequest request);

    @Select("""
    UPDATE events
    SET event_name = #{req.eventName},
        event_date = #{req.eventDate},
        venue_id = #{req.venueId}
    WHERE event_id = #{eventId}
    RETURNING *;
""")
    @ResultMap("eventMapper")
    Event updateEvent(Long eventId, @Param("req") EventRequest request);

    @Delete("""
    DELETE FROM events WHERE event_id = #{eventId}
""")
    boolean deleteEvent(Long eventId);
}
