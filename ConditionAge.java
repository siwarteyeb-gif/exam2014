package exam2014;

public class ConditionAge implements ConditionAcces {
	private int ageMin;
	public  ConditionAge(int ageMin) {
		this.ageMin=ageMin;
	}
	public boolean accesPossible(Personne p) {
		if(p.getAge()>ageMin) {
			return true;
		}
		return false;
		
	}
	@Override
	public String toString() {
		return "ConditionAge [ageMin=" + ageMin + "]";
	}
	

}
