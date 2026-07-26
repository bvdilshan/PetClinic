package com.clinic.petclinic.service;

import com.clinic.petclinic.dto.OwnerDTO;
import com.clinic.petclinic.model.Owner;
import com.clinic.petclinic.repo.OwnerRepo;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class OwnerService {
    @Autowired
    private OwnerRepo ownerRepo;
    @Autowired
    private ModelMapper modelMapper;

    public List<OwnerDTO> getAllOwners(){
        List<Owner>ownerList = ownerRepo.findAll();
        return modelMapper.map(ownerList, new TypeToken<List<OwnerDTO>>(){}.getType());

    }
    public OwnerDTO saveOwner(OwnerDTO ownerDTO){
        ownerRepo.save(modelMapper.map(ownerDTO,Owner.class));
        return ownerDTO;

    }
    public OwnerDTO updateOwner(OwnerDTO ownerDTO) {
        ownerRepo.save(modelMapper.map(ownerDTO, Owner.class));
        return ownerDTO;
    }
    public String deleteOwner(OwnerDTO ownerDTO) {
        ownerRepo.delete(modelMapper.map(ownerDTO, Owner.class));
        return "Owner Delete Successfully!";
    }
}
