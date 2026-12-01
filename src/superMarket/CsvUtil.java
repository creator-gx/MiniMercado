package superMarket;

import java.io.*;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvUtil {

    public static <T> void salvar(T[] objetos, String nomeArquivo, Class<T> entity) {
        File arquivo = new File(nomeArquivo);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        try (Writer writer = new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8)) {

            Field[] fields = camposDaClasse(entity);

            for (int i = 0; i < fields.length; i++) {
                writer.append(fields[i].getName());
                if (i < fields.length - 1)
                    writer.append(";");
            }
            writer.append("\n");

            for (T obj : objetos) {
                for (int i = 0; i < fields.length; i++) {
                    Object valor = fields[i].get(obj);
                    writer.append(String.valueOf(valor));
                    if (i < fields.length - 1)
                        writer.append(";");
                }
                writer.append("\n");
            }

        } catch (Exception e) {
            System.out.println("Erro ao salvar o arquivo " + nomeArquivo + ": " + e.getMessage());
        }
    }

    public static <T> T[] ler(String nomeArquivo, Class<T> entity) {
        List<T> lista = new ArrayList<>();
        File arquivo = new File(nomeArquivo);

        if (arquivo.exists()) {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {

                String header = reader.readLine();
                if (header != null) {
                    header = header.replace("﻿", "");
                    String[] nomesCampos = header.split(";");

                    String linha;
                    int numLinha = 1;
                    while ((linha = reader.readLine()) != null) {
                        numLinha++;
                        if (linha.trim().isEmpty())
                            continue;
                        try {
                            lista.add(criarObjeto(linha, nomesCampos, entity));
                        } catch (Exception e) {
                            System.out.println("Aviso: linha " + numLinha + " de " + nomeArquivo
                                    + " ignorada (dados inválidos).");
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("Erro ao ler o arquivo " + nomeArquivo + ": " + e.getMessage());
            }
        }

        T[] array = (T[]) Array.newInstance(entity, lista.size());
        return lista.toArray(array);
    }

    private static <T> T criarObjeto(String linha, String[] nomesCampos, Class<T> entity) throws Exception {
        String[] valores = linha.split(";", -1);
        T obj = entity.getDeclaredConstructor().newInstance();

        for (int i = 0; i < nomesCampos.length && i < valores.length; i++) {
            Field field;
            try {
                field = entity.getDeclaredField(nomesCampos[i].trim());
            } catch (NoSuchFieldException e) {
                continue;
            }
            field.setAccessible(true);

            Class<?> tipo = field.getType();
            String valor = valores[i].trim();

            if (tipo == int.class || tipo == Integer.class) {
                field.set(obj, Integer.parseInt(valor));
            } else if (tipo == double.class || tipo == Double.class) {
                field.set(obj, Double.parseDouble(valor.replace(",", ".")));
            } else if (tipo == boolean.class || tipo == Boolean.class) {
                field.set(obj, Boolean.parseBoolean(valor));
            } else {
                field.set(obj, valor);
            }
        }
        return obj;
    }
    private static Field[] camposDaClasse(Class<?> entity) {
        List<Field> campos = new ArrayList<>();
        for (Field f : entity.getDeclaredFields()) {
            if (!Modifier.isStatic(f.getModifiers())) {
                f.setAccessible(true);
                campos.add(f);
            }
        }
        return campos.toArray(new Field[0]);
    }
}
