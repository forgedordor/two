package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wpk {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/SpatulaProcessor");
    public final fcyh a;
    public final fcsu b;
    private final fdjx d;
    private final efwo e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wpk(fcyh fcyhVar, fdjx fdjxVar, efwo efwoVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        efwoVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.a = fcyhVar;
        this.d = fdjxVar;
        this.e = efwoVar;
        this.b = fcsuVar;
        this.f = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        wpi wpiVar;
        if (fcxyVar instanceof wpi) {
            wpiVar = (wpi) fcxyVar;
            int i = wpiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wpiVar.c = i - Integer.MIN_VALUE;
            } else {
                wpiVar = new wpi(this, fcxyVar);
            }
        }
        Object objC = wpiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wpiVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (crtr.e() || crtr.g()) {
                csmf csmfVar = (csmf) this.f.b();
                efwo efwoVar = this.e;
                wpiVar.c = 1;
                objC = csmfVar.c(efwoVar, wpiVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        if (((csmb) objC).a) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdkf b(doif doifVar, Uri uri) {
        ekrw ekrwVarG = c.g();
        ekrwVarG.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/SpatulaProcessor", "invokeSpatulaClassification", 83, "SpatulaProcessor.kt")).D("Initiating Spatula classfication for [%s] of mediaType [%s]", uri, doifVar);
        if (fdbq.f(doifVar, doid.a)) {
            if (crtr.e()) {
                fdjx fdjxVar = this.d;
                fcyi fcyiVar = fcyi.a;
                return fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new wpg(null, this, uri));
            }
        } else if (fdbq.f(doifVar, doie.a) && crtr.g()) {
            fdjx fdjxVar2 = this.d;
            fcyi fcyiVar2 = fcyi.a;
            return fdin.b(fdjxVar2, eicg.a(fcyiVar2), fdjz.a, new wph(null, this, uri));
        }
        return null;
    }
}
