package com.foo;

import dev.morphia.annotations.PostPersist;
import dev.morphia.annotations.PreLoad;
import org.bson.Document;

import java.util.Base64;

public class MyEntityListener {

    @PostPersist
    public void postPersist(Object entity, Document document) {
        return;
//        if (entity instanceof MyEntity) {
//            // Custom logic after persisting MyEntity
//            final MyEntity myEntity = (MyEntity) entity;
//            document.put("name", Base64.getEncoder().encodeToString(myEntity.getName().getBytes()));
//
//            // Custom logic after persisting ChildEntity
//            final SubEntity subEntity = myEntity.getSubEntity();
//            final String encodedName = Base64.getEncoder().encodeToString(subEntity.getName().getBytes());
//            Document cousinDoc = (Document) document.get("subEntity");
//            cousinDoc.put("name", encodedName);
//        }
    }

    @PreLoad
    public void preLoad(Object entity, Document document) {
        return;
//        if (entity instanceof MyEntity) {
//            String decodedName = new String(Base64.getDecoder().decode((String) document.get("name")));
//            document.put("name", decodedName);
//
//            // Custom logic before loading ChildEntity
//            Document subEntityDoc = (Document) document.get("subEntity");
//            String decodedSubEntityName = new String(Base64.getDecoder().decode((String) subEntityDoc.get("name")));
//            subEntityDoc.put("name", decodedSubEntityName);
//        }
    }
}
