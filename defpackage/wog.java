package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wog implements wob {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/copier/LegacyAttachmentCopier");
    public final Context a;
    public final bxfu b;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wog(Context context, fcyh fcyhVar, bxfu bxfuVar) {
        context.getClass();
        fcyhVar.getClass();
        bxfuVar.getClass();
        this.a = context;
        this.d = fcyhVar;
        this.b = bxfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.wob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, fcxy fcxyVar) throws Throwable {
        woc wocVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof woc) {
            wocVar = (woc) fcxyVar;
            int i = wocVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wocVar.c = i - Integer.MIN_VALUE;
            } else {
                wocVar = new woc(this, fcxyVar);
            }
        }
        Object obj = wocVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wocVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("LegacyAttachmentCopier#copy");
            try {
                ekrw ekrwVarF = c.f();
                ekrwVarF.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/copier/LegacyAttachmentCopier", "copy", 37, "LegacyAttachmentCopier.kt")).t("Copying %s in scratch space", uri);
                fcyh fcyhVarA = eicg.a(this.d);
                wod wodVar = new wod(null, this, uri);
                wocVar.d = eieuVarH;
                wocVar.c = 1;
                Object objA = fdin.a(fcyhVarA, wodVar, wocVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = wocVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        Uri uri2 = (Uri) obj;
        fczl.a(eieuVar, null);
        return uri2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.wob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Uri uri, fcxy fcxyVar) throws Throwable {
        woe woeVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof woe) {
            woeVar = (woe) fcxyVar;
            int i = woeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                woeVar.c = i - Integer.MIN_VALUE;
            } else {
                woeVar = new woe(this, fcxyVar);
            }
        }
        Object obj = woeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = woeVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = woeVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        if (!c(uri)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        eieu eieuVarH = eiiy.h("LegacyAttachmentCopier#delete");
        try {
            ekrw ekrwVarF = c.f();
            ekrwVarF.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/copier/LegacyAttachmentCopier", "delete", 49, "LegacyAttachmentCopier.kt")).t("Deleting copy %s from scratch space", uri);
            fcyh fcyhVarA = eicg.a(this.d);
            wof wofVar = new wof(null, this, uri);
            woeVar.d = eieuVarH;
            woeVar.c = 1;
            if (fdin.a(fcyhVarA, wofVar, woeVar) == fcylVar) {
                return fcylVar;
            }
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wob
    public final boolean c(Uri uri) {
        uri.getClass();
        return this.b.j(uri);
    }
}
