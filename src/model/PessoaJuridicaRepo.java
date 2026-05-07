package model;

import java.io.*;
import java.util.ArrayList;

public class PessoaJuridicaRepo {
    private ArrayList<PessoaJuridica> lista = new ArrayList<>();

    public void inserir(PessoaJuridica p) {
        lista.add(p);
    }

    public void alterar(PessoaJuridica p) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == p.getId()) {
                lista.set(i, p);
                return;
            }
        }
    }

    public void excluir(int id) {
        lista.removeIf(p -> p.getId() == id);
    }

    public PessoaJuridica obter(int id) {
        for (PessoaJuridica p : lista) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public ArrayList<PessoaJuridica> obterTodos() {
        return lista;
    }

    public void persistir(String arquivo) throws Exception {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo));
        oos.writeObject(lista);
        oos.close();
    }

    public void recuperar(String arquivo) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo));
        lista = (ArrayList<PessoaJuridica>) ois.readObject();
        ois.close();
    }
}