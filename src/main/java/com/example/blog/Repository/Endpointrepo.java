package com.example.blog.Repository;

import com.example.blog.Entity.CrudEntity;
import org.springframework.data.jpa.repository.JpaRepository;



    public interface Endpointrepo extends JpaRepository<CrudEntity, Long>{

    }
