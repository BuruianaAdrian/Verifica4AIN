package com.example.verifica_buruianaadrian.controller;

import com.example.verifica_buruianaadrian.model.Biblioteca;
import com.example.verifica_buruianaadrian.model.ComparatorTitolo;
import com.example.verifica_buruianaadrian.model.Libro;
import com.example.verifica_buruianaadrian.model.Scaffale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HelloController {
    @FXML
    public TextField ISBN;
    @FXML
    public ComboBox<Scaffale> boxScaffale;
    @FXML
    public ComboBox<Integer> boxPiano;
    @FXML
    public TextArea textArea;
    @FXML
    public Button oISBN;
    @FXML
    public Button titolo;
    @FXML
    public Button posizione;

    ArrayList<Scaffale> listScaffali;
    ArrayList<Libro> listlibri;
    Biblioteca biblioteca = new Biblioteca();

    public void initialize(){
        listScaffali = new ArrayList<>();
        listlibri= new ArrayList<>();

        Scaffale scaffale1 = new Scaffale("1111", 1);
        listScaffali.add(scaffale1);
        Scaffale scaffale2 = new Scaffale("2222", 2);
        listScaffali.add(scaffale2);
        Scaffale scaffale3 = new Scaffale("3333", 3);
        listScaffali.add(scaffale3);


        Libro libro1 = new Libro("12345", "a1", "Tommy", "mr");
        listlibri.add(libro1);
        Libro libro2 = new Libro("123456", "a2", "Joel", "tl");
        listlibri.add(libro2);
        Libro libro3 = new Libro("1234567", "a3", "Ellie", "sr");
        listlibri.add(libro3);

        biblioteca.setListalibri(listlibri);
        biblioteca.setListascaffale(listScaffali);

        boxScaffale.getItems().addAll(listScaffali);

        for(Scaffale a: listScaffali){
            boxPiano.getItems().add(a.getPiano());
        }
    }
    public Libro controlloCodice(String codiceISBN){
        for(Libro a : listlibri){
            if(codiceISBN.equals(a.getCodiceISBN())){
                return a;
            }
        }
        return null;
    }
    public void mostraTextArea(String risultato){
        textArea.setText(risultato);
    }

    public void assegna(){
        String ISBN1 = ISBN.getText();
        Libro libro = controlloCodice(ISBN1);
        if(libro == null){
            textArea.setText("Codice sbagliato");
        }else{
            Integer piano = boxPiano.getValue();
            Scaffale scaffale = boxScaffale.getValue();
            if(piano == null || scaffale == null){
                mostraTextArea("Errore:Inserisci scaffale e piano");
            }else{
                libro.setNumeroPiano(piano);
                libro.setScaffale(scaffale);

                mostraTextArea(libro.toString());
            }
        }
    }
    public List<Libro> ordinamentoPerTitolo(){
        List<Libro> ordinamento = new ArrayList<>(listlibri);
        Collections.sort(ordinamento, new ComparatorTitolo());
        return ordinamento;
    }
    public void stampaOrdinamento(){
        String risultato = "";
        List<Libro> lista;

        if(titolo.isPressed()){
            //lista = biblioteca.ordinamentoPerTitolo();

        }
    }


}