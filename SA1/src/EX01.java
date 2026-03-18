void main() {
    Scanner sc = new Scanner(System.in);
    IO.println("digite seu nome");
    String nome = sc.nextLine();

    IO.println("digite o seu curso");
    String curso = sc.nextLine();
    IO.println("digite sua idade" );
     int idade = sc.nextInt();

    IO.println("seu cadastro está completo!!!" +"\n" +"suas informações:" + "\n" +
            "seu nome: " +
            nome + "\n" +
            "seu curso: "+ curso + "\n" +
            "" +
            "sua idade: "+
            idade );
}
