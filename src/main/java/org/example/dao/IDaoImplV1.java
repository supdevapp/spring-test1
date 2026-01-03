package org.example.dao;

import org.springframework.stereotype.Repository;

@Repository
public class IDaoImplV1 implements IDao {
    @Override
    public double getData() {
        System.out.println("data base local");
        return 33;
    }
}
