package com.steven_udemy;

import lombok.extern.java.Log;

import java.util.LinkedList;
import java.util.List;

@Log
public class ReactiveStream <T>{ //Observable o publisher

    private final List<Subscriber<T>> subscribers = new LinkedList<>(); //Una linkedList es mas eficiente que un ArrayList para agregar y eliminar elementos

    public ReactiveStream<T> subscribe(Subscriber<T> subscriber){
        this.subscribers.add(subscriber);
        log.info("[Subscribe]" + subscriber.getName());
        //patron chain
        return this; /*
        Devuelve este ReactiveStream que en el ejemplo fue creado en Main
        Permite que se pueda hacer stream.subscribe(sub1).subscribe(sub2) etc.
        */
    }

    public void unsubscribe(Subscriber<T> subscriber){
        this.subscribers.remove(subscriber);
        log.info("[Unsubscribe]" + subscriber.getName());
    }

    public void emit(T value){
        this.subscribers.forEach(sub -> sub.onNext(value)); ///notifica a todos los suscriptores a traves del metodo onNext
    }
}
