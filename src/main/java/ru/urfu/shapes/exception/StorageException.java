package ru.urfu.shapes.exception;

// ошибка чтения или записи файла с фигурами
public class StorageException extends Exception {

    public StorageException(String message, Throwable cause) {
        super(message, cause);
    }
}
