package com.steven_udemy;

import lombok.AllArgsConstructor;
import lombok.extern.java.Log;

import java.util.function.Function;
import java.util.stream.Stream;

@Log
@AllArgsConstructor
public class SubscriberImpl<T> implements Subscriber<T> {

    private final Function<T, String> mapper;  //Va a permitir operar una funcion lambda para lo que sea que se necesite

    private final String name;

    @Override
    public void onNext(T next) {
        /*var stream = Stream.of("Hello", "world");
        stream.map(String::toLowerCase);*/
        final var valueMapped = this.mapper.apply(next);
        log.info("[onNext] " + next);
        log.info("[mapped] " + valueMapped);
    }

    @Override
    public String getName() {
        return this.name;
    }
}
