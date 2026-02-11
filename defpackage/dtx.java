package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dtx extends fcyy implements fdat {
    int a;
    final /* synthetic */ fdap b;
    final /* synthetic */ fdae c;
    final /* synthetic */ fdae d;
    final /* synthetic */ fdat e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtx(fdap fdapVar, fdae fdaeVar, fdae fdaeVar2, fdat fdatVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = fdapVar;
        this.c = fdaeVar;
        this.d = fdaeVar2;
        this.e = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dtx) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[Catch: CancellationException -> 0x009b, TryCatch #0 {CancellationException -> 0x009b, blocks: (B:7:0x0010, B:26:0x006b, B:28:0x0073, B:30:0x0080, B:32:0x008c, B:33:0x008f, B:34:0x0092, B:10:0x0018, B:20:0x0045, B:22:0x0049, B:13:0x0020, B:18:0x0037, B:16:0x002c), top: B:41:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[Catch: CancellationException -> 0x009b, TryCatch #0 {CancellationException -> 0x009b, blocks: (B:7:0x0010, B:26:0x006b, B:28:0x0073, B:30:0x0080, B:32:0x008c, B:33:0x008f, B:34:0x0092, B:10:0x0018, B:20:0x0045, B:22:0x0049, B:13:0x0020, B:18:0x0037, B:16:0x002c), top: B:41:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092 A[Catch: CancellationException -> 0x009b, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x009b, blocks: (B:7:0x0010, B:26:0x006b, B:28:0x0073, B:30:0x0080, B:32:0x008c, B:33:0x008f, B:34:0x0092, B:10:0x0018, B:20:0x0045, B:22:0x0049, B:13:0x0020, B:18:0x0037, B:16:0x002c), top: B:41:0x0006 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        ise iseVar;
        ire ireVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                ireVar = (ire) this.f;
                this.f = ireVar;
                this.a = 1;
                obj = dzm.g(ireVar, null, this, 2);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                if (i != 2) {
                    ireVar2 = (ire) this.f;
                    fctl.b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        this.d.invoke();
                    } else {
                        List list = ireVar2.p().a;
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ise iseVar2 = (ise) list.get(i2);
                            if (irt.e(iseVar2)) {
                                iseVar2.b();
                            }
                        }
                    }
                    return fctx.a;
                }
                ireVar = (ire) this.f;
                fctl.b(obj);
                iseVar = (ise) obj;
                if (iseVar != null) {
                    this.b.invoke(new ihs(iseVar.c));
                    long j = iseVar.a;
                    final fdat fdatVar = this.e;
                    fdap fdapVar = new fdap() { // from class: dtw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            ise iseVar3 = (ise) obj2;
                            fdatVar.a(iseVar3, new ihs(irt.a(iseVar3)));
                            iseVar3.b();
                            return fctx.a;
                        }
                    };
                    this.f = ireVar;
                    this.a = 3;
                    obj = duh.j(ireVar, j, fdapVar, this);
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    ireVar2 = ireVar;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return fctx.a;
            }
            ireVar = (ire) this.f;
            fctl.b(obj);
            long j2 = ((ise) obj).a;
            this.f = ireVar;
            this.a = 2;
            obj = duh.f(ireVar, j2, this);
            if (obj != fcylVar) {
                iseVar = (ise) obj;
                if (iseVar != null) {
                }
                return fctx.a;
            }
            return fcylVar;
        } catch (CancellationException e) {
            this.d.invoke();
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dtx dtxVar = new dtx(this.b, this.c, this.d, this.e, fcxyVar);
        dtxVar.f = obj;
        return dtxVar;
    }
}
