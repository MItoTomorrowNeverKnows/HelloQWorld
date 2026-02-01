module quiz.api {
    requires quiz.service;
    requires quiz.entity;
    requires jakarta.servlet;

    opens com.quiz.controller to jakarta.servlet;
}