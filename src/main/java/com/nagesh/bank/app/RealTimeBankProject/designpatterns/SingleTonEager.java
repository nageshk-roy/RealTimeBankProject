package com.nagesh.bank.app.RealTimeBankProject.designpatterns;

public class SingleTonEager {
//✅ Simple & thread-safe.
//❌ Object created even if not used (memory waste).
    private static final SingleTonEager singleTonEager=new SingleTonEager();

    public SingleTonEager(){
        
    }
    public static SingleTonEager getInstance(){
        return singleTonEager;
    }
}
