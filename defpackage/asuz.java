package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asuz extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asuz() {
        super(asva.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(asvc asvcVar) {
        copyOnWrite();
        asva asvaVar = (asva) this.instance;
        asva asvaVar2 = asva.a;
        asvcVar.getClass();
        evtg evtgVar = asvaVar.b;
        if (!evtgVar.c()) {
            asvaVar.b = evsn.mutableCopy(evtgVar);
        }
        asvaVar.b.add(asvcVar);
    }
}
