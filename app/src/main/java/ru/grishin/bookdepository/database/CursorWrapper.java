package ru.grishin.bookdepository.database;

import android.database.Cursor;

import java.util.Date;
import java.util.UUID;

import ru.grishin.bookdepository.Book;
import ru.grishin.bookdepository.database.BookDbSchema.BookTable;

public class CursorWrapper extends android.database.CursorWrapper {

    public CursorWrapper(Cursor cursor) {
        super(cursor);
    }

    public Book getBook() {
        String uuidString = getString(getColumnIndex(BookTable.Cols.UUID));
        String title = getString(getColumnIndex(BookTable.Cols.TITLE));
        long date = getLong(getColumnIndex(BookTable.Cols.DATE));
        int isReaded = getInt(getColumnIndex(BookTable.Cols.READED));

        Book book = new Book(UUID.fromString(uuidString));
        book.setTitle(title);
        book.setDate(new Date(date));
        book.setReaded(isReaded != 0);

        return book;
    }
}