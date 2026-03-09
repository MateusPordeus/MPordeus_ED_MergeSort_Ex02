package controller;

public class ClasseControllerEx2 {

	public ClasseControllerEx2() {
		super();
	}
	
	//Função utilizando Bubble Sort Ex2
	public int[] FBubble2(int Vet[], int t){
		int aux = 0;
		
		for(int i = 0; i < (t-1); i++) {
			for(int j = (i+1); j < t; j++) {
				if(Vet[i] > Vet[j]){
					aux = Vet[i];
					Vet[i] = Vet[j];
					Vet[j] = aux;
				}
			}
		}
		return Vet;
	}
	
	
	//Função utilizando Merge Sort Recursivo Ex2
	public int[] FMergeRec2(int Vet[], int in, int fim) {
		if(in < fim){
			int meio = (in + fim) / 2; 
			FMergeRec2(Vet, in, meio); //Esquerda
			FMergeRec2(Vet, meio + 1, fim); //Direita
			FIntercala(Vet, in, meio, fim);
		}
		return Vet;
	}
	
	private void FIntercala(int Vet[], int in, int meio, int fim) {
		int t = Vet.length;
		int VetAux[] = new int [t];
		
		for(int i = in; i <= fim; i++) {
			VetAux[i] = Vet[i];
		}
   
		int esq = in;
		int dir = (meio + 1);
		
		for(int cont = in; cont <= fim; cont++) {
			if(esq > meio) {
				Vet[cont] = VetAux[dir];
				dir = (dir+1);
			}
			else if(dir > fim) {
				Vet[cont] = VetAux[esq];
				esq = (esq+1);
			}
			else if(VetAux[esq] < VetAux[dir]) {
				Vet[cont] = VetAux[esq];
				esq = (esq+1);
			}
			else {
				Vet[cont] = VetAux[dir];
				dir = (dir+1);
			}
		}
	}

}
