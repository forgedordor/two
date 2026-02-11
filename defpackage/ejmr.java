package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejmr {
    final /* synthetic */ ejkt a;
    final /* synthetic */ ejih b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejmr(ejkt ejktVar, ejih ejihVar) {
        this.a = ejktVar;
        this.b = ejihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final euob a() {
        ejih ejihVar = this.b;
        int iA = ejil.a(ejihVar.g);
        if (iA == 0) {
            iA = 2;
        }
        ejha ejhaVar = ejihVar.c;
        if (ejhaVar == null) {
            ejhaVar = ejha.a;
        }
        return this.a.b(iA, ejhaVar);
    }
}
