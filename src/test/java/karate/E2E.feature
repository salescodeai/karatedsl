Feature: End-to-End Test for the Testing Automation Platform

  Background:
    * url 'http://localhost:' + karate.properties['server.port']
    * def credentials = { username: 'admin', password: 'password' }

  Scenario: Authenticate and run the seeded test chain

    # 1. Authenticate to get a JWT
    Given path '/api/auth/login'
    And request credentials
    When method post
    Then status 200
    And match response.accessToken == '#string'
    And def authToken = response.accessToken

    # 2. Trigger the pre-seeded chain run
    Given path '/api/runs'
    And header Authorization = 'Bearer ' + authToken
    And request { chainId: 'f0a1b2c3-d4e5-f6a7-b8c9-d0e1f2a3b4c5' }
    When method post
    Then status 202
    And match response.id == '#string'
    And def runId = response.id
    And print 'Started run with ID:', runId

    # 3. Poll for run completion (wait up to 30 seconds)
    Given path '/api/runs/' + runId
    And header Authorization = 'Bearer ' + authToken
    And retry until response.status == 'COMPLETED' || response.status == 'FAILED'
    When method get
    Then status 200
    # Ensure the final status is COMPLETED
    And match response.status == 'COMPLETED'

    # 4. Verify the results
    Given path '/api/runs/' + runId + '/results'
    And header Authorization = 'Bearer ' + authToken
    When method get
    Then status 200
    # The chain has 2 steps
    And match response == '#[2]'
    # Both steps should have passed
    And match each response[*].status == 'PASSED'
