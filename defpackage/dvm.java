package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dvm extends fcyy implements fdat {
    int a;
    final /* synthetic */ fcyh b;
    final /* synthetic */ fdat c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dvm(fcyh fcyhVar, fdat fdatVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = fcyhVar;
        this.c = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dvm) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x0006 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[Catch: CancellationException -> 0x0024, TRY_ENTER, TryCatch #0 {CancellationException -> 0x0024, blocks: (B:18:0x0036, B:20:0x0042, B:8:0x0018, B:11:0x0020), top: B:32:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ire, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [fdat] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x004a -> B:16:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005e -> B:16:0x002e). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        Object objA;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.a;
        try {
        } catch (CancellationException e) {
            if (!fdlw.h(this.b)) {
                throw e;
            }
            this.d = r1;
            this.a = 3;
            Object objA2 = dvn.a(r1, iru.c, this);
            r1 = r1;
            if (objA2 != fcylVar) {
            }
        }
        if (r1 == 0) {
            fctl.b(obj);
            r1 = (ire) this.d;
        } else {
            if (r1 == 1) {
                ire ireVar2 = (ire) this.d;
                fctl.b(obj);
                ireVar = ireVar2;
                this.d = ireVar;
                this.a = 2;
                objA = dvn.a(ireVar, iru.c, this);
                r1 = ireVar;
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            if (r1 != 2) {
                ire ireVar3 = (ire) this.d;
                fctl.b(obj);
                r1 = ireVar3;
            } else {
                ire ireVar4 = (ire) this.d;
                fctl.b(obj);
                r1 = ireVar4;
            }
        }
        if (!fdlw.h(this.b)) {
            ?? r6 = this.c;
            this.d = r1;
            this.a = 1;
            Object objA3 = r6.a(r1, this);
            ireVar = r1;
            if (objA3 != fcylVar) {
                this.d = ireVar;
                this.a = 2;
                objA = dvn.a(ireVar, iru.c, this);
                r1 = ireVar;
                if (objA != fcylVar) {
                    if (!fdlw.h(this.b)) {
                        return fctx.a;
                    }
                }
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dvm dvmVar = new dvm(this.b, this.c, fcxyVar);
        dvmVar.d = obj;
        return dvmVar;
    }
}
