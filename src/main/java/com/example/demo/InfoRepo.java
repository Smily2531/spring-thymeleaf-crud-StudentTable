package com.example.demo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface InfoRepo extends CrudRepository<InfoEntity, Integer> {
public List<InfoEntity> findByBranch(String branch);
List<InfoEntity> findByCity(String city);
List<InfoEntity> findByCollege(String college);
List<InfoEntity> findByName(String name);

}
