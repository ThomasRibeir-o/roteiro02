/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.roteiro02.classes;

/**
 *
 * @author thommy
 */
public class Loyalty {
    // Atributo para armazenar os score acumulados pelo passageiro
    private int score;

    public Loyalty() {
        this.score = 0; // Todos os passageiros começam sem score
    }

    // Método para adicionar score ao saldo do passageiro
    public void addScore(int score) {
       this.score += score;//aqui tinha um if score atual >0 mas se a pessoa tem 0 score ela tbm ganha
    }

    // Método para verificar o saldo atual de score
    public int getTotalScore() {
        return score;
    }

    // Método para resgatar score (opcional, dependendo dos requisitos)
    public boolean redeemScore(int redemptionScore) {
        if (redemptionScore <= 0 || redemptionScore > this.score) {
            // Resgate inválido: quantidade negativa ou insuficiente de score
            return false;
        } else {
            // Reduz os score do saldo após o resgate
            this.score -= redemptionScore;
            return true;
        }
    }
}
