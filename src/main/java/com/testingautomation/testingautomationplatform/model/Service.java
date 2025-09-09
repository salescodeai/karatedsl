package com.testingautomation.testingautomationplatform.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Table(name = "services")
@Getter
@Setter
@NoArgsConstructor
public class Service extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String baseUrl;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column
    private Map<String, String> headers;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column
    private Map<String, Object> authentication;
}
