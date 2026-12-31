package com.hamze.reactive.lab.project.reactor;

import reactor.core.publisher.Flux;

public class ReactiveTest {
    static void main() {
        Flux<String> nameFlux = Flux.just("john","Doe","Hamze","Milad").log();
        nameFlux.subscribe();
    }
}
