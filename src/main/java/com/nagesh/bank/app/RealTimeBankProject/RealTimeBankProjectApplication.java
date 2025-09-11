package com.nagesh.bank.app.RealTimeBankProject;

import com.nagesh.bank.app.RealTimeBankProject.designpatterns.LogTracer;
import com.nagesh.bank.app.RealTimeBankProject.designpatterns.SingleTonEager;
import com.nagesh.bank.app.RealTimeBankProject.designpatterns.SingleTonLazyClass;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.concurrent.CompletableFuture;

@SpringBootApplication
@EnableScheduling
public class RealTimeBankProjectApplication implements CommandLineRunner {



    @PostConstruct
    void postConstructorMethod (){
        SingleTonEager eager1 = SingleTonEager.getInstance();
        System.out.println("eager1 = " + eager1.hashCode());
        SingleTonLazyClass singleTonLazyClass1=SingleTonLazyClass.getInstance();
        System.out.println("singleTonLazyClass1 = " + singleTonLazyClass1.hashCode());
        LogTracer logTrace=LogTracer.getInstance();
        logTrace.log("Value::::"+logTrace.hashCode()+"");


    }


	public static void main(String[] args) {

         SpringApplication.run(RealTimeBankProjectApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        SingleTonEager eager2 = SingleTonEager.getInstance();
        System.out.println("eager2 = " + eager2.hashCode());
        SingleTonLazyClass singleTonLazyClass2=SingleTonLazyClass.getInstance();
        System.out.println("singleTonLazyClass2 = " + singleTonLazyClass2.hashCode());



    }
}
