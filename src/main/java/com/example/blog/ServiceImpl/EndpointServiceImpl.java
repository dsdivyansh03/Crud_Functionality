package com.example.blog.ServiceImpl;

import com.example.blog.Entity.CrudEntity;
import com.example.blog.Repository.Endpointrepo;
import com.example.blog.Service.endpointService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EndpointServiceImpl implements endpointService {

    @Autowired
    private Endpointrepo endpointrepo;


    @Override
    public List<CrudEntity> getAllEndPoint() {
        return endpointrepo.findAll();
    }

    @Override
    public CrudEntity createEndPoint(CrudEntity crudEntity) {
        return endpointrepo.save(crudEntity);
    }

    @Override
    public boolean deleteEndpoint(Long id) {
        List<CrudEntity> crudEntityList = endpointrepo.findAll();

        boolean exists = crudEntityList.stream().anyMatch(obj -> obj.getId().equals(id));

        if (exists) {
            endpointrepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public CrudEntity updateEndpoint(Long id, CrudEntity crudEntity) {
        return endpointrepo.findById(id).map(existingendpoint -> {
            existingendpoint.setName(crudEntity.getName());
            existingendpoint.setDesignation(crudEntity.getDesignation());
            existingendpoint.setPhone_number(crudEntity.getPhone_number());
//            existingendpoint.setEmail(crudEntity.getEmail());
            return endpointrepo.save(existingendpoint);
        }).orElse(null);
    }
}
