public class tableau {
    private Object[] tab;


    public tableau(){
        this.tab = new Object[100];
    }

    public boolean ObjectIsInTab(Object O) {
		int cpt=0;
		boolean isIn=false;
		while(this.tab[cpt]!=null && ! isIn) {
			if(tab[cpt]==O) isIn=true;
			cpt++;
		}
		return isIn;
	}

    public void afficherTab() {
		int cpt=0;
		while(this.tab[cpt]!=null) {
			System.out.println(this.tab[cpt]);
			cpt++;
		}	
	}

    public void ajouterTab(Object c) {
		int cpt=0;
		while(this.tab[cpt]!=null) {
			cpt++;
			if(cpt>=this.tab.length){
                System.out.println("Tableau déja plein");
                return;
            }
		}
		this.tab[cpt]=c;
	}

    public void supprimerTab(Object O) {
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] == null) {
                System.out.println("L'objet n'existe pas");
            } else if (O == tab[i]) {
                Object[] newArr = new Object[100];
                for (int index = 0; index < i; index++) {
                    newArr[index] = this.tab[index];
                }
                for (int j = i; j < this.tab.length - 1; j++) {
                    newArr[j] = this.tab[j + 1];
                }
                this.tab = newArr;
                break;
            }
        }
    }

}