//package com.sudheer.booking_system.dto;
//
//import jakarta.validation.constraints.NotNull;
//import lombok.*;
//
//
//@Data
//@Getter
//@Setter
//public class BookingRequestDTO {
//
//    @NotNull
//    private Long parentId;
//
//    @NotNull
//    private Long offeringId;
//}


package com.sudheer.booking_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingRequestDTO {

    private Long parentId;
    private Long offeringId;
}