package com.marvellous.WithDependancyInjection;

import org.springframework.stereotype.Component;

@Component
public class HDD
{
    public String GetHDD()
    {
        return "HardDisk of 512 GB";
    }
}
