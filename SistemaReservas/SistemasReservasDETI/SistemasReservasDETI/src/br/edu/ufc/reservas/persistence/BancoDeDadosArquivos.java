package br.edu.ufc.reservas.persistence;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.nio.charset.StandardCharsets;

public class BancoDeDadosArquivos {
    private static final String DIR = "dados";

    public static void salvarLinha(String arquivo, String linha) throws IOException {
        Path path = Paths.get(DIR, arquivo);
        if (Files.notExists(path.getParent())) Files.createDirectories(path.getParent());
        // Append mode para adicionar ao final do arquivo
        Files.write(path, Collections.singletonList(linha), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static List<String> lerLinhas(String arquivo) {
        Path path = Paths.get(DIR, arquivo);
        try {
            if (Files.exists(path)) return Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}