package ProjetoNaruto;

public class Hyuga extends Ninja implements KekkeiGenkai {
	
	public Hyuga(String vila, String rank, String jutsu) {
		super(vila, rank, jutsu);	}
	
	 @Override
	    public void usarKekkeiGenkai() {
	        System.out.println("Neji ativa o Byakugan! ");
	    }
	@Override
	public void fazerJutsu() {
		super.fazerJutsu();
		System.out.println(getJutsu());
	}
	
}
