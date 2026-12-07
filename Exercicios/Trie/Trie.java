import java.util.HashMap;
import java.util.Map;

public class Trie {

    private static class No {
        Map<Character, No> filhos = new HashMap<>();
        boolean fimDePalavra = false;
        int contadorPrefixo = 0; // quantas palavras passam por este nó
    }

    private final No raiz = new No();

    // Insere uma palavra: O(L), onde L é o tamanho da palavra
    public void insert(String palavra) {
        No atual = raiz;
        for (char c : palavra.toCharArray()) {
            atual.filhos.putIfAbsent(c, new No());
            atual = atual.filhos.get(c);
            atual.contadorPrefixo++;
        }
        atual.fimDePalavra = true;
    }

    // Verifica se a palavra exata existe: O(L)
    public boolean search(String palavra) {
        No no = buscarNo(palavra);
        return no != null && no.fimDePalavra;
    }

    // Verifica se existe algum prefixo: O(L)
    public boolean startsWith(String prefixo) {
        return buscarNo(prefixo) != null;
    }

    // Conta palavras com o prefixo: O(L)
    public int countWordsWithPrefix(String prefixo) {
        No no = buscarNo(prefixo);
        return no == null ? 0 : no.contadorPrefixo;
    }

    // Método auxiliar: percorre a Trie até o final do prefixo
    private No buscarNo(String s) {
        No atual = raiz;
        for (char c : s.toCharArray()) {
            atual = atual.filhos.get(c);
            if (atual == null) return null;
        }
        return atual;
    }

    // Teste rápido
    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("casa");
        trie.insert("carro");
        trie.insert("cama");
        trie.insert("cachorro");

        System.out.println(trie.search("casa"));              // true
        System.out.println(trie.search("cas"));               // false
        System.out.println(trie.startsWith("ca"));            // true
        System.out.println(trie.countWordsWithPrefix("ca"));  // 4
        System.out.println(trie.countWordsWithPrefix("car")); // 1
        System.out.println(trie.countWordsWithPrefix("x"));   // 0
    }
}