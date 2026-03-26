import java.util.Scanner;
import static java.lang.Integer.parseInt;

void main() {
    Scanner sc = new Scanner(System.in);
    IO.println("Bem-vindo ao consultor de existência!");
    IO.println("");
    IO.println("Para consultar se você EXISTE como todas as pessoas normais digite os 11 números do seu CPF:");
    String captura = sc.next();

    //fazer a separacao dos digitos
    String d1 = captura.substring(0, 1);
    String d2 = captura.substring(1, 2);
    String d3 = captura.substring(2, 3);
    String d4 = captura.substring(3, 4);
    String d5 = captura.substring(4, 5);
    String d6 = captura.substring(5, 6);
    String d7 = captura.substring(6, 7);
    String d8 = captura.substring(7, 8);
    String d9 = captura.substring(8, 9);
    String d10 = captura.substring(9, 10);
    String d11 = captura.substring(10, 11);

    //formatacao bonitinha
    IO.println("Validando: " + d1 + d2 + d3 + "." + d4 + d5 + d6 + "." + d7 + d8 + d9 + "-" + d10 + d11);

    //calculo do primeiro digito o d10
    //multiplicamos os 9 primeiros dígitos por pesos de 10 a 2
    int soma1 = (parseInt(d1) * 10) +
            (parseInt(d2) * 9)  +
            (parseInt(d3) * 8)  +
            (parseInt(d4) * 7)  +
            (parseInt(d5) * 6)  +
            (parseInt(d6) * 5)  +
            (parseInt(d7) * 4)  +
            (parseInt(d8) * 3)  +
            (parseInt(d9) * 2);

    int resto1 = soma1 % 11;
    int d10Calculado;

    // regra: se o resto é 0 ou 1, o dígito é 0. senão, 11 - resto é resto
    if (resto1 < 2) {
        d10Calculado = 0;
    } else {
        d10Calculado = 11 - resto1;
    }

    // multiplicamos os 10 primeiros dígitos (incluindo o d10) por pesos de 11 a 2
    int soma2 = (parseInt(d1) * 11) +
            (parseInt(d2) * 10) +
            (parseInt(d3) * 9)  +
            (parseInt(d4) * 8)  +
            (parseInt(d5) * 7)  +
            (parseInt(d6) * 6)  +
            (parseInt(d7) * 5)  +
            (parseInt(d8) * 4)  +
            (parseInt(d9) * 3)  +
            (parseInt(d10) * 2);

    int resto2 = soma2 % 11;
    int d11Calculado;

    if (resto2 < 2) {
        d11Calculado = 0;
    } else {
        d11Calculado = 11 - resto2;
    }

    // verificacao final
    IO.println("");
    IO.println("Dígitos que o sistema calculou: " + d10Calculado + " e " + d11Calculado);
    IO.println("Seus dígitos verificadores(DV) que você digitou: " + d10 + " e " + d11);

    // O CPF só é válido se os dois dígitos calculados baterem com os digitados
    if (d10Calculado == parseInt(d10) && d11Calculado == parseInt(d11)) {
        IO.println("RESULTADO: Este CPF é VÁLIDO e você existe!");
    } else {
        IO.println("RESULTADO: Este CPF é INVÁLIDO! Você realmente é uma pessoa?");
    }
}