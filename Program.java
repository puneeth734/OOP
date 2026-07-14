class IBM{
    void job(String qual, int exp){
        if(qual.equals("MCA") && exp >= 0 && exp <= 2){
            System.out.println("Hired");
        }else{
            System.out.println("Not selected");
        }
    }
}
class Naukari{
    static void apply(IBM a2, String quli, int exp){
        a2.job(quli, exp);
    }
}
class Program{
    public static void main(String[] args) {
        IBM a1 = new IBM();
        String quali = "MCA";
        int exp = 3;
        Naukari.apply(a1, quali, exp);

    }
}