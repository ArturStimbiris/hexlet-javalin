package org.example.hexlet;

import org.example.hexlet.dto.courses.CoursesPage;
import org.example.hexlet.model.Course;

import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinJte;
import static io.javalin.rendering.template.TemplateUtil.model;

import java.util.ArrayList;
import java.util.List;

public class HelloWorld {
    public static void main(String[] args) {
        // Создаем приложение
        var app = Javalin.create(config -> {
            config.bundledPlugins.enableDevLogging();
            config.fileRenderer(new JavalinJte());
        });
        
        app.get("/courses", ctx -> {
            List<Course> courses = new ArrayList<>();
            courses.add(new Course("Java", "java"));
            courses.add(new Course("php", "php"));
            var header = "Programming courses";
            var page = new CoursesPage(courses, header);
            ctx.render("courses/index.jte", model("page", page));
        });

        app.get("/hello", ctx -> {
            String name = ctx.queryParam("name"); // Получаем параметр name из запроса
            String greeting = (name == null || name.isBlank()) 
                ? "Hallo, World!" 
                : "Hallo, " + name + "!";
            ctx.result(greeting);
        });
        app.start(7070);
    }
}
