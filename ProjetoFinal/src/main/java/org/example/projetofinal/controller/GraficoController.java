package org.example.projetofinal.controller;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import org.example.projetofinal.Main;
import org.example.projetofinal.dao.ProdutoDAO;
import org.example.projetofinal.model.Produto;

import java.util.List;

public class GraficoController {

    @FXML
    private BarChart<String, Number> grafico;

    @FXML
    public void initialize() {

        grafico.getData().clear();

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName("Quantidade em Estoque");

        List<Produto> produtos = ProdutoDAO.listar();

        for (Produto p : produtos) {
            serie.getData().add(
                    new XYChart.Data<>(p.getNome(), p.getQuantidade())
            );
        }

        grafico.getData().add(serie);
    }

    @FXML
    private void voltar() {
        try {
            Main.trocarTela("Estoque.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
