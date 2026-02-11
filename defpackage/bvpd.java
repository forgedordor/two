package defpackage;

import defpackage.bvot;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvpd extends fcyz implements fdat {
    int a;
    final /* synthetic */ bvot b;
    final /* synthetic */ efwo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvpd(bvot bvotVar, efwo efwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bvotVar;
        this.c = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvpd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
    
        if (defpackage.fdxs.c(r8, r7) != r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a A[Catch: all -> 0x001c, PHI: r8
      0x008a: PHI (r8v21 java.lang.Object) = (r8v10 java.lang.Object), (r8v0 java.lang.Object) binds: [B:23:0x0088, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:6:0x000f, B:7:0x0014, B:24:0x008a, B:8:0x0018, B:18:0x0047, B:20:0x004f, B:22:0x0076, B:13:0x0022, B:15:0x0032), top: B:30:0x0009 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Throwable th) {
            this.b.e.s("Error while switching Gaia device pairing", th);
        }
        if (i == 0) {
            fctl.b(obj);
            bvot bvotVar = this.b;
            if (((aqpb) bvotVar.d.b()).a()) {
                eiju eijuVarB = ((bvll) bvotVar.a.b()).b();
                this.a = 1;
                obj = fdxs.c(eijuVarB, this);
                if (obj == fcylVar) {
                }
            } else {
                bvpj bvpjVar = bvpk.a;
                efwo efwoVar = this.c;
                bvpc bvpcVar = new bvpc(this.b, null);
                this.a = 2;
                obj = bvpjVar.b(efwoVar, 3, bvpcVar, this);
                if (obj != fcylVar) {
                    eiju eijuVarC = ((bvot.a) obj).aI().c();
                    this.a = 3;
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
            eiju eijuVarC2 = ((bvot.a) obj).aI().c();
            this.a = 3;
        }
        if (!((Boolean) obj).booleanValue()) {
            cqce cqceVar = this.b.e;
            ekrd ekrdVar = (ekrd) cqce.a.e();
            ekrdVar.X(eksq.a, cqceVar.b);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingOptOutManagerImpl$switchGaiaPairing$1", "invokeSuspend", 164, "GaiaDevicePairingOptOutManagerImpl.kt")).q("Cannot switch gaia pairing, device cannot register for gaia pairing");
            return fctx.a;
        }
        bvpj bvpjVar2 = bvpk.a;
        efwo efwoVar2 = this.c;
        bvpc bvpcVar2 = new bvpc(this.b, null);
        this.a = 2;
        obj = bvpjVar2.b(efwoVar2, 3, bvpcVar2, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvpd(this.b, this.c, fcxyVar);
    }
}
