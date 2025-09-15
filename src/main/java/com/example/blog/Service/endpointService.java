package com.example.blog.Service;

import com.example.blog.Entity.CrudEntity;

import java.util.List;

public interface endpointService {

    List<CrudEntity> getAllEndPoint();
    CrudEntity createEndPoint(CrudEntity crudEntity);

    boolean deleteEndpoint(Long id);

    CrudEntity updateEndpoint(Long id, CrudEntity updatedEndpoint);
}
