package defpackage;

import j$.util.Optional;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csis extends fcyz implements fdat {
    int a;
    final /* synthetic */ csch b;
    final /* synthetic */ csit c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csis(fcxy fcxyVar, csch cschVar, csit csitVar) {
        super(2, fcxyVar);
        this.b = cschVar;
        this.c = csitVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csis) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x000f */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        if (r10 != r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ef, code lost:
    
        if (r10 != r0) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dhun dhunVar;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.a;
        try {
            try {
                if (r1 == 0) {
                    fctl.b(obj);
                    if (!((Boolean) crtr.d.e()).booleanValue()) {
                        ekrw ekrwVarG = csit.a.g();
                        ekrwVarG.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/util/spam/hades/OnDeviceStrangerDangerSpamProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 47, "OnDeviceStrangerDangerSpamProtection.kt")).q("ODSD disabled, skipping.");
                        return csdc.a();
                    }
                    csch cschVar = this.b;
                    this.a = 1;
                    obj = cschVar.c(this);
                    if (obj != fcylVar) {
                    }
                    return fcylVar;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        Closeable closeable = (Closeable) this.d;
                        fctl.b(obj);
                        r1 = closeable;
                        dhunVar = ((dhvp) obj).b;
                        fczl.a(r1, null);
                        eoff eoffVar = (dhunVar != dhun.b || dhunVar == dhun.c) ? eoff.SPAM : eoff.NO_VERDICT;
                        int i = csgh.a;
                        return new csdd(eoffVar, csgh.a(dhunVar), null, null, null, 28);
                    }
                    Closeable closeable2 = (Closeable) this.d;
                    fctl.b(obj);
                    r1 = closeable2;
                    dhunVar = ((dhvp) obj).b;
                    fczl.a(r1, null);
                    if (dhunVar != dhun.b) {
                    }
                    int i2 = csgh.a;
                    return new csdd(eoffVar, csgh.a(dhunVar), null, null, null, 28);
                }
                fctl.b(obj);
                String str = (String) obj;
                if (str == null || str.length() == 0) {
                    ekrw ekrwVarG2 = csit.a.g();
                    ekrwVarG2.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/shared/util/spam/hades/OnDeviceStrangerDangerSpamProtection$classify$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 53, "OnDeviceStrangerDangerSpamProtection.kt")).q("Skipping empty destination from ODSD check");
                    return csdc.a();
                }
                if (((Boolean) ((cczi) crtr.i.get()).e()).booleanValue() && ((Optional) this.c.b.b()).isPresent()) {
                    eieu eieuVarH = eiiy.h("OnDeviceStrangerDangerSpamProtection#runOdsd");
                    csgy csgyVar = (csgy) ((Optional) this.c.b.b()).get();
                    this.d = eieuVarH;
                    this.a = 2;
                    obj = csgyVar.a(str, this);
                    r1 = eieuVarH;
                } else {
                    eieu eieuVarH2 = eiiy.h("OnDeviceStrangerDangerSpamProtection#runOdsdV1");
                    eiju eijuVarA = ((csgi) this.c.c.b()).a(str);
                    eijuVarA.getClass();
                    this.d = eieuVarH2;
                    this.a = 3;
                    obj = fdxs.c(eijuVarA, this);
                    r1 = eieuVarH2;
                }
                return fcylVar;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csis csisVar = new csis(fcxyVar, this.b, this.c);
        csisVar.d = obj;
        return csisVar;
    }
}
