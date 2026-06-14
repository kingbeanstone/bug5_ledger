package com.example.channel;

interface IEndpoint {
    oneway void start();
    void exchange();
}
