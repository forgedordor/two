package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class eyfy extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eyfy() {
        super(eyga.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, eyge eygeVar) {
        str.getClass();
        eygeVar.getClass();
        copyOnWrite();
        eyga eygaVar = (eyga) this.instance;
        eyga eygaVar2 = eyga.a;
        eygaVar.a().put(str, eygeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        str.getClass();
        copyOnWrite();
        eyga eygaVar = (eyga) this.instance;
        eyga eygaVar2 = eyga.a;
        eygaVar.a().remove(str);
    }
}
