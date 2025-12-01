package org.example.projetofinal.dao;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.projetofinal.model.Produto;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    private static final String CAMINHO = "dados/estoque.json";
    private static final Gson gson = new Gson();

    public static void salvar(List<Produto> produtos) {
        try {

            File arquivo = new File(CAMINHO);

            arquivo.getParentFile().mkdirs();

            if (!arquivo.exists()) {
                arquivo.createNewFile();
            }

            FileWriter writer = new FileWriter(arquivo);
            gson.toJson(produtos, writer);
            writer.flush();
            writer.close();

            System.out.println("✅ JSON SALVO EM: " + arquivo.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("❌ ERRO AO SALVAR JSON");
            e.printStackTrace();
        }
    }

    public static List<Produto> listar() {
        try {

            File arquivo = new File(CAMINHO);

            if (!arquivo.exists()) {
                return new ArrayList<>();
            }

            FileReader reader = new FileReader(arquivo);

            Type tipoLista = new TypeToken<List<Produto>>() {}.getType();
            List<Produto> lista = gson.fromJson(reader, tipoLista);

            return lista != null ? lista : new ArrayList<>();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
