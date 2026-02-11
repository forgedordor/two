package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtsi extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtsi() {
        super(dtsk.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, dtsh dtshVar) {
        str.getClass();
        dtshVar.getClass();
        copyOnWrite();
        dtsk dtskVar = (dtsk) this.instance;
        dtsk dtskVar2 = dtsk.a;
        dtskVar.a().put(str, dtshVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        str.getClass();
        copyOnWrite();
        dtsk dtskVar = (dtsk) this.instance;
        dtsk dtskVar2 = dtsk.a;
        dtskVar.a().remove(str);
    }
}
