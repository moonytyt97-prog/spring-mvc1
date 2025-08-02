package hello.servlet.basic.response;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "responseHeaderServlet", urlPatterns =  "/response-header")
public class ResponseHeaderServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // [status-line]
        response.setStatus(HttpServletResponse.SC_OK);
        //response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        // [response-headers]
        response.setHeader("Content-type", "text/plain;charset=utf-8");
        //response.setContentType("text/plain");
        //response.setCharacterEncoding("utf-8");

        //  캐쉬 무효화
        response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
        // 캐쉬 무효화(과거 버전)
        response.setHeader("Pragma","no-cache");
        response.setHeader("my-header","hello");

        cookie(response);
        redirect(response);

        response.getWriter().write("ㅎㅇ");
    }

    private void cookie(HttpServletResponse response){
        Cookie cookie = new Cookie("myCookie", "good");
        cookie.setMaxAge(600);
        response.addCookie(cookie);
    }

    private void redirect(HttpServletResponse response) throws IOException{
        // response.setStatus(HttpServletResponse.SC_FOUND);  302
        // response.setHeader("Location","/basic/hello-form.html"); 302인 경우 여기로 redirect
        response.sendRedirect("/basic/hello-form.html");
    }

}
