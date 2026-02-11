package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ewlm extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ewlm() {
        super(ewln.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        copyOnWrite();
        ewln ewlnVar = (ewln) this.instance;
        ewln ewlnVar2 = ewln.a;
        str.getClass();
        evtg evtgVar = ewlnVar.b;
        if (!evtgVar.c()) {
            ewlnVar.b = evsn.mutableCopy(evtgVar);
        }
        ewlnVar.b.add(str);
    }
}
