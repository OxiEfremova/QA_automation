package org.example;

class MyArraySizeException extends Exception {
    public MyArraySizeException(String message) {
        super(message);   // передаём сообщение в родительский Exception
    }

}