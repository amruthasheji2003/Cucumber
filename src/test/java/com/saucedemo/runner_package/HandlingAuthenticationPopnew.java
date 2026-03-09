package com.saucedemo.runner_package;

import org.openqa.selenium.Credentials;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.URI;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class HandlingAuthenticationPopnew {
    public static void main(String[] args) {
        WebDriver driver =new ChromeDriver();
        HasAuthentication authentication=(HasAuthentication) driver;
        authentication.register( new Supplier<Credentials>()
        {
            @Override
            public Credentials get()
            {
                return  new UsernameAndPassword("admin","admin");//THOS REGISTER METHOD IT WILL ALWAYS SEND NEW REGISTATION LINK SO THERE WIL BENO AUTENTICATION POPUO
            }

        });
        driver.get("https://the-internet.herokuapp.com/basic_auth");
    }
}
//functiional interface ,marker interface,HOW TO HANDLE PASSWORD POPUP

