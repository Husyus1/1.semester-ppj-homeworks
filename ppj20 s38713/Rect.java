public class Rect {
    Point ul;
    Point br;

    static Rect getRect(Point ul, int w, int h) {            // static → Rect.getRect(...) ile çağrılır
        Rect rect = new Rect();                               // 1) yeni bir dikdörtgen oluştur
        rect.ul = ul;                                         // 2) sol üst: gelen nokta, DOKUNMADAN
        rect.br = Point.getPoint(ul.x + w, ul.y - h);         // 3) sağ alt: YENİ nokta
                                                              //    x → genişlik kadar sağa (+w)
                                                              //    y → yükseklik kadar aşağı (-h)
        return rect;                                          // 4) dikdörtgeni döndür
    }
}