
import java.util.Scanner;

void main() {

	/*task01();*/
	//task02();
	//task04();
	//task05();
    //task06();
    task07();
}

/*void task01(){
	
	Scanner scanner = new Scanner(System.in);
	
	int note = scanner.nextInt();
	int max_note = scanner.nextInt();
	
	double result = ((double)note/max_note)*100;
	
	if ((result >= 0)&&(result < 50)){
		IO.println("your result is 2.0");
	} else if ((result >= 50)&&(result < 60)){
		IO.println("your result is 3.0");
	} else if ((result >= 60)&&(result < 70)){
		IO.println("your result is 3.5");
	} else if ((result >= 70)&&(result < 80)){
		IO.println("your result is 4.0");
	} else if ((result >= 80)&&(result < 90)){
		IO.println("your result is 4.5");
	} else {
		IO.println("your result is 5");
	}
		
}*/

/*void task02() {
    // Klavyeden okuyan bir Scanner oluştur
    java.util.Scanner scanner = new java.util.Scanner(System.in);

    // next(): bir kelime oku, charAt(0): o kelimenin ilk karakterini al
    // Örnek: kullanıcı "b" yazarsa ch = 'b' olur
    char ch = scanner.next().charAt(0);

    // Java'da her karakter aslında bir sayı (kod): '0'=48, '9'=57, 'a'=97, 'A'=65
    // Bu yüzden karakterleri karşılaştırabilir ve birbirinden çıkarabiliriz

    if (ch >= '0' && ch <= '9') {
        // ch bir rakam mı? (kodu 48 ile 57 arasında mı?)
        // '7' - '0' = 55 - 48 = 7  → rakamın kendi değeri
        IO.println(ch - '0');

    } else if (ch >= 'a' && ch <= 'f') {
        // ch, a ile f arasında küçük bir harf mi?
        // 'b' - 'a' = 1 → a'dan 1 harf uzakta
        // Hex'te 'a' = 10 olduğu için +10 ekliyoruz → 'b' = 11
        IO.println(ch - 'a' + 10);

    } else if (ch >= 'A' && ch <= 'F') {
        // Büyük harfler için aynı mantık, bu sefer 'A'dan sayıyoruz
        // 'F' - 'A' = 5 → 5 + 10 = 15
        IO.println(ch - 'A' + 10);

    } else {
        // Hiçbir aralığa uymuyorsa (ör. 't', 'G', '?') hex basamağı değildir
        IO.println(-1);
    }
}*/

/*void task04(){
	
	Scanner scanner = new Scanner(System.in);
 	
    char ch = scanner.next().charAt(0);

    String Result = switch (ch) {
        case 'a', 'e', 'i', 'o', 'u'-> "vowel";
        default -> "consonant";
    };

    IO.println(Result);

}*/

/*void task05(){
    
    Scanner scanner = new Scanner(System.in);

    IO.println("Enter Year");
    int year = scanner.nextInt();
    
    IO.println("Enter Month");
    int month = scanner.nextInt();

    int result = 0 ;
    
    if ( month == 2 ){
        result = year%4 != 0 || (year%100 == 0 && year%400 != 0) ? 28 : 29;
    }
    else {
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> result = 31;
            case 4, 6, 9, 11 -> result = 30;
        }

    }
    IO.println("This Month Has" +" "+ result + " " +"Days");
    
    


}*/

/*void task06() {
    Scanner scanner = new Scanner(System.in);
    int no = scanner.nextInt();

    // 1) Bit gruplarını çıkar: önce sağa kaydır, sonra maskele
    int family = no & 3;            // bit 0-1
    int style  = (no >> 2) & 3;     // bit 2-3
    int weight = (no >> 4) & 1;     // bit 4
    int size   = (no >> 5) & 7;     // bit 5-7

    // 2) ÖNCE geçersizlik kontrolü: geçersizse mesaj yaz ve DUR
    if (style == 3) {
        IO.println("n = " + no + ": illegal style");
        return;                     // metodu burada bitirir, aşağıya inilmez
    }
    if (size > 4) {
        IO.println("n = " + no + ": illegal size");
        return;
    }

    // 3) Buraya geldiysek her şey geçerli: sayıları isimlere çevir
    //    (switch expression: değer üretir, sonucu değişkene koyuyoruz)
    String familyName = switch (family) {
        case 0 -> "Courier";
        case 1 -> "Times";
        case 2 -> "Arial";
        default -> "Helvetica";     // family sadece 0-3 olabilir, kalan tek ihtimal 3
    };
    String styleName = switch (style) {
        case 0 -> "plain";
        case 1 -> "italic";
        default -> "slanted";       // 3'ü yukarıda eledik, kalan tek ihtimal 2
    };
    String weightName = (weight == 0) ? "normal" : "bold";   // 2 ihtimal → ternary yeter
    String sizeName = switch (size) {
        case 0 -> "x-small";
        case 1 -> "small";
        case 2 -> "medium";
        case 3 -> "large";
        default -> "x-large";       // >4'ü eledik, kalan tek ihtimal 4
    };

    // 4) String'leri birleştirip TEK satırda yazdır
    IO.println("n = " + no + ": " + familyName + ", " + styleName + ", "
               + weightName + ", " + sizeName);
}*/

void task07(){

    Scanner scanner = new Scanner(System.in);    

    int Number = scanner.nextInt();

    int squared = Number*Number;
    int cubed = Number^3;

    for 

}