package zerocode.lk.vehicle.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import zerocode.lk.vehicle.controller.request.BrandRequest;
import zerocode.lk.vehicle.model.Brand;
import zerocode.lk.vehicle.repository.BrandRepository;
import zerocode.lk.vehicle.service.BrandService;

@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandRepository brandRepository;

    @Override
    public void create(BrandRequest request) {
        System.out.println(request.getName());

        Brand brand = new Brand();
        brand.setName(request.getName());
        brandRepository.save(brand);

    }
}
