package com.steven_udemy;

public interface Subscriber <T>{

    void onNext(T next);

    String getName();

}
