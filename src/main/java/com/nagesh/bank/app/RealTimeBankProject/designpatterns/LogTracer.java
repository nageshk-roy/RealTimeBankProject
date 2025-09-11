package com.nagesh.bank.app.RealTimeBankProject.designpatterns;

public class LogTracer {

    private static LogTracer logTracer;
    private LogTracer() {}

    public static LogTracer getInstance() {
        if (logTracer == null) {
            logTracer = new LogTracer();
        }
        return logTracer;
    }
    public void  log(String message) {

        System.out.println(message);
    }
}
