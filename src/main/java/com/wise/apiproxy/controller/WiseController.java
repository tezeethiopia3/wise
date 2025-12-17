package com.wise.apiproxy.controller;

import com.wise.apiproxy.service.WiseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/wise")
public class WiseController {
    Logger logger= LoggerFactory.getLogger(WiseController.class);
    @Autowired
    WiseService wiseService;
    @GetMapping("/wisememberinfo/{id}/{extref}")
    public Object RetrieveWisecontroller(@PathVariable("id") String id, @PathVariable("extref") String extref) {
        logger.trace("inside RetrieveWisecontroller===");
        System.out.println("inside RetrieveWisecontroller===");
        return wiseService.retrieveAndSave(id,extref);
    }
    @GetMapping("/test")
    public String getStringFUnction()
    {
        return "the system is working";
    }

}
