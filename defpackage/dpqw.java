package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dpqw extends fcyy implements fdat {
    float a;
    long b;
    int c;
    final /* synthetic */ dprl d;
    final /* synthetic */ dppy e;
    final /* synthetic */ dplv f;
    final /* synthetic */ hox g;
    final /* synthetic */ hsf h;
    final /* synthetic */ hsf i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpqw(dprl dprlVar, dppy dppyVar, dplv dplvVar, hox hoxVar, hsf hsfVar, hsf hsfVar2, fcxy fcxyVar) {
        super(fcxyVar);
        this.d = dprlVar;
        this.e = dppyVar;
        this.f = dplvVar;
        this.g = hoxVar;
        this.h = hsfVar;
        this.i = hsfVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dpqw) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0041 -> B:8:0x0043). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        float fA;
        long j;
        ire ireVar;
        hox hoxVar;
        List list;
        dplv dplvVar;
        fcyl fcylVar = fcyl.a;
        if (this.c == 0) {
            fctl.b(obj);
            ire ireVar2 = (ire) this.j;
            dprg.g(this.g, false);
            hsf hsfVar = this.h;
            hsf hsfVar2 = this.i;
            dprl dprlVar = this.d;
            fA = dprg.a(hsfVar);
            long jC = dprg.c(hsfVar2);
            dprg.f(dprlVar, "Beginning to detect transformation");
            j = jC;
            ireVar = ireVar2;
            this.j = ireVar;
            this.a = fA;
            this.b = j;
            this.c = 1;
            obj = ireVar.r(iru.b, this);
            if (obj == fcylVar) {
            }
            hoxVar = this.g;
            irs irsVar = (irs) obj;
            if (!dprg.h(hoxVar)) {
            }
            list = irsVar.a;
            if (!list.isEmpty()) {
            }
            if (((dpsb) this.e).d) {
                dplvVar = this.f;
                if (!dplvVar.b()) {
                    dplvVar.g();
                }
            }
            if (dprg.h(hoxVar)) {
            }
            dprg.g(hoxVar, false);
            return fctx.a;
        }
        j = this.b;
        fA = this.a;
        ireVar = (ire) this.j;
        fctl.b(obj);
        hoxVar = this.g;
        irs irsVar2 = (irs) obj;
        if (!dprg.h(hoxVar) && (dprg.a(this.h) != fA || !ihs.h(dprg.c(this.i), j))) {
            dprg.g(hoxVar, true);
            dprg.f(this.d, "Transformation detected and marked as active");
        }
        list = irsVar2.a;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ise) it.next()).d) {
                    this.j = ireVar;
                    this.a = fA;
                    this.b = j;
                    this.c = 1;
                    obj = ireVar.r(iru.b, this);
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    hoxVar = this.g;
                    irs irsVar22 = (irs) obj;
                    if (!dprg.h(hoxVar)) {
                        dprg.g(hoxVar, true);
                        dprg.f(this.d, "Transformation detected and marked as active");
                    }
                    list = irsVar22.a;
                    if (!list.isEmpty()) {
                    }
                }
            }
        }
        if (((dpsb) this.e).d && !this.d.c()) {
            dplvVar = this.f;
            if (!dplvVar.b() && dprg.h(hoxVar)) {
                dplvVar.g();
            }
        }
        if (dprg.h(hoxVar)) {
            dprg.f(this.d, "Transformation ended and will be marked as completed");
        }
        dprg.g(hoxVar, false);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dpqw dpqwVar = new dpqw(this.d, this.e, this.f, this.g, this.h, this.i, fcxyVar);
        dpqwVar.j = obj;
        return dpqwVar;
    }
}
