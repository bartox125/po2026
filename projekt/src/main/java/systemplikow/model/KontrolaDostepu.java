package systemplikow.model;

import systemplikow.wyjatki.BrakUprawnienException;

import java.util.Objects;

public class KontrolaDostepu {
    public boolean czyMaDostep(Uzytkownik u, WezelSystemuPlikow w , Uprawnienie p){
        Objects.requireNonNull(u,"u");
        Objects.requireNonNull(w,"w");
        Objects.requireNonNull(p,"p");

        if(u.czyAdministrator()){
            return true;
        }
        boolean jestWlascicielem = w.getWlasciciel()==u;
            return w.getPrawa().czyPozwala(p,jestWlascicielem);
    }

    public void wymagaj(Uzytkownik u, WezelSystemuPlikow w, Uprawnienie p) throws BrakUprawnienException {
        if(!czyMaDostep(u,w,p)){
            throw  new BrakUprawnienException("Brak uprawnienia " + p + " do \"" + w.getSciezka() + "\".");
        }
    }
    public void wymagajWlascicielaLubAdministratora(Uzytkownik u, WezelSystemuPlikow w) throws BrakUprawnienException{
        Objects.requireNonNull(u,"u");
        Objects.requireNonNull(w,"w");

        if(!u.czyAdministrator() && w.getWlasciciel() != u){
            throw new BrakUprawnienException( "Tylko właściciel lub administrator może to zrobić z \"" + w.getSciezka() + "\".");
        }
    }
    public void wymagajAdministratora(Uzytkownik u) throws BrakUprawnienException{
        Objects.requireNonNull(u,"u");
        if(!u.czyAdministrator()){
            throw new BrakUprawnienException("Ta operacja wymaga uprawnień administratora!");
        }
    }
}
