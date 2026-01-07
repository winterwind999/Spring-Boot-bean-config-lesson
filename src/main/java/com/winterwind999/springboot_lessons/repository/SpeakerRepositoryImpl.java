package com.winterwind999.springboot_lessons.repository;

import com.winterwind999.springboot_lessons.model.Speaker;

import java.util.List;

public class SpeakerRepositoryImpl implements SpeakerRepository {
    @Override
    public List<Speaker> findAll() {
        return List.of();
    }
}
