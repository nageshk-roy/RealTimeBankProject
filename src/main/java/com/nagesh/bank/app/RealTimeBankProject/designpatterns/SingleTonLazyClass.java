package com.nagesh.bank.app.RealTimeBankProject.designpatterns;

public class SingleTonLazyClass {
//✅ Object created only when needed.
//❌ Not thread-safe (multiple threads may create multiple objects).
  private static SingleTonLazyClass singleTonLazyClass;


  private SingleTonLazyClass(){

  }
  public static SingleTonLazyClass getInstance(){
      if(singleTonLazyClass==null) {
           singleTonLazyClass = new SingleTonLazyClass();
      }
      return singleTonLazyClass;
  }

}


