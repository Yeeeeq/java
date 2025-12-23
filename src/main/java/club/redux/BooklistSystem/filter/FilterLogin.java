package club.redux.BooklistSystem.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.util.AntPathMatcher;

import java.io.IOException;

@WebFilter(filterName = "FilterLogin", urlPatterns = "/*")
public class FilterLogin extends HttpFilter {

    public static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException, ServletException, IOException {
        String requestURI = request.getRequestURI();
        System.out.println("获取请求信息：" + requestURI);
        String[] baseUrls = {
                "/user/doLogin",
                "/user/login",
                "/user/register",
                "/user/doRegister",
                "/administrator/doLogin",
                "/administrator/login",
                "/administrator/register",
                "/administrator/doRegister",
                "/404",
                "/css/**",
                "/js/**",
                "/img/**",
                "/bootstrap-5.3.0-alpha1-dist/**",
                "/",
                "/booklist/rank",
                "/booklist/search",
                "/book/search",
        };

        String[] baseRegexs = {
                "^/booklist/\\d+$",
                "^/book/\\d+$"
        };

        if (check(requestURI, baseUrls, baseRegexs)) {
            chain.doFilter(request, response);
            return;
        }

        if (request.getSession().getAttribute("loginAdministrator") != null) {
            chain.doFilter(request, response);
            return;
        }

        if (request.getSession().getAttribute("loginUser") != null) {
            chain.doFilter(request, response);
            return;
        }

        response.sendRedirect("/user/login?red=" + requestURI);
    }

    public boolean check(String requestURI, String[] urls, String[] regexs) {
        for (String url : urls) {
            if (PATH_MATCHER.match(url, requestURI)) {
                return true;
            }
        }

        for (String regex : regexs) {
            if (requestURI.matches(regex)) {
                return true;
            }
        }

        return false;
    }
}
