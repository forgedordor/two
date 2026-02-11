package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dun extends fcyz implements fdat {
    int a;
    final /* synthetic */ duu b;
    final /* synthetic */ isn c;
    final /* synthetic */ fdau d;
    final /* synthetic */ fdap e;
    final /* synthetic */ fdae f;
    final /* synthetic */ fdae g;
    final /* synthetic */ fdat h;
    private /* synthetic */ Object i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dun(duu duuVar, isn isnVar, fdau fdauVar, fdap fdapVar, fdae fdaeVar, fdae fdaeVar2, fdat fdatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = duuVar;
        this.c = isnVar;
        this.d = fdauVar;
        this.e = fdapVar;
        this.f = fdaeVar;
        this.g = fdaeVar2;
        this.h = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dun) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        dun dunVar;
        CancellationException cancellationException;
        dwm dwmVar;
        isn isnVar;
        fdau fdauVar;
        fdap fdapVar;
        fdae fdaeVar;
        fdae fdaeVar2;
        fdat fdatVar;
        fdoa fdoaVar;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            fdjxVar = (fdjx) this.i;
            try {
                fctl.b(obj);
            } catch (CancellationException e) {
                cancellationException = e;
                dunVar = this;
                fdoaVar = dunVar.b.h;
                if (fdoaVar != null) {
                    fdoaVar.b(dte.a);
                }
                if (!fdjy.g(fdjxVar)) {
                    throw cancellationException;
                }
                return fctx.a;
            }
        } else {
            fctl.b(obj);
            fdjxVar = (fdjx) this.i;
            try {
                dwmVar = this.b.e;
                isnVar = this.c;
                fdauVar = this.d;
                fdapVar = this.e;
                fdaeVar = this.f;
                fdaeVar2 = this.g;
                fdatVar = this.h;
                this.i = fdjxVar;
                this.a = 1;
                dunVar = this;
            } catch (CancellationException e2) {
                e = e2;
                dunVar = this;
            }
            try {
                if (duh.i(isnVar, fdauVar, fdapVar, fdaeVar, fdaeVar2, dwmVar, fdatVar, dunVar) == fcylVar) {
                    return fcylVar;
                }
            } catch (CancellationException e3) {
                e = e3;
                cancellationException = e;
                fdoaVar = dunVar.b.h;
                if (fdoaVar != null) {
                }
                if (!fdjy.g(fdjxVar)) {
                }
                return fctx.a;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dun dunVar = new dun(this.b, this.c, this.d, this.e, this.f, this.g, this.h, fcxyVar);
        dunVar.i = obj;
        return dunVar;
    }
}
