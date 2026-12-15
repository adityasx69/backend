package me.adityasaraswat;

import me.adityasaraswat.classes.Man;
import me.adityasaraswat.classes.Person;
import me.adityasaraswat.classes.PersonInvocationHandler;

import java.lang.reflect.Proxy;

public class Main {
    public static void main(String[] args) {

        Man mohan  = new Man("Mohan",30,"Delhi","India");
        ClassLoader mohanClassLoader = mohan.getClass().getClassLoader();
        Class[] interfaces = mohan.getClass().getInterfaces();
        Person proxyMohan = (Person) Proxy.newProxyInstance(mohanClassLoader,interfaces, new PersonInvocationHandler(mohan));
        proxyMohan.introduce(mohan.getName());

    }
}