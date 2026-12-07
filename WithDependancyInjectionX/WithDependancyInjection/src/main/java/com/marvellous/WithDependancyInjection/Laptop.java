package com.marvellous.WithDependancyInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop
{
    @Autowired
    public HDD hobj;
    @Autowired
    public RAM robj;

    @GetMapping("PurchaseLaptop")
    public String GetLaptop()
    {
        String str1 = hobj.GetHDD();
        String str2 = robj.GetRAM();
        return "laptop conatains" + str1 + "and" + str2;
    }

}
