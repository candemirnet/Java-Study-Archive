public class hayvanManager {
    Hayvan[] hayvans = {new Kus(), new Kedi(), new Kopek()};

    public void multipleSes(){
        for(Hayvan hayvan: hayvans){
            hayvan.sesCikar();
        }
    }

}
