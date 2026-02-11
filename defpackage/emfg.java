package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class emfg extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public emfg() {
        super(emfp.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(emfl emflVar) {
        copyOnWrite();
        emfp emfpVar = (emfp) this.instance;
        emfp emfpVar2 = emfp.a;
        emflVar.getClass();
        evsx evsxVar = emfpVar.f;
        if (!evsxVar.c()) {
            emfpVar.f = evsn.mutableCopy(evsxVar);
        }
        emfpVar.f.h(emflVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(emfl emflVar) {
        copyOnWrite();
        emfp emfpVar = (emfp) this.instance;
        emfp emfpVar2 = emfp.a;
        emflVar.getClass();
        evsx evsxVar = emfpVar.e;
        if (!evsxVar.c()) {
            emfpVar.e = evsn.mutableCopy(evsxVar);
        }
        emfpVar.e.h(emflVar.e);
    }
}
