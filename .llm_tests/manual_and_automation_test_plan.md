**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AdminDataServlet` | `doGet` method | Returns article data and sort count |
| `AdminDataServlet` | `doGet` method | Handles edit article request |
| `AriStarServlet` | `doGet` method | Deletes comment and returns success message |
| `CMDeleServlet` | `doGet` method | Deletes comment and returns success message |
| `AdminService` | `getInstance` method | Returns instance of AdminService |
| `ArticleService` | `getInstance` method | Returns instance of ArticleService |
| `TagService` | `getInstance` method | Returns instance of TagService |
| `CommentService` | `getInstance` method | Returns instance of CommentService |

### Automated Test Plan

#### Integration/API Checks

*   Verify that `AdminDataServlet` returns article data and sort count correctly
*   Verify that `AriStarServlet` deletes comment and returns success message
*   Verify that `CMDeleServlet` deletes comment and returns success message

#### Regression Suite

*   Test that `AdminDataServlet` handles edit article request correctly
*   Test that `AriStarServlet` handles comment deletion correctly
*   Test that `CMDeleServlet` handles comment deletion correctly

### Manual Test Cases

#### Top User Flows

1.  **Edit Article**
    *   Steps:
        1.  Access `AdminDataServlet` with `op=edit_article` parameter
        2.  Verify that article data and sort count are returned correctly
    *   Expected Result: Article data and sort count are returned correctly
2.  **Delete Comment**
    *   Steps:
        1.  Access `AriStarServlet` with `id` parameter
        2.  Verify that comment is deleted and success message is returned
    *   Expected Result: Comment is deleted and success message is returned
3.  **Delete Comment (CMDeleServlet)**
    *   Steps:
        1.  Access `CMDeleServlet` with `id` parameter
        2.  Verify that comment is deleted and success message is returned
    *   Expected Result: Comment is deleted and success message is returned

### Version-Migration Focus

*   Tests likely to break due to dependency/runtime version changes:
    *   `AdminDataServlet` uses `AdminService` which may be affected by changes in `AdminService` implementation
    *   `AriStarServlet` uses `CommentService` which may be affected by changes in `CommentService` implementation
    *   `CMDeleServlet` uses `CommentService` which may be affected by changes in `CommentService` implementation