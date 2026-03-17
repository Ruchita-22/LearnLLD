package com.scaler.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@MappedSuperclass
public class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

   /* @CreatedDate
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date createdDate;
    @LastModifiedDate
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date lastModifiedDate;*/

}
