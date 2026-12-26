package com.calculator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ScientificCalculator extends Application {
    private final TextField display = new TextField();
    private double first = 0;
    private String op = "";
    private boolean fresh = true;

    public void start(Stage stage) {
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setPrefHeight(60);
        display.setStyle("-fx-font-size: 24px;");

        GridPane grid = new GridPane();
        grid.setHgap(6); grid.setVgap(6); grid.setPadding(new Insets(10));

        String[] keys = {"sin","cos","tan","log","ln","√","x²","xʸ","%","C",
                         "7","8","9","÷","⌫","4","5","6","×","!",
                         "1","2","3","-","(", "0",".",")","=","+"};

        for (int i=0;i<keys.length;i++) {
            String key=keys[i];
            Button b=new Button(key);
            b.setPrefSize(70,55);
            b.setStyle("-fx-font-size: 16px;");
            b.setOnAction(e -> press(key));
            grid.add(b,i%5,i/5);
        }

        BorderPane root=new BorderPane();
        root.setTop(display); root.setCenter(grid);
        BorderPane.setMargin(display,new Insets(10));
        stage.setTitle("Scientific Calculator");
        stage.setScene(new Scene(root,390,510));
        stage.show();
    }

    private void press(String s) {
        try {
            if (s.matches("\\d") || s.equals(".")) {
                if (fresh) { display.clear(); fresh=false; }
                if (s.equals(".") && display.getText().contains(".")) return;
                display.appendText(s); return;
            }
            if (s.equals("C")) { display.clear(); first=0; op=""; fresh=true; return; }
            if (s.equals("⌫")) {
                String x=display.getText();
                if(!x.isEmpty()) display.setText(x.substring(0,x.length()-1));
                return;
            }
            if (s.equals("=")) { calculate(); return; }
            if (s.equals("sin")||s.equals("cos")||s.equals("tan")||s.equals("log")||
                s.equals("ln")||s.equals("√")||s.equals("x²")||s.equals("!")) {
                scientific(s); return;
            }
            if (s.equals("%")) {
                if(!display.getText().isEmpty()) display.setText(fmt(Double.parseDouble(display.getText())/100));
                return;
            }
            if (s.equals("xʸ")||s.equals("+")||s.equals("-")||s.equals("×")||s.equals("÷")) {
                if(!display.getText().isEmpty()) {
                    first=Double.parseDouble(display.getText()); op=s; fresh=true;
                }
            }
        } catch(Exception e) { display.setText("Error"); fresh=true; }
    }

    private void calculate() {
        if(op.isEmpty()||display.getText().isEmpty()) return;
        double second=Double.parseDouble(display.getText()), result;
        switch(op) {
            case "+" -> result=first+second;
            case "-" -> result=first-second;
            case "×" -> result=first*second;
            case "÷" -> { if(second==0) throw new ArithmeticException(); result=first/second; }
            case "xʸ" -> result=Math.pow(first,second);
            default -> { return; }
        }
        display.setText(fmt(result)); op=""; fresh=true;
    }

    private void scientific(String s) {
        if(display.getText().isEmpty()) return;
        double x=Double.parseDouble(display.getText()), r;
        switch(s) {
            case "sin" -> r=Math.sin(Math.toRadians(x));
            case "cos" -> r=Math.cos(Math.toRadians(x));
            case "tan" -> r=Math.tan(Math.toRadians(x));
            case "log" -> r=Math.log10(x);
            case "ln" -> r=Math.log(x);
            case "√" -> r=Math.sqrt(x);
            case "x²" -> r=x*x;
            case "!" -> r=factorial((int)x);
            default -> { return; }
        }
        display.setText(fmt(r)); fresh=true;
    }

    private double factorial(int n) {
        if(n<0||n>170) throw new IllegalArgumentException();
        double r=1; for(int i=2;i<=n;i++) r*=i; return r;
    }

    private String fmt(double x) {
        return x==(long)x ? String.valueOf((long)x) : String.valueOf(x);
    }

    public static void main(String[] args) { launch(args); }
}
