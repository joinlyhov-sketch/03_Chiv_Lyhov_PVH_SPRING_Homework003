package org.example.spring_homework003.repository;

import org.apache.ibatis.annotations.*;
import org.example.spring_homework003.model.entity.Attendee;
import org.example.spring_homework003.model.request.AttendeeRequest;

import java.util.List;

@Mapper
public interface AttendeeRepository {

    @Results(id ="attendeeMapper" , value = {
            @Result(property = "attendeeId",column = "attendee_id"),
            @Result(property = "attendeeName",column = "attendee_name")
    })

    @Select("""
    SELECT * from attendees offset #{offset} limit #{size};
    """)
    List<Attendee> getAllAttendee(int offset, Integer size);

    @ResultMap("attendeeMapper")
    @Select("""
        SELECT * from attendees where attendee_id = #{id};
    """)
    Attendee getAttendeeById(Long id);

    @ResultMap("attendeeMapper")
    @Select("""
    INSERT INTO attendees values (default,#{req.attendeeName},#{req.email}) returning *;
    """)
    Attendee saveAttendee(@Param("req") AttendeeRequest request);




    @ResultMap("attendeeMapper")
    @Select("""
        UPDATE attendees set venue_name= #{req.attendeeName} , location = #{req.email} where attendee_id = #{id};
    """)
    Attendee updateAttendee(Long id,@Param("req") AttendeeRequest request);

    @Select("SELECT COUNT(*) > 0 FROM attendees WHERE attendee_name = #{name}")
    boolean existsByName(String name);

    @Select("""
        DELETE From attendees where attendee_id = #{id} returning *;
    """)
    Attendee deleteAttendee(Long id);

    @Select("""
        SELECT a.attendee_id, a.attendee_name, a.email
        FROM attendees a
        JOIN event_attendee ea ON a.attendee_id = ea.attendee_id
        WHERE ea.event_id = #{eventId}
    """)
    List<Attendee> getAttendeesByEventId(Long eventId);
}
