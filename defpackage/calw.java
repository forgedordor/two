package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class calw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ cang a(canf canfVar) {
        evsn evsnVarBuild = canfVar.build();
        evsnVarBuild.getClass();
        return (cang) evsnVarBuild;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      (wrap:evsz:0x000c: CONSTRUCTOR 
      (wrap:evsx:0x0008: IGET 
      (wrap:cang:0x0004: CHECK_CAST (cang) (wrap:MessageType extends evsn<MessageType, BuilderType>:0x0002: IGET (r3v0 canf) A[WRAPPED] (LINE:3) canf.instance evsn))
     A[WRAPPED] (LINE:9) cang.k evsx)
      (wrap:evsy:0x000a: SGET  A[WRAPPED] (LINE:11) cang.a evsy)
     A[MD:(evsx, evsy):void (m), WRAPPED] (LINE:13) call: evsz.<init>(evsx, evsy):void type: CONSTRUCTOR)
     A[MD:(java.util.List):void (m)] (LINE:16) call: evwn.<init>(java.util.List):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ evwn b(canf canfVar) {
        return new evwn(new evsz(((cang) canfVar.instance).k, cang.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(int i, canf canfVar) {
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.c |= 1;
        cangVar.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(int i, canf canfVar) {
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.c |= 16;
        cangVar.h = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(boolean z, canf canfVar) {
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.c |= 8;
        cangVar.g = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(String str, canf canfVar) {
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.c |= 4;
        cangVar.f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(evvp evvpVar, canf canfVar) {
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.j = evvpVar;
        cangVar.c |= 64;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(evvp evvpVar, canf canfVar) {
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.i = evvpVar;
        cangVar.c |= 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(cank cankVar, canf canfVar) {
        cankVar.getClass();
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.e = cankVar.g;
        cangVar.c |= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(boolean z, canf canfVar) {
        canfVar.copyOnWrite();
        cang cangVar = (cang) canfVar.instance;
        evsy evsyVar = cang.a;
        cangVar.c |= 128;
        cangVar.l = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void k(cank cankVar, canf canfVar) {
        cankVar.getClass();
        canfVar.a(cankVar);
    }
}
