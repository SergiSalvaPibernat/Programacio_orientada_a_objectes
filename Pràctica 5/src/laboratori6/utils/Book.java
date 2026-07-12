/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package laboratori6.utils;

/**
 *
 * @author Sergi
 */
public class Book {
    private String name;
    private String author;
    private String isbn;

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return "Book{" + "name=" + name + ", author=" + author + ", isbn=" + isbn + '}';
    }
    
    
}
