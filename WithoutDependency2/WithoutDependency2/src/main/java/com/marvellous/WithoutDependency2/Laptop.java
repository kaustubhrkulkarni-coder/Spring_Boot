package com.marvellous.WithoutDependency2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop
{
    public HardDisk hobj;
    public RAM robj;
    public Laptop()
    {
        this.hobj = new HardDisk();
        this.robj = new RAM();
    }
    @GetMapping("Laptop")
    public String GetLaptop()
    {
        return " This laptop contain " + hobj.GetHardDisk() + " and " + robj.GetRAM();
    }
}
