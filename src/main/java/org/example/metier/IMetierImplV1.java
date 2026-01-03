package org.example.metier;

import org.example.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.beans.ConstructorProperties;

@Service("metier")
public class IMetierImplV1 implements IMetier {

private IDao iDao;
    public IMetierImplV1( IDao id){
        this.iDao = id ;
    }
    @Override
    public void getCulcul() {
        double res = iDao.getData()*2 ;

System.out.println(res);
    }
}
