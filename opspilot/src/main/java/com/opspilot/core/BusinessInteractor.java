package com.opspilot.core;

public abstract class BusinessInteractor<TPort,TCmd> {
    public abstract TPort execute(TCmd cmd);
}
