package org.example.spring_homework003.repository;

import org.apache.ibatis.annotations.*;
import org.example.spring_homework003.model.entity.Venues;
import org.example.spring_homework003.model.request.VenuesRequest;

import java.util.List;

@Mapper
public interface VenueRepository {

    @Results(id = "venueMapper",value = {
            @Result(property = "venueId",column = "venue_id"),
            @Result(property = "venueName",column = "venue_name"),
    })
    @Select("""
    Select * from venues limit #{size} offset #{offset};
    """)
    List<Venues> getAllVenues(Integer offset, Integer size);

    @ResultMap("venueMapper")
    @Select("""
    INSERT INTO venues values (default,#{req.venueName},#{req.location}) returning *;
    """)
    Venues saveVenue(@Param("req") VenuesRequest request);


    @ResultMap("venueMapper")
    @Select("""
        SELECT * from venues where venue_id = #{id};
    """)
    Venues getVenueById(Long id);


    @ResultMap("venueMapper")
    @Select("""
        UPDATE venues set venue_name= #{req.venueName} , location = #{req.location} where venue_id = #{id};
    """)
    Venues updateVenue(Long id,@Param("req") VenuesRequest request);

    @Select("SELECT COUNT(*) > 0 FROM venues WHERE venue_name = #{name}")
    boolean existsByName(String name);

    @Select("""
        DELETE From venues where venue_id = #{id} returning *;
    """)
    Venues deleteVenue(Long id);
}
