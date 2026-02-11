package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class elgx {
    public final elms a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elgx(elms elmsVar) {
        this.a = elmsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i) {
        elms elmsVar = this.a;
        elmsVar.copyOnWrite();
        elmv elmvVar = (elmv) elmsVar.instance;
        elmv elmvVar2 = elmv.a;
        elmvVar.d = i - 1;
        elmvVar.b |= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        elms elmsVar = this.a;
        elmsVar.copyOnWrite();
        elmv elmvVar = (elmv) elmsVar.instance;
        elmv elmvVar2 = elmv.a;
        elmvVar.c = i - 1;
        elmvVar.b |= 1;
    }
}
