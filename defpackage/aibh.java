package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aibh extends cayv {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/restore/pwq/MessagesRestoreWorkItemHandler");
    public final awlc a;
    private final fdjx c;
    private final fcyh d;
    private final ahwe e;
    private final fcsu f;
    private final ahzu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aibh(fdjx fdjxVar, fcyh fcyhVar, ahwe ahweVar, awlc awlcVar, fcsu fcsuVar, ahzv ahzvVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        ahweVar.getClass();
        awlcVar.getClass();
        fcsuVar.getClass();
        ahzvVar.getClass();
        this.c = fdjxVar;
        this.d = fcyhVar;
        this.e = ahweVar;
        this.a = awlcVar;
        this.f = fcsuVar;
        this.g = ahzvVar.a(b, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        return caya.l().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("MessagesRestoreWorkItemHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = aiau.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        aiau aiauVar = (aiau) evuhVar;
        aiauVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new aibc(this, aiauVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ae, code lost:
    
        if (r9.a(r0) != r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00de, code lost:
    
        if (r10.e(r2, r9, r0) == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010d, code lost:
    
        if (r9.c(r2, r0) == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011d, code lost:
    
        if (r9.d(r2, r0) == r1) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(aiau aiauVar, fcxy fcxyVar) throws Throwable {
        aibd aibdVar;
        UUID uuid;
        if (fcxyVar instanceof aibd) {
            aibdVar = (aibd) fcxyVar;
            int i = aibdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aibdVar.c = i - Integer.MIN_VALUE;
            } else {
                aibdVar = new aibd(this, fcxyVar);
            }
        }
        Object obj = aibdVar.a;
        fcyl fcylVar = fcyl.a;
        switch (aibdVar.c) {
            case 0:
                fctl.b(obj);
                ahzu ahzuVar = this.g;
                int i2 = aiauVar.c;
                ahzuVar.f("Executing restore work, step=%s, stepNumber=%d", aian.a(i2), new Integer(aian.a(i2).h));
                evqs evqsVar = aiauVar.e;
                evqsVar.getClass();
                UUID uuidC = cobs.c(evqsVar);
                int iOrdinal = aian.a(aiauVar.c).ordinal();
                if (iOrdinal == 0) {
                    ahzuVar.h("Starting database restore [%s]", uuidC);
                    ahwe ahweVar = this.e;
                    aibdVar.c = 1;
                    break;
                } else if (iOrdinal == 1) {
                    ahzuVar.g("Starting attachment restore");
                    ahwe ahweVar2 = this.e;
                    aibdVar.c = 2;
                    break;
                } else {
                    if (iOrdinal == 2) {
                        ahzuVar.h("Starting to notify listeners [%s]", uuidC);
                        fcyh fcyhVar = this.d;
                        aibg aibgVar = new aibg(this, uuidC, null);
                        aibdVar.d = uuidC;
                        aibdVar.c = 4;
                        if (fdin.a(fcyhVar, aibgVar, aibdVar) != fcylVar) {
                            uuid = uuidC;
                            this.g.h("Notified MessageRestoreListeners [%s]", uuid);
                            return fctx.a;
                        }
                    } else if (iOrdinal == 3) {
                        ahzuVar.h("Starting to finalize restore [%s]", uuidC);
                        aiaf aiafVarB = aiaf.b((aiauVar.c == 5 ? (aiam) aiauVar.d : aiam.a).c);
                        if (aiafVarB == null) {
                            aiafVarB = aiaf.UNKNOWN;
                        }
                        ahwe ahweVar3 = this.e;
                        aibdVar.c = 3;
                        break;
                    } else if (iOrdinal == 4) {
                        ahzuVar.h("Starting to refresh conversations [%s]", uuidC);
                        azxa azxaVar = (azxa) this.f.b();
                        aibdVar.c = 5;
                        break;
                    } else {
                        if (iOrdinal != 5) {
                            ahzuVar.l("Unknown restore work type: %s", aian.a(aiauVar.c));
                            return fctx.a;
                        }
                        ahzuVar.g("Scheduling deferred cloud restores.");
                        aibdVar.c = 6;
                        throw new fcth((byte[]) null);
                    }
                    return fcylVar;
                }
            case 1:
            case 2:
            case 3:
                fctl.b(obj);
                return fctx.a;
            case 4:
                uuid = aibdVar.d;
                fctl.b(obj);
                this.g.h("Notified MessageRestoreListeners [%s]", uuid);
                return fctx.a;
            case 5:
                fctl.b(obj);
                ((azxa) this.f.b()).d();
                return fctx.a;
            case 6:
                fctl.b(obj);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
