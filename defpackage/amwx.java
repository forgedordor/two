package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.time.Duration;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amwx implements amwr {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/content/download/DownloadContentManagerImpl");
    public final fcsu b;
    private final fcsu c;
    private final dqsn d;
    private final fcsu e;
    private final Context f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amwx(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, dqsn dqsnVar, fcsu fcsuVar3, Context context) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        dqsnVar.getClass();
        fcsuVar3.getClass();
        context.getClass();
        this.c = fcsuVar;
        this.b = fcsuVar2;
        this.d = dqsnVar;
        this.e = fcsuVar3;
        this.f = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.amwr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Uri uri, String str2, fcxy fcxyVar) throws Throwable {
        amww amwwVar;
        if (fcxyVar instanceof amww) {
            amwwVar = (amww) fcxyVar;
            int i = amwwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amwwVar.c = i - Integer.MIN_VALUE;
            } else {
                amwwVar = new amww(this, fcxyVar);
            }
        }
        Object objC = amwwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amwwVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarL = ((chvp) this.c.b()).l(str, uri, str2);
            eijuVarL.getClass();
            amwwVar.c = 1;
            objC = fdxs.c(eijuVarL, amwwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Uri uri2 = (Uri) objC;
        if (uri2 != null) {
            return uri2;
        }
        throw new RuntimeException("Failed to save attachment in local storage");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amwr
    public final Object b(final String str, Uri uri, String str2) throws IOException {
        String[] strArr = PartsTable.a;
        final bsjh bsjhVar = new bsjh();
        bsjhVar.ap("createMessagePartUpdateBuilder");
        bsjhVar.z(uri);
        if (le.m(str2)) {
            Rect rectG = ((cqsu) this.e.b()).g(uri, str2);
            bsjhVar.B(rectG.width());
            bsjhVar.p(rectG.height());
        } else if (le.z(str2)) {
            cqwn cqwnVar = new cqwn(this.f);
            Point point = new Point(-1, -1);
            Duration duration = Duration.ZERO;
            duration.getClass();
            Object objB = cqwnVar.b(uri, new ejvr() { // from class: amwu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    cqwn cqwnVar2 = (cqwn) obj;
                    Point pointB = cqwv.b(cqwnVar2);
                    Duration durationC = cqwv.c(cqwnVar2);
                    durationC.getClass();
                    return new amwv(pointB, durationC);
                }
            }, new amwv(point, duration));
            objB.getClass();
            amwv amwvVar = (amwv) objB;
            Point point2 = amwvVar.a;
            bsjhVar.B(point2.x);
            bsjhVar.p(point2.y);
            bsjhVar.l(amwvVar.b.toMillis());
        } else if (le.f(str2)) {
            bsjhVar.l(cqmz.b(this.f, uri));
        }
        this.d.d("DownloadContentManagerImpl#saveIncomingFileTransferInBugleDb", new Runnable() { // from class: amws
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                bbae bbaeVar = (bbae) this.a.b.b();
                String str3 = str;
                if (bbaeVar.h(str3, bsjhVar)) {
                    return;
                }
                ekrw ekrwVarJ = amwx.a.j();
                ekrwVarJ.X(eksq.a, "BugleRcs");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/api/messaging/message/content/download/DownloadContentManagerImpl", "saveIncomingFileTransferInBugleDb$lambda$0", 81, "DownloadContentManagerImpl.kt")).t("Failed to save incoming file transfer in BugleDb with partId: %s.", str3);
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amwr
    public final Object c(final String str, Uri uri) {
        String[] strArr = PartsTable.a;
        final bsjh bsjhVar = new bsjh();
        bsjhVar.ap("createMessagePartUpdateBuilder");
        bsjhVar.u(uri);
        this.d.d("DownloadContentManagerImpl#saveIncomingThumbnailTransferInBugleDb", new Runnable() { // from class: amwt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                bbae bbaeVar = (bbae) this.a.b.b();
                String str2 = str;
                if (bbaeVar.h(str2, bsjhVar)) {
                    return;
                }
                ekrw ekrwVarJ = amwx.a.j();
                ekrwVarJ.X(eksq.a, "BugleRcs");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/api/messaging/message/content/download/DownloadContentManagerImpl", "saveIncomingThumbnailTransferInBugleDb$lambda$1", 113, "DownloadContentManagerImpl.kt")).t("Failed to save incoming thumbnail in BugleDb with partId: %s.", str2);
            }
        });
        return fctx.a;
    }
}
