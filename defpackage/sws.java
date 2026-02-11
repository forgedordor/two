package defpackage;

import com.google.protobuf.contrib.android.ProtoParsers;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class sws extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdoa c;
    final /* synthetic */ fdos d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sws(fdoa fdoaVar, fdos fdosVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdoaVar;
        this.d = fdosVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((sws) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:24:0x004f, B:21:0x0040], limit reached: 39 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[Catch: all -> 0x0081, Exception -> 0x0083, TryCatch #1 {Exception -> 0x0083, blocks: (B:7:0x000e, B:15:0x0024, B:17:0x002e, B:19:0x0036, B:21:0x0040, B:24:0x004f, B:26:0x0053, B:29:0x007b, B:30:0x0080, B:11:0x0017, B:14:0x001e), top: B:41:0x0006, outer: #0 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004c -> B:15:0x0024). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0078 -> B:15:0x0024). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdoc fdocVar;
        fdoc fdocVarR;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
            try {
            } catch (Exception e) {
                this.d.e(e);
            }
            if (i == 0) {
                fctl.b(obj);
                fdocVarR = this.c.r();
            } else {
                if (i == 1) {
                    Object obj2 = this.a;
                    fctl.b(obj);
                    fdocVar = obj2;
                    if (((Boolean) obj).booleanValue()) {
                        swm swmVar = (swm) fdocVar.b();
                        if (swmVar instanceof swk) {
                            fdos fdosVar = this.d;
                            swg swgVar = swg.a;
                            this.a = fdocVar;
                            this.b = 2;
                            fdocVarR = fdocVar;
                            if (fdosVar.a(swgVar, this) == fcylVar) {
                            }
                            return fcylVar;
                        }
                        if (!(swmVar instanceof swl)) {
                            throw new fctg();
                        }
                        fdos fdosVar2 = this.d;
                        evuh evuhVarD = ProtoParsers.d(((swl) swmVar).a, "soda_event", exxw.a, evrr.a());
                        evuhVarD.getClass();
                        swh swhVar = new swh((exxw) evuhVarD);
                        this.a = fdocVar;
                        this.b = 3;
                        fdocVarR = fdocVar;
                        if (fdosVar2.a(swhVar, this) == fcylVar) {
                        }
                        return fcylVar;
                    }
                    this.d.e(null);
                    return fctx.a;
                }
                fdoc fdocVar2 = i != 2 ? this.a : this.a;
                fctl.b(obj);
                fdocVarR = fdocVar2;
            }
            this.a = fdocVarR;
            this.b = 1;
            obj = fdocVarR.a(this);
            fdocVar = fdocVarR;
            if (obj != fcylVar) {
                if (((Boolean) obj).booleanValue()) {
                }
                this.d.e(null);
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th) {
            this.d.e(null);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new sws(this.c, this.d, fcxyVar);
    }
}
