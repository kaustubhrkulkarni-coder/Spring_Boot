package com.marvellous.WithDependancyInjection;

import org.springframework.stereotype.Component;

@Component
public class RAM
{
    public String GetRAM()
    {
        return "RAM of 8 GB";
    }
}
