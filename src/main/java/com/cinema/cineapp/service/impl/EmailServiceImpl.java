package com.cinema.cineapp.service.impl;

import com.cinema.cineapp.domain.model.Movie;
import com.cinema.cineapp.domain.model.Order;
import com.cinema.cineapp.domain.model.User;
import com.cinema.cineapp.dto.request.order.CreateOrderRequest;
import com.cinema.cineapp.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.List;

@Service
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    public EmailServiceImpl(JavaMailSender mailSender,
                        TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    public void sendOrderConfirmation(User user, Order order, List<Movie> relatedMovies)  {

        Context context = new Context();
        context.setVariable("user", user);
        context.setVariable("order", order);
        context.setVariable("movies", relatedMovies);

        String htmlContent =
                templateEngine.process("order-confirmation", context);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");

        try {
            helper.setTo(user.getEmail());
            helper.setSubject("🎟️ Confirmación de tu compra - CineApp");
            helper.setText(htmlContent, true);
            helper.setFrom("sebastiancaicedo218@gmail.com");

            mailSender.send(message);
        } catch (MessagingException e) { throw new RuntimeException("Error sending email", e); }
    }
}
