Feature: JSONPlaceholder API Tests
  As an API tester
  I want to validate CRUD operations on JSONPlaceholder endpoints
  So that the API responses are correct and consistent


  Scenario: Get a post by ID
    Given I send a GET request to "/posts/1"
    Then the response status code should be 200
    And the response should contain a post with ID 1

  Scenario: Get all posts
    When I send a GET request to "/posts"
    Then the response status code should be 200
    And the response should contain a list of posts "/posts"

  Scenario: Get comments for a post
    When I send a GET request to "/posts/1/comments"
    Then the response status code should be 200
    And the response should contain a list of comments for post ID 1

  Scenario Outline: Get posts with query parameter
    When I set query parameter "<param>" with value "<value>" and call "/posts"
    Then the response status code should be 200
    And each post in response should have "<param>" equal to "<value>"

    Examples:
      | param  | value |
      | userId | 1     |


  Scenario: Create a new post
    Given I have JSON payload
      """
      {
        "title": "Test Post",
        "body": "This is a sample post",
        "userId": 1
      }
      """
    When I send a POST request to "/posts"
    Then the response status code should be 201
    And the response should contain "title" equal to "Test Post"

  Scenario: Create a new comment
    Given I have JSON payload
      """
      {
        "name": "John Doe",
        "email": "john@example.com",
        "body": "This is a comment",
        "postId": 1
      }
      """
    When I send a POST request to "/comments"
    Then the response status code should be 201
    And the response should contain "name" equal to "John Doe"

  Scenario: Update a post with PUT
    Given I have JSON payload
      """
      {
        "id": 1,
        "title": "Updated Title",
        "body": "Updated body",
        "userId": 1
      }
      """
    When I send a PUT request to "/posts/1"
    Then the response status code should be 200
    And the response should contain "title" equal to "Updated Title"

  Scenario: Partial update a post (PATCH)
    Given I have JSON payload
      """
      {
        "title": "Partially Updated Title"
      }
      """
    When I send a PATCH request to "/posts/1"
    Then the response status code should be 200
    And the response should contain "title" equal to "Partially Updated Title"