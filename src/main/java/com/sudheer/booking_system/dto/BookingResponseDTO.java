//package com.sudheer.booking_system.dto;
//
//import lombok.Builder;
//import lombok.Data;
//
//import java.time.ZonedDateTime;
//
//@Data
//@Builder
//public class BookingResponseDTO {
//
//    private Long bookingId;
//    private Long offeringId;
//    private Long parentId;
//    private ZonedDateTime bookedAt;
//}


package com.sudheer.booking_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDTO {

    private Long bookingId;
    private Long offeringId;
    private Long parentId;
    private ZonedDateTime bookedAt;
}