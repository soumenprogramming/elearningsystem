package com.soumenprogramming.elearningsystem.repository;

import org.springframework.data.repository.CrudRepository;
import java.util.List;
import com.soumenprogramming.elearningsystem.model.Chapter;

public interface ChapterRepository extends CrudRepository<Chapter, Integer>
{
	public List<Chapter> findByCoursename(String Coursename);
	
}

