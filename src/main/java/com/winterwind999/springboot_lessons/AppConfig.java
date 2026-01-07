package com.winterwind999.springboot_lessons;

import com.winterwind999.springboot_lessons.repository.HibernateSpeakerRepositoryImpl;
import com.winterwind999.springboot_lessons.repository.SpeakerRepository;
import com.winterwind999.springboot_lessons.service.SpeakerService;
import com.winterwind999.springboot_lessons.service.SpeakerServiceImpl;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan({"com.winterwind999"})
public class AppConfig {
    /*
    @Bean()
    @Scope(value = BeanDefinition.SCOPE_SINGLETON)
    public SpeakerService getSpeakerService() {
        // Setter Injection
        SpeakerServiceImpl speakerService = new SpeakerServiceImpl();
//        speakerService.setSpeakerRepository(getSpeakerRepository());
//        return speakerService;

        // Constructor Injection
        return new SpeakerServiceImpl(getSpeakerRepository());
    }
    */

    /*
    @Bean(name = "speakerRepository")
    public SpeakerRepository getSpeakerRepository() {
        return new HibernateSpeakerRepositoryImpl();
    }
     */
}
