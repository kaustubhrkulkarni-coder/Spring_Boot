package com.marvellous.WithDependancyInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop
{

    public HDD hobj;
    public RAM robj;

    @Autowired
    public Laptop(HDD h, RAM r)

    {
        this.hobj = h;
        this.robj = r;

    }

    @GetMapping("PurchaseLaptop")
    public String GetLaptop()
    {
        String str1 = hobj.GetHDD();
        String str2 = robj.GetRAM();
        return "laptop conatains" + str1 + "and" + str2;
    }

}
