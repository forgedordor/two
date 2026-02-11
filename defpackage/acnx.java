package defpackage;

import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class acnx implements fdpm {
    final /* synthetic */ acnz a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acnx(acnz acnzVar, fdat fdatVar) {
        this.a = acnzVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        abww abwwVar = (abww) obj;
        lvb lvbVar = lvb.d;
        if (lvbVar.compareTo(lvb.c) < 0) {
            Objects.toString(lvbVar);
            throw new IllegalArgumentException("target state must be CREATED or greater, found ".concat(String.valueOf(lvbVar)));
        }
        acnz acnzVar = this.a;
        fdat fdatVar = this.b;
        fdjq fdjqVar = fdkq.a;
        fdmi fdmiVarJ = fdzb.a.j();
        boolean zEy = fdmiVarJ.ey(fcxyVar.u());
        lvc lvcVar = acnzVar.b;
        if (zEy) {
            acnw acnwVar = new acnw(fdatVar, abwwVar);
            fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
            fdiuVar.B();
            lxw lxwVar = new lxw(lvbVar, lvcVar, fdiuVar, acnwVar);
            if (zEy) {
                fdmiVarJ.a(fcyi.a, new lxt(lvcVar, lxwVar));
            } else {
                lvcVar.c(lxwVar);
            }
            fdiuVar.d(new lxv(fdmiVarJ, lvcVar, lxwVar));
            Object objM = fdiuVar.m();
            fcyl fcylVar = fcyl.a;
            if (objM == fcylVar) {
                fcxyVar.getClass();
            }
            if (objM == fcylVar) {
                return objM;
            }
        } else {
            if (lvcVar.a() == lvb.a) {
                throw new lvg();
            }
            if (lvcVar.a().compareTo(lvbVar) >= 0) {
                abwv abwvVar = abwwVar.a;
                abwvVar.getClass();
                fdatVar.a(abwvVar, abwwVar.b);
            }
        }
        return fctx.a;
    }
}
