package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crtl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ crtk a(crtj crtjVar) {
        evsn evsnVarBuild = crtjVar.build();
        evsnVarBuild.getClass();
        return (crtk) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void b(eofj eofjVar, crtj crtjVar) {
        eofjVar.getClass();
        crtjVar.copyOnWrite();
        crtk crtkVar = (crtk) crtjVar.instance;
        evsy evsyVar = crtk.a;
        evsx evsxVar = crtkVar.g;
        if (!evsxVar.c()) {
            crtkVar.g = evsn.mutableCopy(evsxVar);
        }
        crtkVar.g.h(eofjVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void c(crtj crtjVar) {
        crtjVar.copyOnWrite();
        crtk crtkVar = (crtk) crtjVar.instance;
        evsy evsyVar = crtk.a;
        evtg evtgVar = crtkVar.d;
        if (!evtgVar.c()) {
            crtkVar.d = evsn.mutableCopy(evtgVar);
        }
        crtkVar.d.add("US");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000a: CONSTRUCTOR (r0v0 evsz) = 
      (wrap:evsx:0x0006: IGET 
      (wrap:crtk:0x0002: CHECK_CAST (crtk) (wrap:MessageType extends evsn<MessageType, BuilderType>:0x0000: IGET (r2v0 crtj) A[WRAPPED] (LINE:1) crtj.instance evsn))
     A[WRAPPED] (LINE:7) crtk.g evsx)
      (wrap:evsy:0x0008: SGET  A[WRAPPED] (LINE:9) crtk.b evsy)
     A[MD:(evsx, evsy):void (m)] (LINE:11) call: evsz.<init>(evsx, evsy):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void d(crtj crtjVar) {
        new evsz(((crtk) crtjVar.instance).g, crtk.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(crtj crtjVar) {
        DesugarCollections.unmodifiableList(((crtk) crtjVar.instance).d).getClass();
    }
}
