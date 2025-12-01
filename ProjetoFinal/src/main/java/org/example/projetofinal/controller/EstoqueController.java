    package org.example.projetofinal.controller;

    import javafx.collections.FXCollections;
    import javafx.collections.ObservableList;
    import javafx.fxml.FXML;
    import javafx.scene.control.TableColumn;
    import javafx.scene.control.TableView;
    import javafx.scene.control.TextField;
    import javafx.scene.control.cell.PropertyValueFactory;
    import org.example.projetofinal.dao.ProdutoDAO;
    import org.example.projetofinal.Main;
    import org.example.projetofinal.model.Produto;

    public class EstoqueController {

        @FXML private TextField txtCodigo;
        @FXML private TextField txtNome;
        @FXML private TextField txtQuantidadeCadastro;
        @FXML private TextField txtQuantidadeMovimento;

        @FXML private TableView<Produto> tabela;
        @FXML private TableColumn<Produto, String> colCodigo;
        @FXML private TableColumn<Produto, String> colNome;
        @FXML private TableColumn<Produto, Integer> colQuantidade;

        private ObservableList<Produto> lista = FXCollections.observableArrayList();

        @FXML
        public void initialize() {
            colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
            colQuantidade.setCellValueFactory(new PropertyValueFactory<>("quantidade"));

            lista.addAll(ProdutoDAO.listar());
            tabela.setItems(lista);
        }

        @FXML
        private void cadastrar() {
            try {
                String codigo = txtCodigo.getText();
                String nome = txtNome.getText();
                int quantidade = Integer.parseInt(txtQuantidadeCadastro.getText());

                Produto produto = new Produto(codigo, nome, quantidade);
                lista.add(produto);

                ProdutoDAO.salvar(lista);
                limparCampos();

            } catch (NumberFormatException e) {
                System.out.println("Quantidade inválida!");
            }
        }

        @FXML
        private void excluir() {
            Produto selecionado = tabela.getSelectionModel().getSelectedItem();

            if (selecionado != null) {
                lista.remove(selecionado);
                ProdutoDAO.salvar(lista);
            }
        }

        @FXML
        private void adicionarUnidades() {
            Produto selecionado = tabela.getSelectionModel().getSelectedItem();

            if (selecionado != null) {
                try {
                    int valor = Integer.parseInt(txtQuantidadeMovimento.getText());
                    selecionado.adicionarUnidades(valor);

                    tabela.refresh();
                    ProdutoDAO.salvar(lista);
                    txtQuantidadeMovimento.clear();

                } catch (NumberFormatException e) {
                    System.out.println("Digite um número válido!");
                }
            }
        }

        @FXML
        private void retirarUnidades() {
            Produto selecionado = tabela.getSelectionModel().getSelectedItem();

            if (selecionado != null) {
                try {
                    int valor = Integer.parseInt(txtQuantidadeMovimento.getText());

                    if (valor <= selecionado.getQuantidade()) {
                        selecionado.retirarUnidades(valor);

                        tabela.refresh();
                        ProdutoDAO.salvar(lista);
                        txtQuantidadeMovimento.clear();
                    } else {
                        System.out.println("Estoque insuficiente!");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Digite um número válido!");
                }
            }
        }

        @FXML
        private void abrirGrafico() {
            try {
                Main.trocarTela("Grafico.fxml");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void limparCampos() {
            txtCodigo.clear();
            txtNome.clear();
            txtQuantidadeCadastro.clear();
            txtQuantidadeMovimento.clear();
        }
    }