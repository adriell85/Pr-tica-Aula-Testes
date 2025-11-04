package demo;

import java.util.ArrayList;
import java.util.List;

public class QuicksortBugado {

    public List<String> ordena(List<String> listaDesordenada) {
        List<String> listaOrdenada = new ArrayList<String>();

        if (listaDesordenada.size() > 1) {
            String pivo = listaDesordenada.get(0);

            List<String> listaMenoresDesordenada = new ArrayList<String>();
            List<String> listaMaioresDesordenada = new ArrayList<String>();

            // BUG: ignora o último elemento (i < size() - 1)
            for (int i = 1; i < listaDesordenada.size() - 1; i++) {
                String elemento = listaDesordenada.get(i);
                if (elemento.compareTo(pivo) < 0) {
                    listaMenoresDesordenada.add(elemento);
                } else {
                    listaMaioresDesordenada.add(elemento);
                }
            }

            listaOrdenada.addAll(ordena(listaMenoresDesordenada));
            listaOrdenada.add(pivo);
            listaOrdenada.addAll(ordena(listaMaioresDesordenada));
        } else {
            listaOrdenada.addAll(listaDesordenada);
        }

        return listaOrdenada;
    }
}
