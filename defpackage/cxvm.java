package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxvm extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cxvq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxvm(cxvq cxvqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cxvqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cxvm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r9 != r0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037 A[PHI: r1
      0x0037: PHI (r1v3 java.util.Iterator) = (r1v6 java.util.Iterator), (r1v7 java.util.Iterator), (r1v8 java.util.Iterator) binds: [B:11:0x0031, B:17:0x00d0, B:6:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00d0 -> B:12:0x0037). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        eiju eijuVarH;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            dghj dghjVar = (dghj) this.c.k.b();
            this.b = 1;
            obj = dghjVar.j(this);
        } else if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                Object obj2 = this.a;
                fctl.b(obj);
                it = obj2;
                final cejg cejgVar = (cejg) obj;
                final cfdx cfdxVar = new cfdx(cejgVar.j);
                eiju eijuVarG = eiju.g(cejgVar.o().c());
                eooz eoozVar = new eooz() { // from class: cein
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj3) {
                        byte[] bArr = (byte[]) obj3;
                        if (bArr == null || bArr.length == 0) {
                            throw new cekv("Phone registration is not ready for getting account info.");
                        }
                        cfdx cfdxVar2 = cfdxVar;
                        cejg cejgVar2 = cejgVar;
                        ezpo ezpoVarA = cejgVar2.u.a("RCS");
                        evqs evqsVarX = evqs.x(bArr);
                        ezpoVarA.copyOnWrite();
                        ezpp ezppVar = (ezpp) ezpoVarA.instance;
                        ezpp ezppVar2 = ezpp.a;
                        ezppVar.f = evqsVarX;
                        ezol ezolVarU = cejgVar2.u();
                        ezpoVarA.copyOnWrite();
                        ezpp ezppVar3 = (ezpp) ezpoVarA.instance;
                        ezolVarU.getClass();
                        ezppVar3.h = ezolVarU;
                        ezppVar3.b |= 2;
                        return cfdxVar2.c((ezpp) ezpoVarA.build());
                    }
                };
                eosd eosdVar = cejgVar.k;
                eijuVarH = eijuVarG.i(eoozVar, eosdVar).i(new eooz() { // from class: ceip
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj3) {
                        return cfdxVar.d(cejgVar.s, (eziq) obj3);
                    }
                }, cejgVar.q).i(new eooz() { // from class: ceiq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj3) {
                        return cfdxVar.e((ezis) obj3);
                    }
                }, eosdVar).h(new ejvr() { // from class: ceir
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj3) {
                        ekrg ekrgVar = cejg.a;
                        return null;
                    }
                }, eoqg.a);
                this.a = it;
                this.b = 3;
                it2 = it;
                if (fdxs.c(eijuVarH, this) != fcylVar) {
                }
                return fcylVar;
            }
            Object obj3 = this.a;
            fctl.b(obj);
            it2 = obj3;
            if (it2.hasNext()) {
                dggk dggkVar = (dggk) it2.next();
                ekrw ekrwVarH = cxvq.a.h();
                ekrwVarH.X(eksq.a, "BugleCms");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/ui/debug/cloudstore/CloudStoreDebugMenuProviderImpl$getPhoneAccountInfo$1", "invokeSuspend", 407, "CloudStoreDebugMenuProviderImpl.kt")).q("Getting MDE account info for a phone number.");
                eiju eijuVarB = ((cejj) this.c.l.b()).b(dggkVar.a);
                eijuVarB.getClass();
                this.a = it2;
                this.b = 2;
                obj = fdxs.c(eijuVarB, this);
                it = it2;
                if (obj != fcylVar) {
                    final cejg cejgVar2 = (cejg) obj;
                    final cfdx cfdxVar2 = new cfdx(cejgVar2.j);
                    eiju eijuVarG2 = eiju.g(cejgVar2.o().c());
                    eooz eoozVar2 = new eooz() { // from class: cein
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj32) {
                            byte[] bArr = (byte[]) obj32;
                            if (bArr == null || bArr.length == 0) {
                                throw new cekv("Phone registration is not ready for getting account info.");
                            }
                            cfdx cfdxVar22 = cfdxVar2;
                            cejg cejgVar22 = cejgVar2;
                            ezpo ezpoVarA = cejgVar22.u.a("RCS");
                            evqs evqsVarX = evqs.x(bArr);
                            ezpoVarA.copyOnWrite();
                            ezpp ezppVar = (ezpp) ezpoVarA.instance;
                            ezpp ezppVar2 = ezpp.a;
                            ezppVar.f = evqsVarX;
                            ezol ezolVarU = cejgVar22.u();
                            ezpoVarA.copyOnWrite();
                            ezpp ezppVar3 = (ezpp) ezpoVarA.instance;
                            ezolVarU.getClass();
                            ezppVar3.h = ezolVarU;
                            ezppVar3.b |= 2;
                            return cfdxVar22.c((ezpp) ezpoVarA.build());
                        }
                    };
                    eosd eosdVar2 = cejgVar2.k;
                    eijuVarH = eijuVarG2.i(eoozVar2, eosdVar2).i(new eooz() { // from class: ceip
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj32) {
                            return cfdxVar2.d(cejgVar2.s, (eziq) obj32);
                        }
                    }, cejgVar2.q).i(new eooz() { // from class: ceiq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj32) {
                            return cfdxVar2.e((ezis) obj32);
                        }
                    }, eosdVar2).h(new ejvr() { // from class: ceir
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj32) {
                            ekrg ekrgVar = cejg.a;
                            return null;
                        }
                    }, eoqg.a);
                    this.a = it;
                    this.b = 3;
                    it2 = it;
                    if (fdxs.c(eijuVarH, this) != fcylVar) {
                        if (it2.hasNext()) {
                            return fctx.a;
                        }
                    }
                }
                return fcylVar;
            }
        }
        it2 = ((Set) obj).iterator();
        if (it2.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cxvm(this.c, fcxyVar);
    }
}
