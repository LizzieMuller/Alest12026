public class recursao {
public static int potenciaRec (int base, int expoente) {
    if (expoente == 0) {
        return 1;
    }
    return base * potenciaRec(base, expoente-1);
}

public static void inverteVetor (int vet[]) {
    inverteVetor(vet, i:0, vet.lenght-1);
}

private static void inverteVetor (int vet[], int i, int f) {
    if (i < f) {
        int aux = vet[i];
        vet[i] = vet[f];
        vet[f] = aux;
        inverteVetor(vet, +i, f-1);
    }
}

public static void main(String args []){
    System.out.println("Algoritmos Rscursivos");
    System.out.println();

}

}