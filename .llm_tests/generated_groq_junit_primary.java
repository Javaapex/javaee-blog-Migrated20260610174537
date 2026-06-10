package blog.ajax;

.ajax;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;

import blog.service.AdminService;
import blog.service.ArticleService;
import blog.service.TagService;
import blog.utils.StringUtils;

@ExtendWith(MockitoExtension.class)
public class AdminDataServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private AdminService adminService;

    @Mock
    private ArticleService articleService;

    @Mock
    private TagService tagService;

    @InjectMocks
    private AdminDataServlet adminDataServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("op")).thenReturn("edit_article");
        when(request.getParameter("article_id")).thenReturn("1");
        when(request.getParameter("old_sort")).thenReturn("old_sort");
        when(request.getParameter("new_sort")).thenReturn("new_sort");
        when(request.getParameter("old_tag")).thenReturn("old_tag");
        when(request.getParameter("new_tag")).thenReturn("new_tag");
        when(request.getParameter("sort")).thenReturn("sort");
        when(request.getParameter("tag")).thenReturn("tag");
    }

    @Test
    public void testDoGetEditArticle() throws Exception {
        when(adminService.getArticle(anyString())).thenReturn("article");
        when(articleService.getSortAndCount()).thenReturn(Map.of("sort", "count"));
        when(tagService.getAllTag()).thenReturn(List.of("tag1", "tag2"));
        adminDataServlet.doGet(request, response);
        verify(request).setAttribute("edit_article", "article");
        verify(request).setAttribute("sort_count", Map.of("sort", "count"));
        verify(request).setAttribute("all_tag", List.of("tag1", "tag2"));
        verify(request).getRequestDispatcher("/admin/edit.jsp").forward(request, response);
    }

    @Test
    public void testDoGetDeleteArticle() throws Exception {
        adminDataServlet.doGet(request, response);
        verify(adminService).delteArticle("1");
    }

    @Test
    public void testDoGetSortUpdate() throws Exception {
        adminDataServlet.doGet(request, response);
        verify(adminService).updateSort("old_sort", "new_sort");
    }

    @Test
    public void testDoGetSortDelete() throws Exception {
        adminDataServlet.doGet(request, response);
        verify(adminService).deleteSort("sort");
    }

    @Test
    public void testDoGetTagUpdate() throws Exception {
        adminDataServlet.doGet(request, response);
        verify(adminService).updateTag("old_tag", "new_tag");
    }

    @Test
    public void testDoGetTagDelete() throws Exception {
        adminDataServlet.doGet(request, response);
        verify(adminService).deleteTag("tag");
    }

    @Test
    public void testDoGetInvalidOp() throws Exception {
        when(request.getParameter("op")).thenReturn("invalid_op");
        assertThrows(ServletException.class, () -> adminDataServlet.doGet(request, response));
    }

    @Test
    public void testDoPost() throws Exception {
        adminDataServlet.doPost(request, response);
        verify(request, never()).setAttribute(anyString(), anyObject());
        verify(response, never()).sendError(anyInt(), anyString());
    }
}