package com.testingautomation.testingautomationplatform.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Table(name = "endpoints")
@Getter
@Setter
@NoArgsConstructor
public class Endpoint extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String method; // e.g., GET, POST

    @Column(nullable = false)
    private String path;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id", nullable = false)
    private Service service;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column
    private Map<String, String> defaultHeaders;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column
    private Map<String, String> defaultQueryParameters;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "default_body_schema")
    private Map<String, Object> defaultBodySchema;
}
