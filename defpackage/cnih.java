package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnih implements cmzw {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/tachygram/chat/penpal/PenpalAdditionalMetadataProvider");
    private static final dzfh e = new dzfh("PenpalAdditionalMetadataProvider::createMetadata");
    public final fcsu b;
    public final fcyh c;
    public final aubq d;
    private final fcsu f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnih(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcyh fcyhVar, aubq aubqVar, aubq aubqVar2, eqdb eqdbVar, eqeq eqeqVar) {
        fcyhVar.getClass();
        aubqVar.getClass();
        aubqVar2.getClass();
        eqdbVar.getClass();
        eqeqVar.getClass();
        this.f = fcsuVar;
        this.b = fcsuVar2;
        this.g = fcsuVar3;
        this.c = fcyhVar;
        this.d = aubqVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cnig cnigVar;
        Object obj;
        Throwable th;
        dzub dzubVar;
        if (fcxyVar instanceof cnig) {
            cnigVar = (cnig) fcxyVar;
            int i = cnigVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnigVar.d = i - Integer.MIN_VALUE;
            } else {
                cnigVar = new cnig(this, fcxyVar);
            }
        }
        Object obj2 = cnigVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cnigVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            dzuc dzucVar = (dzuc) this.g.b();
            dzub dzubVarD = dzucVar.d();
            try {
                cnik cnikVar = (cnik) ((Optional) this.f.b()).get();
                cnigVar.a = dzucVar;
                cnigVar.e = dzubVarD;
                cnigVar.d = 1;
                Object objA = cnikVar.a(cnigVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = dzucVar;
                obj2 = objA;
                dzubVar = dzubVarD;
            } catch (Throwable th2) {
                obj = dzucVar;
                th = th2;
                dzubVar = dzubVarD;
                ((dzuc) obj).f(dzubVar, e, null, dzua.ERROR);
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVar = cnigVar.e;
            obj = cnigVar.a;
            try {
                fctl.b(obj2);
            } catch (Throwable th3) {
                th = th3;
                ((dzuc) obj).f(dzubVar, e, null, dzua.ERROR);
                throw th;
            }
        }
        ((ekrd) a.e().h("com/google/android/apps/messaging/shared/tachygram/chat/penpal/PenpalAdditionalMetadataProvider", "retrieve", 59, "PenpalAdditionalMetadataProvider.kt")).q("Using Penpal GAIA OAuth2 SendMessage Tachygram path");
        fbrg fbrgVarA = cnij.a((String) obj2);
        ((dzuc) obj).f(dzubVar, e, null, fbrgVarA != null ? dzua.SUCCESS : dzua.ERROR);
        return fbrgVarA;
    }
}
