package zerocode.lk.vehicle.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import zerocode.lk.vehicle.controller.request.BrandRequest;
import zerocode.lk.vehicle.service.BrandService;

@RestController
public class BrandController {

    @Autowired
    private BrandService brandService;

    @PostMapping(value = "/brands",headers = "x-Api-Version=v1")
    public void createBrand(@RequestBody BrandRequest brandRequest){
//        System.out.println("Create Brand");
//
//        System.out.println(brandRequest.getName());
        brandService.create(brandRequest);

    }

}
