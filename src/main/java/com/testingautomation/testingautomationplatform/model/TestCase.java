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
@Table(name = "test_cases")
@Getter
@Setter
@NoArgsConstructor
public class TestCase extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "endpoint_id", nullable = false)
    private Endpoint endpoint;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "request_headers")
    private Map<String, String> requestHeaders;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "request_query_parameters")
    private Map<String, String> requestQueryParameters;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "request_body")
    private Map<String, Object> requestBody;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column
    private Map<String, Object> assertions;
}
