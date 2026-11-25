package Controller;

import com.lovapinto.Auth;
import com.lovapinto.Model;
import com.lovapinto.ModelAndView;
import com.lovapinto.MyController;
import com.lovapinto.MyRequestParam;
import com.lovapinto.MySession;
import com.lovapinto.UrlMapping;
import com.lovapinto.WebApi;

import java.util.LinkedHashMap;
import java.util.Map;

@MyController
public class AuthController {

    @UrlMapping(path = "/login")
    public ModelAndView loginForm() {
        return new ModelAndView("auth/login");
    }

    @UrlMapping(path = "/login", method = "POST")
    public ModelAndView login(
            @MyRequestParam("username") String username,
            @MyRequestParam("password") String password,
            MySession session) {
        String role = null;
        if ("admin".equals(username) && "1234".equals(password)) {
            role = "ADMIN";
        } else if ("user".equals(username) && "1234".equals(password)) {
            role = "USER";
        }

        if (role != null) {
            session.setAttribute("user", username);
            session.setAttribute("role", role);

            Model model = new Model();
            model.setAttribute("user", username);
            model.setAttribute("role", role);
            return new ModelAndView("auth/welcome").setModelContainer(model);
        }

        Model model = new Model();
        model.setAttribute("error", "Identifiants invalides");
        return new ModelAndView("auth/login").setModelContainer(model);
    }

    @UrlMapping(path = "/logout")
    public String logout(MySession session) {
        session.invalidate();
        return "auth/login";
    }

    @UrlMapping(path = "/access-denied")
    public ModelAndView accessDenied(MySession session) {
        Model model = new Model();
        model.setAttribute("user", session.getAttribute("user"));
        model.setAttribute("role", session.getAttribute("role"));
        return new ModelAndView("auth/access-denied").setModelContainer(model);
    }

    @Auth
    @UrlMapping(path = "/secure")
    public ModelAndView secure(MySession session) {
        Model model = new Model();
        model.setAttribute("user", session.getAttribute("user"));
        model.setAttribute("role", session.getAttribute("role"));
        return new ModelAndView("auth/secure").setModelContainer(model);
    }

    @Auth(roles = "ADMIN")
    @UrlMapping(path = "/admin")
    public ModelAndView admin(MySession session) {
        Model model = new Model();
        model.setAttribute("user", session.getAttribute("user"));
        model.setAttribute("role", session.getAttribute("role"));
        return new ModelAndView("auth/admin").setModelContainer(model);
    }

    @Auth(roles = { "ADMIN", "USER" })
    @UrlMapping(path = "/profile")
    public ModelAndView profile(MySession session) {
        Model model = new Model();
        model.setAttribute("user", session.getAttribute("user"));
        model.setAttribute("role", session.getAttribute("role"));
        return new ModelAndView("auth/profile").setModelContainer(model);
    }

    @Auth
    @WebApi
    @UrlMapping(path = "/api/secure")
    public Map<String, Object> secureApi(MySession session) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", "Accès autorisé");
        result.put("user", session.getAttribute("user"));
        result.put("role", session.getAttribute("role"));
        return result;
    }

    @Auth(roles = "ADMIN")
    @WebApi
    @UrlMapping(path = "/api/admin")
    public Map<String, Object> adminApi(MySession session) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", "Accès administrateur autorisé");
        result.put("user", session.getAttribute("user"));
        result.put("role", session.getAttribute("role"));
        return result;
    }
}
