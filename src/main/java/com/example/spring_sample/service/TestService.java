package com.example.spring_sample.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.spring_sample.entity.TestEntity;
import com.example.spring_sample.repository.TestRepository;

@Service
public class TestService {
  
  private final TestRepository repo;
  
  public TestService( TestRepository repo ) {
    this.repo = repo;
  }
  
  public void writeData() {
    List<TestEntity> entities = repo.selectAll();
    // リポジトリから帰ってきたエンティティのリストの内容をファイルに書き出す。
    // ここではテストでコンソールに出力。
    for ( TestEntity entity: entities ) {
      System.out.println( "[ " + entity.getId() + ", " + entity.getMemo() + " ]" );
    }
    return;
  }
  
}
