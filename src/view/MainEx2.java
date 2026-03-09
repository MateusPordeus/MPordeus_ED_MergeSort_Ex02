package view;
import controller.ClasseControllerEx2;

public class MainEx2 {

	public static void main(String[] args) {
		ClasseControllerEx2 cc2 = new ClasseControllerEx2();
		
		int Vet1[] = {44,43,42,41,40,39,38};
		int Vet2[] = {44,43,42,41,40,39,38};
		int tam = Vet1.length;

		System.out.print("Ordenação por Bubble Sort: ");
		cc2.FBubble2(Vet1, tam);
	    for(int i = 0; i < tam; i++) {
	    	System.out.print(+Vet1[i]+" ");
	    }
	    
	    System.out.println("");
	   	   
	    System.out.print("Ordenação por Merge Sort: ");
		cc2.FMergeRec2(Vet2, 0, Vet2.length-1);
	    for(int i : Vet2) {
	    	System.out.print(i+" ");
	    }
	    
	
		
	}

}
