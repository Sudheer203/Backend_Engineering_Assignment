//package com.sudheer.booking_system.dto;
//
//import lombok.*;
//
//@Data
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class OfferingDTO {
//
//    private Long id;
//    private String batchName;
//    private Long courseId;
//    private Long teacherId;
//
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
public class OfferingDTO {

    private Long id;
    private String batchName;
    private Long courseId;
    private Long teacherId;
}






















