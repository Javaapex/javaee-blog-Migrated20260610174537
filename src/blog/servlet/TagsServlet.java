package blog.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import blog.service.TagService;
import blog.utils.StringUtils;

@WebServlet("/TagsServlet")
public class TagsServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// getparameter? no dont exist here.
		String get = StringUtils.pareCode(request.getParameter("get"));
		// 初始化标签
		TagService ts = TagService.getInstance();
		request.setAttribute("id_tag_map", ts.getTagAndArticle(get));

		request.getRequestDispatcher("/page/tags.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
