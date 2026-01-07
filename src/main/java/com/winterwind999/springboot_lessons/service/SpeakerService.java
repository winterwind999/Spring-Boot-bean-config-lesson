package com.winterwind999.springboot_lessons.service;

import com.winterwind999.springboot_lessons.model.Speaker;

import java.util.List;

public interface SpeakerService {
    List<Speaker> findAll();
}
