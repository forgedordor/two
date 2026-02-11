package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aadr extends fcyy implements fdat {
    int a;
    int b;
    final /* synthetic */ fdap c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aadr(fdap fdapVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.c = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aadr) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Path cross not found for [B:11:0x0032, B:12:0x0034], limit reached: 49 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0025 -> B:9:0x0028). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        int i;
        List list;
        boolean z;
        fcyl fcylVar = fcyl.a;
        if (this.b == 0) {
            fctl.b(obj);
            ireVar = (ire) this.d;
            i = 0;
            this.d = ireVar;
            this.a = i;
            this.b = 1;
            obj = ireVar.r(iru.b, this);
            if (obj == fcylVar) {
            }
            irs irsVar = (irs) obj;
            list = irsVar.a;
            if (!list.isEmpty()) {
            }
            z = false;
            if (i == 0) {
            }
            if (z) {
            }
            if (!list.isEmpty()) {
            }
            if (i != 0) {
            }
            return fctx.a;
        }
        i = this.a;
        ireVar = (ire) this.d;
        fctl.b(obj);
        irs irsVar2 = (irs) obj;
        list = irsVar2.a;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (((ise) it.next()).d && (i2 = i2 + 1) < 0) {
                    fcva.l();
                }
            }
            if (i2 == 2) {
                z = true;
            }
            if (i == 0 && z) {
                this.c.invoke(aado.a);
                i = 1;
            }
            if (z) {
                this.c.invoke(new aadm(dzt.c(irsVar2)));
            }
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((ise) it2.next()).d) {
                        this.d = ireVar;
                        this.a = i;
                        this.b = 1;
                        obj = ireVar.r(iru.b, this);
                        if (obj == fcylVar) {
                            return fcylVar;
                        }
                        irs irsVar22 = (irs) obj;
                        list = irsVar22.a;
                        if (!list.isEmpty()) {
                        }
                    }
                }
            }
            if (i != 0) {
                this.c.invoke(aadn.a);
            }
            return fctx.a;
        }
        z = false;
        if (i == 0) {
            this.c.invoke(aado.a);
            i = 1;
        }
        if (z) {
        }
        if (!list.isEmpty()) {
        }
        if (i != 0) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aadr aadrVar = new aadr(this.c, fcxyVar);
        aadrVar.d = obj;
        return aadrVar;
    }
}
