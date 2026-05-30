package com.sudheer.booking_system.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.ZonedDateTime;
//
//@Entity
//@Table(name = "session")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
//public class Session {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private Long teacherId;
//
//    @Column(nullable = false)
//    private ZonedDateTime startTime;
//
//    @Column(nullable = false)
//    private ZonedDateTime endTime;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "offering_id", nullable = false)
//    private Offering offering;
//}

@Entity
@Table(name = "session")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "offering_id")
    private Offering offering;

    private Long teacherId;

    private ZonedDateTime startTime;

    private ZonedDateTime endTime;
}