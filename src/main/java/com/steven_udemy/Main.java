package com.steven_udemy;


import lombok.extern.java.Log;

@Log
public class Main {
    public static void main(String[] args) {

        //Se crean los publishers
        final ReactiveStream<String> stringStream = new ReactiveStream<>(); //publisher de String
        final ReactiveStream<Integer> intStream = new ReactiveStream<>(); //publisher de Integer

        final String subsName1 = "Subscriber1";
        final String subsName2 = "Subscriber2";
        final String subsName3 = "Subscriber2";
        final String subsName4 = "Subscriber2";

        //Se crean los suscriptores
        final Subscriber<String> strSubs1 = new SubscriberImpl<>( //Subscriber de String
                str -> "Length: " + str.length(), //function
                subsName1  //name
        );

        final Subscriber<String> strSubs2 = new SubscriberImpl<>( //Subscriber de String
                String::toUpperCase,
                subsName2
        );

        final Subscriber<Integer> intSubs1 = new SubscriberImpl<>( //Subscriber de Integer
                num -> "value: " + num,
                subsName3
        );

        final Subscriber<Integer> intSubs2 = new SubscriberImpl<>( //Subscriber de Integer
                num -> "Square: " + (num * num),
                subsName4
        );

        stringStream
                .subscribe(strSubs1)
                .subscribe(strSubs2); //Se puede llamar dos veces al metodo subscribe por el patron chain que retorna this en el metodo subscribe

        intStream
                .subscribe(intSubs1)
                .subscribe(intSubs2); //Se puede llamar dos veces al metodo subscribe por el patron chain que retorna this en el metodo subscribe

        log.info("--- Emitting values to String Stream ---");
        stringStream.emit("Hello World");
        stringStream.emit("this is a subscriber");
        stringStream.emit("debuggeando ideas");

        log.info( "--- Emitting values to Integer Stream ---");
        intStream.emit(5);
        intStream.emit(10);
        intStream.emit(3000);

        stringStream.unsubscribe(strSubs1);
        intStream.unsubscribe(intSubs1);
        intStream.unsubscribe(intSubs2);

        intStream.emit(2);
        stringStream.emit("finishing");

    }
}