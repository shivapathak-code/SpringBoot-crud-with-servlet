package org.example.servlet;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.User;
import org.example.service.UserService;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    @Override
    public void doPost(HttpServletRequest Request ,
                       HttpServletResponse Response) throws IOException {
            Integer id = Integer.parseInt(Request.getParameter("id"));
            String name = Request.getParameter("name");
            String email = Request.getParameter("email");
            String mobile =  Request.getParameter("mobile");

            if(id == null || name == null || email == null || mobile == null)
            {
                Response.setStatus(400);
                Response.setContentType("application/json");
                Response.getWriter().write("{\n" +
                        "    \"message\" : \"some fields are missing\"\n" +
                        "\n" +
                        "}");
            }

            User user = new User(id , name , email, mobile);
            User createdUser = UserService.createUser(user);
            Response.setStatus(201);
            Response.setContentType("application/json");
            Response.getWriter().write("{\n" +
                "    \"message\" : \"user added succesfully\"\n" +
                "\n" +
                "}");

    }
    @Override
    public void doGet(
            HttpServletRequest Request ,
            HttpServletResponse Response
    ) throws IOException {
        String idParam = Request.getParameter("id");
        if(idParam == null) {
            List<User> users = UserService.getAllUsers();
            Response.setStatus(200);
            Response.setContentType("application/json");
            Response.getWriter().write(usersToJson(users));

        }
        Integer id = Integer.parseInt(idParam);
        User userResp = UserService.getUserById(id);

        if(userResp == null)
        {
            Response.setStatus(400);
            Response.setContentType("application/json");
        }

        Response.setStatus(200);
        Response.setContentType("application/json");
        Response.getWriter().write(userToJson(userResp));

    }
    @Override
    public void doPut(
            HttpServletRequest httpServletRequest ,
            HttpServletResponse httpServletResponse
    )
    {

    }
    @Override
    public void doDelete(
            HttpServletRequest Request ,
            HttpServletResponse Response
    )
    {


    }

    private String userToJson(User user)
    {

        return "{\n" +
                "    \"id\" : "+ user.getId() +",\n" +
                "    \"name\" : "+ user.getName() +",\n" +
                "    \"email\" : "+ user.getEmail() + ",\n" +
                "    \"mobile\" : "+ user.getMobile() +" \n" +
                "}";
    }
    private String usersToJson(List<User> users )
    {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        for(int i = 0;i<users.size();i++)
        {
            stringBuilder.append(userToJson(users.get(i)));

            if(i < users.size()-1)
            {
                stringBuilder.append(",");
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
