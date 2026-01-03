package org.example.pres;

import org.example.dao.IDaoImplV1;
import org.example.metier.IMetier;
import org.example.metier.IMetierImplV1;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext
                        ("org.example.ext","org.example.metier");
IMetier bean = context.getBean(IMetier.class);
bean.getCulcul();
    }
}
