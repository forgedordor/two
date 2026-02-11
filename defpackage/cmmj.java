package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmmj {
    public final cmmg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmmj(cmmg cmmgVar) {
        this.a = cmmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ cmmh a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (cmmh) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        cmmg cmmgVar = this.a;
        cmmgVar.copyOnWrite();
        cmmh cmmhVar = (cmmh) cmmgVar.instance;
        cmmh cmmhVar2 = cmmh.a;
        cmmhVar.b |= 2048;
        cmmhVar.n = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        str.getClass();
        cmmg cmmgVar = this.a;
        cmmgVar.copyOnWrite();
        cmmh cmmhVar = (cmmh) cmmgVar.instance;
        cmmh cmmhVar2 = cmmh.a;
        cmmhVar.b |= 1;
        cmmhVar.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i) {
        cmmg cmmgVar = this.a;
        cmmgVar.copyOnWrite();
        cmmh cmmhVar = (cmmh) cmmgVar.instance;
        cmmh cmmhVar2 = cmmh.a;
        cmmhVar.b |= 2;
        cmmhVar.d = i;
    }
}
