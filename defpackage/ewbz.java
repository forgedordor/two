package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ewbz extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ewbz() {
        super(ewca.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(evzo evzoVar) {
        copyOnWrite();
        ewca ewcaVar = (ewca) this.instance;
        ewca ewcaVar2 = ewca.a;
        evzoVar.getClass();
        evtg evtgVar = ewcaVar.b;
        if (!evtgVar.c()) {
            ewcaVar.b = evsn.mutableCopy(evtgVar);
        }
        ewcaVar.b.add(evzoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(evzo evzoVar) {
        copyOnWrite();
        ewca ewcaVar = (ewca) this.instance;
        ewca ewcaVar2 = ewca.a;
        evzoVar.getClass();
        evtg evtgVar = ewcaVar.c;
        if (!evtgVar.c()) {
            ewcaVar.c = evsn.mutableCopy(evtgVar);
        }
        ewcaVar.c.add(evzoVar);
    }
}
