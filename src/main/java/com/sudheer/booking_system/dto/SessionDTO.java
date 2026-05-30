//package com.sudheer.booking_system.dto;
//
//import lombok.Data;
//
//import java.time.ZonedDateTime;
//
//@Data
//public class SessionDTO {
//
//    private Long id;
//    private Long offeringId;
//
//    private ZonedDateTime startTime;
//    private ZonedDateTime endTime;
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
public class SessionDTO {

    private Long id;
    private Long offeringId;
    private ZonedDateTime startTime;
    private ZonedDateTime endTime;
}