package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wbu implements dnjk {
    final /* synthetic */ wbv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wbu(wbv wbvVar) {
        this.a = wbvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnjk
    public final void a(final String str) {
        str.getClass();
        if (str.length() == 0) {
            str = null;
        }
        this.a.b.c(new fdap() { // from class: wbt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                vvw vvwVar = (vvw) obj;
                vvwVar.getClass();
                String str2 = vvwVar.a;
                String str3 = str;
                return !fdbq.f(str2, str3) ? vvw.c(vvwVar, str3, null, null, false, null, null, false, 1, null, 1790) : vvwVar;
            }
        });
    }
}
