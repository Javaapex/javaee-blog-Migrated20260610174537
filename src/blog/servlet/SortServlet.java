package blog.servlet;

import java.io.IOException;
import java.net.URLDecoder;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import blog.service.ArticleService;
import blog.utils.StringUtils;

@WebServlet("/SortServlet")
public class SortServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 获取的是所有分类 还是一个分类的文章
		String get = StringUtils.pareCode(request.getParameter("get"));
		// 初始化分类和和文章
		ArticleService as = ArticleService.getInstance();
		request.setAttribute("sort_article_map", as.getSortAndAirticle(get));
		// 转发
		request.getRequestDispatcher("/page/sort.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

}
