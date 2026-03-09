package com.airplan.planeservice.core.airline;

import com.airplan.planeservice.application.airline.AirlineResponse;
import com.airplan.planeservice.domains.airline.Airline;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-29T21:39:09+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class AirlineMapperImpl implements AirlineMapper {

    @Override
    public AirlineResponse toDto(Airline airline) {
        if ( airline == null ) {
            return null;
        }

        AirlineResponse airlineResponse = new AirlineResponse();

        if ( airline.getId() != null ) {
            airlineResponse.setId( airline.getId() );
        }
        if ( airline.getName() != null ) {
            airlineResponse.setName( airline.getName() );
        }
        if ( airline.getCountry() != null ) {
            airlineResponse.setCountry( airline.getCountry() );
        }
        if ( airline.getRating() != null ) {
            airlineResponse.setRating( airline.getRating() );
        }
        if ( airline.getFoundedYear() != null ) {
            airlineResponse.setFoundedYear( airline.getFoundedYear() );
        }

        return airlineResponse;
    }
}
