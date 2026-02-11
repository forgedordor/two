package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class exnf extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public exnf() {
        super(exng.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        copyOnWrite();
        exng exngVar = (exng) this.instance;
        exng exngVar2 = exng.a;
        evtg evtgVar = exngVar.f;
        if (!evtgVar.c()) {
            exngVar.f = evsn.mutableCopy(evtgVar);
        }
        exngVar.f.add(str);
    }
}
