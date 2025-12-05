package com.hero;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LibraryGUI extends JFrame {
    private Library library;
    private JTextArea displayArea;
    private JTextField titleField;
    private JTextField authorField;

    public LibraryGUI() {
        library = new Library();

        // Set up the frame
        setTitle("Library Management");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create display area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.CENTER);

        // Create input fields and buttons
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2));

        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        add(inputPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2));

        JButton addButton = new JButton("Add Book");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addBook();
            }
        });
        buttonPanel.add(addButton);

        JButton removeButton = new JButton("Remove Book");
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeBook();
            }
        });
        buttonPanel.add(removeButton);

        JButton checkoutButton = new JButton("Check Out Book");
        checkoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkOutBook();
            }
        });
        buttonPanel.add(checkoutButton);

        JButton returnButton = new JButton("Return Book");
        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                returnBook();
            }
        });
        buttonPanel.add(returnButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addBook() {
        String title = titleField.getText();
        String author = authorField.getText();
        if (!title.isEmpty() && !author.isEmpty()) {
            library.addBook(new Book(title, author));
            displayLibrary();
            titleField.setText("");
            authorField.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please enter both title and author.");
        }
    }

    private void removeBook() {
        String title = titleField.getText();
        if (!title.isEmpty()) {
            library.removeBook(title);
            displayLibrary();
            titleField.setText("");
            authorField.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please enter the title.");
        }
    }

    private void checkOutBook() {
        String title = titleField.getText();
        if (!title.isEmpty()) {
            library.checkOutBook(title);
            displayLibrary();
            titleField.setText("");
            authorField.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please enter the title.");
        }
    }

    private void returnBook() {
        String title = titleField.getText();
        if (!title.isEmpty()) {
            library.returnBook(title);
            displayLibrary();
            titleField.setText("");
            authorField.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Please enter the title.");
        }
    }

    private void displayLibrary() {
        displayArea.setText("");
        Book[] books = library.getBooksArray();
        if (books.length == 0) {
            displayArea.setText("No books available.");
        } else {
            for (Book book : books) {
                displayArea.append(book + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LibraryGUI().setVisible(true);
            }
        });
    }
}



