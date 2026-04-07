package net.javaguides.thymeleaftutorial.controller;

import net.javaguides.thymeleaftutorial.model.User;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class UserController
{
    @GetMapping("variable-expression")
    public String variableExpression(Model model)
    {
        User user = new User("Zlatina", "zlatina@abv.bg", "ADMIN", "female");
        model.addAttribute("user",user);
        return "variable-expression";
    }

    @GetMapping("selection-expression")
    public String selectionExpression(Model model)
    {
        User user = new User("Zlatina", "zlatina@abv.bg", "ADMIN", "female");
        model.addAttribute("user",user);
        return "selection-expression";
    }

    @GetMapping("message-expression")
    public String messageExpression()
    {
        return "message-expression";
    }

    @GetMapping("link-expression")
    public String linkExpression(Model model)
    {
        model.addAttribute("id", 1);
        return "link-expression";
    }

    @GetMapping("fragment-expression")
    public String fragmentExpression()
    {
        return "fragment-expression";
    }

    @GetMapping("/users")
    public String users(Model model)
    {
        User admin = new User("Admin", "admin@gmail.com", "ADMIN", "male");
        User zlatina = new User("Zlatina", "zlatina@gmail.com", "USER", "female");
        User ivan = new User("Ivan", "ivan@gmail.com", "USER", "male");

        List<User> users = Arrays.asList(admin,zlatina,ivan);
        model.addAttribute("users",users);

        return "users";
    }

    @GetMapping("/if-unless")
    public String ifUnless(Model model)
    {
        User admin = new User("Admin", "admin@gmail.com", "ADMIN", "male");
        User zlatina = new User("Zlatina", "zlatina@gmail.com", "USER", "female");
        User ivan = new User("Ivan", "ivan@gmail.com", "USER", "male");

        List<User> users = Arrays.asList(admin,zlatina,ivan);
        model.addAttribute("users",users);

        return "if-unless";
    }

    @GetMapping("switch-case")
    public String switchCase(Model model)
    {
        User user = new User(
                "Zlatina",
                "zlatina@gmail.com",
                "GUEST",
                "female"
        );
        model.addAttribute("user",user);
        return "switch-case";
    }
}
