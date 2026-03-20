package com.template;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication(scanBasePackages = {"com.ruoyi", "com.template"},exclude = { DataSourceAutoConfiguration.class })
public class StoreStarter
{
    public static void main(String[] args)
    {
        SpringApplication.run(StoreStarter.class, args);
        System.out.println(" ___ _   _  ___ ___ ___ ___ ___ \n" +
                "/ __| | | |/ __/ __| __/ __/ __|\n" +
                "\\__ \\ |_| | (_| (__| _|\\__ \\__ \\\n" +
                "|___/\\___/ \\___\\___|___|___/___/\n");
    }
}