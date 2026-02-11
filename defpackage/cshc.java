package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cshc extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dhuu d;
    final /* synthetic */ cshw e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cshc(cshw cshwVar, dhuu dhuuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = cshwVar;
        this.d = dhuuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cshc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0022 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0006 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        if (r2.a() != r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:6:0x0012, B:31:0x007d, B:9:0x001e, B:25:0x0055, B:27:0x006d), top: B:44:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        cshw cshwVar;
        Object obj2;
        Object obj3 = fcyl.a;
        ?? r1 = this.c;
        try {
            if (r1 == 0) {
                fctl.b(obj);
                cshw cshwVar2 = this.e;
                dhuu dhuuVar = this.d;
                if (!eicg.b(u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                Object objH = eiiy.h("BugleMoiraiApiV2Impl#classify");
                try {
                    this.a = cshwVar2;
                    this.b = objH;
                    this.c = 1;
                    dhov dhovVar = cshwVar2.a;
                    if (dhovVar != null) {
                        objB = dhovVar.b(dhuuVar, this);
                        if (objB != obj3) {
                            objB = (dhvp) objB;
                        }
                    } else {
                        objB = null;
                    }
                    if (objB != obj3) {
                        cshwVar = cshwVar2;
                        obj = objB;
                        obj2 = objH;
                    }
                    return obj3;
                } catch (Throwable th) {
                    th = th;
                    r1 = objH;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(r1, th);
                        throw th2;
                    }
                }
            }
            if (r1 != 1) {
                obj3 = (dhvp) this.b;
                Closeable closeable = (Closeable) this.a;
                fctl.b(obj);
                r1 = closeable;
                if (obj3 == null) {
                    fczl.a(r1, null);
                    return obj3;
                }
                dhvp dhvpVar = new dhvp((String) null, (dhun) null, 7);
                fczl.a(r1, null);
                return dhvpVar;
            }
            Object obj4 = (Closeable) this.b;
            cshwVar = (cshw) this.a;
            fctl.b(obj);
            obj2 = obj4;
            dhvp dhvpVar2 = (dhvp) obj;
            cczi ccziVar = crtr.a;
            if (((Boolean) ((cczi) crtr.Q.get()).e()).booleanValue()) {
                this.a = obj2;
                this.b = dhvpVar2;
                this.c = 2;
            }
            obj3 = dhvpVar2;
            r1 = obj2;
            if (obj3 == null) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cshc(this.e, this.d, fcxyVar);
    }
}
