package com.example.spring_sample.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.spring_sample.entity.TestEntity;

@Repository
public class TestRepository {
  
  public List<TestEntity> selectAll() {
    List<TestEntity> entities = new ArrayList<TestEntity>();
    // DBからデータを全件持ってきてリストで返す。
    // ここではテストとして手動でセット。
    entities.add( new TestEntity( 1, "Memo1" ) );
    entities.add( new TestEntity( 2, "Memo2" ) );
    entities.add( new TestEntity( 3, "Memo3" ) );

    return entities;
    
  }

}
