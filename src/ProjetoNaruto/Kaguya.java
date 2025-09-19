package ProjetoNaruto;

public class Kaguya extends Ninja implements KekkeiGenkai{
	

	public Kaguya(String vila, String rank, String jutsu) {
		super(vila, rank, jutsu);	}
	
	
	   @Override
	    public void usarKekkeiGenkai() {
	        System.out.println("Kimimaro ativa o Shikotsumyaku (Pulso de Ossos Mortos)! ");
	    }
	@Override
	public void fazerJutsu() {
		super.fazerJutsu();
		System.out.println(getJutsu());
	}
}