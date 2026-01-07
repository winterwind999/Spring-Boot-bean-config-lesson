package com.winterwind999.springboot_lessons;

import com.winterwind999.springboot_lessons.service.SpeakerService;
import com.winterwind999.springboot_lessons.service.SpeakerServiceImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringbootLessonsApplication {

	public static void main(String[] args) {

//        SpringApplication.run(SpringbootLessonsApplication.class, args);

        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");

//        SpeakerService speakerService = new SpeakerServiceImpl();
        SpeakerService speakerService = applicationContext.getBean("speakerService", SpeakerService.class);

        System.out.println(speakerService.findAll());
	}
}
