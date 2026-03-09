package com.airplan.planeservice.core.plane;

import com.airplan.planeservice.application.airline.AirlineResponse;
import com.airplan.planeservice.application.plane.PlaneResponse;
import com.airplan.planeservice.domains.airline.Airline;
import com.airplan.planeservice.domains.plane.Plane;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-29T21:39:09+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 24.0.1 (Oracle Corporation)"
)
@Component
public class PlaneMapperImpl implements PlaneMapper {

    @Override
    public PlaneResponse toDto(Plane plane) {
        if ( plane == null ) {
            return null;
        }

        PlaneResponse planeResponse = new PlaneResponse();

        if ( plane.getId() != null ) {
            planeResponse.setId( plane.getId() );
        }
        if ( plane.getModel() != null ) {
            planeResponse.setModel( plane.getModel() );
        }
        if ( plane.getManufacturer() != null ) {
            planeResponse.setManufacturer( plane.getManufacturer() );
        }
        planeResponse.setSeatCount( plane.getSeatCount() );
        planeResponse.setRangeKm( plane.getRangeKm() );
        planeResponse.setProductionYear( plane.getProductionYear() );
        if ( plane.getStatus() != null ) {
            planeResponse.setStatus( plane.getStatus() );
        }
        if ( plane.getAirline() != null ) {
            planeResponse.setAirline( airlineToAirlineResponse( plane.getAirline() ) );
        }

        return planeResponse;
    }

    protected AirlineResponse airlineToAirlineResponse(Airline airline) {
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
