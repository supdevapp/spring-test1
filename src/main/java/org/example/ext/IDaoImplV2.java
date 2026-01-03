package org.example.ext;

import org.example.dao.IDao;
import org.springframework.stereotype.Repository;

@Repository
public class IDaoImplV2 implements IDao {
    @Override
    public double getData() {
        System.out.println("data base web service");
        return 45;
    }
}
