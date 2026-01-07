package com.winterwind999.springboot_lessons.repository;

import com.winterwind999.springboot_lessons.model.Speaker;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("speakerRepository")
public class HibernateSpeakerRepositoryImpl implements SpeakerRepository {
    @Override
    public List<Speaker> findAll() {
        return List.of();
    }
}
