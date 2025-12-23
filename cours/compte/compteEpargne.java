public class compteEpargne extends compte implements interfaceCompte {
        private double tauxInteret;

        public compteEpargne(double tauxInteret,int numeroCompte){
            super();
            this.tauxInteret = tauxInteret;
        }

        public void calculerInteret() { // methode a implementer car defini dans interface
            this.credit = this.credit + ((this.credit - this.debit) * this.tauxInteret);
        }
}
