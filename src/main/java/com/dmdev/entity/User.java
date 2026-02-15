package com.dmdev.entity;

import com.dmdev.converter.BirthdayConverter;
import com.vladmihalcea.hibernate.type.json.JsonBinaryType;
import lombok.*;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Date;

//@Data
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@Builder
@Entity
@Table(name = "users", schema = "public")
@TypeDef(name = "dmdev",  typeClass = JsonBinaryType.class)
//@Access(AccessType.FIELD)
public class User {

    @EmbeddedId
    @AttributeOverride(name = "birthDate", column = @Column(name = "birth_date"))
    private PersonalInfo personalInfo;

    private String username;


//    @Type(type = "com.vladmihalcea.hibernate.type.json.JsonBinaryType")
//    @Type(type = "jsonb")
    @Type(type = "dmdev")
    private String info;

//    @Transient
    @Enumerated(EnumType.STRING)
    private Role role;

//    @Temporal(TemporalType.TIMESTAMP)
//    private Date date;
}
