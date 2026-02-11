package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abyx extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ abyy c;
    final /* synthetic */ efwo d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abyx(abyy abyyVar, efwo efwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = abyyVar;
        this.d = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((abyx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00cc, code lost:
    
        if (defpackage.fdxs.c(r8, r7) != r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081 A[PHI: r1
      0x0081: PHI (r1v7 java.lang.Object) = (r1v18 java.lang.Object), (r1v19 java.lang.Object) binds: [B:18:0x007f, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009a A[PHI: r1
      0x009a: PHI (r1v8 java.lang.Object) = (r1v16 java.lang.Object), (r1v17 java.lang.Object) binds: [B:20:0x0098, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object objB;
        Object obj3;
        eiju eijuVarC;
        Object obj4;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            abyy abyyVar = this.c;
            ListenableFuture listenableFutureA = abyyVar.a.a(this.d);
            this.b = 1;
            if (fdxs.c(listenableFutureA, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                Object obj5 = this.a;
                fctl.b(obj);
                obj2 = obj5;
                cdlu cdluVar = (cdlu) this.c.e.b();
                obj2.getClass();
                this.a = obj2;
                this.b = 3;
                objB = cdluVar.b((Instant) obj2, this);
                obj3 = obj2;
                if (objB != fcylVar) {
                    abzk abzkVar = this.c.b;
                    eijuVarC = auvw.c(abzkVar.c, fcyi.a, fdjz.a, new abzj(abzkVar, null));
                    this.a = obj3;
                    this.b = 4;
                    obj4 = obj3;
                    if (fdxs.c(eijuVarC, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                Object obj6 = this.a;
                fctl.b(obj);
                obj3 = obj6;
                abzk abzkVar2 = this.c.b;
                eijuVarC = auvw.c(abzkVar2.c, fcyi.a, fdjz.a, new abzj(abzkVar2, null));
                this.a = obj3;
                this.b = 4;
                obj4 = obj3;
                if (fdxs.c(eijuVarC, this) != fcylVar) {
                    final cdku cdkuVar = (cdku) this.c.f.b();
                    obj4.getClass();
                    cmfo cmfoVar = cdkuVar.c;
                    final evvp evvpVarB = evxd.b((Instant) obj4);
                    eiju eijuVarH = cmfoVar.j(new ejvr() { // from class: cdko
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj7) {
                            cdjq cdjqVar = (cdjq) ((cdjt) obj7).toBuilder();
                            cdjqVar.copyOnWrite();
                            cdjt cdjtVar = (cdjt) cdjqVar.instance;
                            cdjtVar.b |= 16;
                            cdjtVar.f = true;
                            cdjqVar.copyOnWrite();
                            cdjt cdjtVar2 = (cdjt) cdjqVar.instance;
                            cdjtVar2.g = evvpVarB;
                            cdjtVar2.b |= 32;
                            return (cdjt) cdjqVar.build();
                        }
                    }).h(new ejvr() { // from class: cdkp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj7) {
                            cdkuVar.e();
                            return null;
                        }
                    }, cdkuVar.d);
                    this.a = null;
                    this.b = 5;
                }
                return fcylVar;
            }
            if (i != 4) {
                fctl.b(obj);
                ((ains) ((abzl) this.c.c.b()).a.b()).c("Bugle.UI.GAIA.AutoSignIn.NewUserSignedIn");
                return fctx.a;
            }
            Object obj7 = this.a;
            fctl.b(obj);
            obj4 = obj7;
            final cdku cdkuVar2 = (cdku) this.c.f.b();
            obj4.getClass();
            cmfo cmfoVar2 = cdkuVar2.c;
            final evvp evvpVarB2 = evxd.b((Instant) obj4);
            eiju eijuVarH2 = cmfoVar2.j(new ejvr() { // from class: cdko
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj72) {
                    cdjq cdjqVar = (cdjq) ((cdjt) obj72).toBuilder();
                    cdjqVar.copyOnWrite();
                    cdjt cdjtVar = (cdjt) cdjqVar.instance;
                    cdjtVar.b |= 16;
                    cdjtVar.f = true;
                    cdjqVar.copyOnWrite();
                    cdjt cdjtVar2 = (cdjt) cdjqVar.instance;
                    cdjtVar2.g = evvpVarB2;
                    cdjtVar2.b |= 32;
                    return (cdjt) cdjqVar.build();
                }
            }).h(new ejvr() { // from class: cdkp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj72) {
                    cdkuVar2.e();
                    return null;
                }
            }, cdkuVar2.d);
            this.a = null;
            this.b = 5;
        }
        abyy abyyVar2 = this.c;
        Instant instantF = ((cogw) abyyVar2.d.b()).f();
        cdlu cdluVar2 = (cdlu) abyyVar2.e.b();
        instantF.getClass();
        this.a = instantF;
        this.b = 2;
        Object objC = cdluVar2.c(2, instantF, 4, this);
        obj2 = instantF;
        if (objC != fcylVar) {
            cdlu cdluVar3 = (cdlu) this.c.e.b();
            obj2.getClass();
            this.a = obj2;
            this.b = 3;
            objB = cdluVar3.b((Instant) obj2, this);
            obj3 = obj2;
            if (objB != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new abyx(this.c, this.d, fcxyVar);
    }
}
