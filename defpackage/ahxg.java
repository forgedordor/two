package defpackage;

import java.io.File;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahxg extends fcyz implements fdap {
    int a;
    final /* synthetic */ ahxy b;
    final /* synthetic */ UUID c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahxg(ahxy ahxyVar, UUID uuid, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = ahxyVar;
        this.c = uuid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b5, code lost:
    
        if (r7.s(r1, r2, r6) == r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[PHI: r7
      0x0078: PHI (r7v21 java.lang.Object) = (r7v20 java.lang.Object), (r7v0 java.lang.Object) binds: [B:19:0x0076, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ahwd ahwdVar = (ahwd) this.b.b.b();
            UUID uuid = this.c;
            this.a = 1;
            obj = ahwdVar.o(uuid, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                fctl.b(obj);
                ahwd ahwdVar2 = (ahwd) this.b.b.b();
                UUID uuid2 = this.c;
                this.a = 3;
                obj = ahwdVar2.n(uuid2, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            fctl.b(obj);
            if (i != 3) {
                if (i == 4) {
                }
                return fctx.a;
            }
            aiad aiadVar = (aiad) obj;
            File file = null;
            if (aiadVar != null && (str = aiadVar.e) != null) {
                file = new File(str);
            }
            if (file == null) {
                ahxy ahxyVar = this.b;
                UUID uuid3 = this.c;
                ahxyVar.k(enzp.DO_BUGLE_DATABASE_RESTORE, uuid3);
                throw new IllegalStateException(a.h(uuid3, "No ActiveRestoreExecution found for sessionId [", "]"));
            }
            ahxy ahxyVar2 = this.b;
            ayso aysoVar = (ayso) ahxyVar2.e.b();
            this.a = 4;
            if (aysoVar.a(file, ((ahzj) ahxyVar2.k).a, this) != fcylVar) {
            }
            return fcylVar;
            ahwd ahwdVar3 = (ahwd) this.b.b.b();
            UUID uuid4 = this.c;
            aiaf aiafVar = aiaf.DATABASE_RESTORE_COMPLETE;
            this.a = 5;
        }
        obj.getClass();
        if (((ahto) obj).c == aiaf.CREATED) {
            String[] strArr = bmkn.a;
            bmkd bmkdVar = new bmkd();
            bmkdVar.e();
            bmkdVar.d();
            ahwd ahwdVar4 = (ahwd) this.b.b.b();
            UUID uuid5 = this.c;
            aiaf aiafVar2 = aiaf.DATABASE_RESTORING;
            this.a = 2;
            if (ahwdVar4.s(uuid5, aiafVar2, this) != fcylVar) {
            }
            return fcylVar;
        }
        ahwd ahwdVar22 = (ahwd) this.b.b.b();
        UUID uuid22 = this.c;
        this.a = 3;
        obj = ahwdVar22.n(uuid22, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new ahxg(this.b, this.c, (fcxy) obj).b(fctx.a);
    }
}
