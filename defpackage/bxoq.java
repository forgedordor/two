package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import com.google.android.rcs.client.messaging.data.ContentType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxoq {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3");
    public final coua a;
    public final cqsu b;
    private final Context d;
    private final fcyh e;
    private final bxng f;
    private final bxoj g;
    private final fcsu h;
    private final cqtc i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxoq(Context context, fcyh fcyhVar, bxng bxngVar, bxoj bxojVar, fcsu fcsuVar, coua couaVar, cqsu cqsuVar, cqtc cqtcVar) {
        context.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        couaVar.getClass();
        cqsuVar.getClass();
        cqtcVar.getClass();
        this.d = context;
        this.e = fcyhVar;
        this.f = bxngVar;
        this.g = bxojVar;
        this.h = fcsuVar;
        this.a = couaVar;
        this.b = cqsuVar;
        this.i = cqtcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean e(ContentType contentType) {
        return le.n(contentType.toString(), false);
    }

    /* JADX DEBUG: Class process forced to load method for inline: bxny.a(bxnv):bxnx */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(athh athhVar, Uri uri, ContentType contentType, long j, fcxy fcxyVar) throws Throwable {
        bxol bxolVar;
        if (fcxyVar instanceof bxol) {
            bxolVar = (bxol) fcxyVar;
            int i = bxolVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bxolVar.c = i - Integer.MIN_VALUE;
            } else {
                bxolVar = new bxol(this, fcxyVar);
            }
        }
        Object objA = bxolVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bxolVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e);
            bxok bxokVar = new bxok(null, this, uri, contentType, j);
            bxolVar.d = athhVar;
            bxolVar.c = 1;
            objA = fdin.a(fcyhVarA, bxokVar, bxolVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athhVar = bxolVar.d;
            fctl.b(objA);
        }
        byte[] bArr = (byte[]) objA;
        if (bArr == null) {
            ekrw ekrwVarJ = c.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3", "createThumbnail", 158, "ResizingManagerV3.kt")).q("Could not generate preview.");
            bxnv bxnvVar = (bxnv) bxnx.a.createBuilder();
            bxnvVar.getClass();
            bxny.d(7, bxnvVar);
            return bxny.a(bxnvVar);
        }
        bxnv bxnvVar2 = (bxnv) bxnx.a.createBuilder();
        bxnvVar2.getClass();
        bxny.d(3, bxnvVar2);
        bxny.b(auby.c("image/jpeg"), bxnvVar2);
        evqs evqsVarX = evqs.x(bArr);
        bxnvVar2.copyOnWrite();
        bxnx bxnxVar = (bxnx) bxnvVar2.instance;
        bxnxVar.b |= 2;
        bxnxVar.f = evqsVarX;
        return bxny.a(bxnvVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(athh athhVar, Uri uri, ContentType contentType, long j, String str, fcxy fcxyVar) {
        try {
            return c(athhVar, uri, contentType, j, this.i.a(j), str, fcxyVar);
        } catch (evtj e) {
            ekrw ekrwVarJ = c.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(coie.j, athhVar);
            ((ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3", "resize", 72, "ResizingManagerV3.kt")).t("Unable to get image compression long dimension from setting for input uri: %s", uri);
            bxnv bxnvVar = (bxnv) bxnx.a.createBuilder();
            bxnvVar.getClass();
            bxny.d(4, bxnvVar);
            emke emkeVar = (emke) emki.a.createBuilder();
            emkeVar.getClass();
            emkeVar.copyOnWrite();
            emki emkiVar = (emki) emkeVar.instance;
            emkiVar.v = emkd.a(20);
            emkiVar.b |= 524288;
            evsn evsnVarBuild = emkeVar.build();
            evsnVarBuild.getClass();
            bxny.c((emki) evsnVarBuild, bxnvVar);
            return bxny.a(bxnvVar);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: bxnu.a(bxns):bxnt */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v21, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(athh athhVar, Uri uri, ContentType contentType, long j, int i, String str, fcxy fcxyVar) throws Throwable {
        bxon bxonVar;
        ContentType contentTypeF;
        bxnl bxnlVarA;
        athh athhVar2 = athhVar;
        if (fcxyVar instanceof bxon) {
            bxonVar = (bxon) fcxyVar;
            int i2 = bxonVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bxonVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bxonVar = new bxon(this, fcxyVar);
            }
        }
        Object obj = bxonVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = bxonVar.d;
        if (i3 == 0) {
            fctl.b(obj);
            if (contentType == null) {
                String strJ = cqmz.j(this.d, uri);
                contentTypeF = strJ != null ? auby.f(strJ) : null;
            } else {
                contentTypeF = contentType;
            }
            ekrg ekrgVar = c;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrz ekrzVar2 = coie.j;
            ekrdVar.X(ekrzVar2, athhVar2);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3", "resize", 109, "ResizingManagerV3.kt")).D("Original content type: %s. Resolved content type: %s", contentType, contentTypeF);
            if (contentTypeF == null || !(e(contentTypeF) || le.z(contentTypeF.toString()))) {
                ekrw ekrwVarJ = ekrgVar.j();
                ekrwVarJ.X(ekrzVar, "BugleFileTransfer");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                ekrdVar2.X(ekrzVar2, athhVar2);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3", "resize", 114, "ResizingManagerV3.kt")).t("Input uri %s is not resizable", uri);
                ((ains) this.h.b()).c("Bugle.Media.Attachment.Resize.UnsupportedType.Count");
                bxnv bxnvVar = (bxnv) bxnx.a.createBuilder();
                bxnvVar.getClass();
                bxny.d(7, bxnvVar);
                return bxny.a(bxnvVar);
            }
            ekrw ekrwVarH2 = ekrgVar.h();
            ekrwVarH2.X(ekrzVar, "BugleFileTransfer");
            ekrd ekrdVar3 = (ekrd) ekrwVarH2;
            ekrdVar3.X(ekrzVar2, athhVar2);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3", "resize", 120, "ResizingManagerV3.kt")).q("Starting resizing.");
            bxns bxnsVar = (bxns) bxnt.a.createBuilder();
            bxnsVar.getClass();
            String string = uri.toString();
            string.getClass();
            bxnu.b(string, bxnsVar);
            bxnu.c(j, bxnsVar);
            bxnsVar.copyOnWrite();
            bxnt bxntVar = (bxnt) bxnsVar.instance;
            bxntVar.b |= 4;
            bxntVar.e = i;
            str.getClass();
            bxnsVar.copyOnWrite();
            bxnt bxntVar2 = (bxnt) bxnsVar.instance;
            bxntVar2.b |= 8;
            bxntVar2.f = str;
            bxnt bxntVarA = bxnu.a(bxnsVar);
            if (e(contentTypeF)) {
                Rect rectG = this.b.g(uri, contentTypeF.toString());
                bxng bxngVar = this.f;
                Context context = (Context) bxngVar.a.b();
                context.getClass();
                eosc eoscVar = (eosc) bxngVar.c.b();
                eoscVar.getClass();
                bxnlVarA = new bxnf(context, bxngVar.b, eoscVar, bxntVarA, contentTypeF, rectG);
            } else {
                bxnlVarA = this.g.a(bxntVarA, contentTypeF);
            }
            fcyh fcyhVarA = eicg.a(this.e);
            bxom bxomVar = new bxom(null, bxnlVarA);
            bxonVar.e = athhVar2;
            bxonVar.a = bxnlVarA;
            bxonVar.d = 1;
            if (fdin.a(fcyhVarA, bxomVar, bxonVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = bxonVar.a;
            athh athhVar3 = bxonVar.e;
            fctl.b(obj);
            bxnlVarA = obj2;
            athhVar2 = athhVar3;
        }
        ekrw ekrwVarH3 = c.h();
        ekrwVarH3.X(eksq.a, "BugleFileTransfer");
        ekrd ekrdVar4 = (ekrd) ekrwVarH3;
        ekrdVar4.X(coie.j, athhVar2);
        ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3", "resize", 133, "ResizingManagerV3.kt")).q("Finished resizing.");
        bxnv bxnvVar2 = (bxnv) bxnx.a.createBuilder();
        bxnvVar2.getClass();
        bxnl bxnlVar = bxnlVarA;
        bxny.d(bxnlVar.d(), bxnvVar2);
        ContentType contentType2 = bxnlVar.e;
        if (contentType2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        bxny.b(auby.a(contentType2), bxnvVar2);
        String string2 = bxnlVar.b.toString();
        string2.getClass();
        bxnvVar2.copyOnWrite();
        ((bxnx) bxnvVar2.instance).d = string2;
        emki emkiVarB = bxnlVar.b();
        emkiVarB.getClass();
        bxny.c(emkiVarB, bxnvVar2);
        return bxny.a(bxnvVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Uri uri, fcxy fcxyVar) throws Throwable {
        bxop bxopVar;
        bxnf bxnfVarA;
        if (fcxyVar instanceof bxop) {
            bxopVar = (bxop) fcxyVar;
            int i = bxopVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bxopVar.c = i - Integer.MIN_VALUE;
            } else {
                bxopVar = new bxop(this, fcxyVar);
            }
        }
        Object objA = bxopVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bxopVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            bxns bxnsVar = (bxns) bxnt.a.createBuilder();
            bxnsVar.getClass();
            String string = uri.toString();
            string.getClass();
            bxnu.b(string, bxnsVar);
            bxnu.c(1048576L, bxnsVar);
            bxnfVarA = this.f.a(bxnu.a(bxnsVar), null);
            fcyh fcyhVarA = eicg.a(this.e);
            bxoo bxooVar = new bxoo(null, bxnfVarA);
            bxopVar.d = bxnfVarA;
            bxopVar.c = 1;
            objA = fdin.a(fcyhVarA, bxooVar, bxopVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bxnfVarA = bxopVar.d;
            fctl.b(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            return bxnfVarA.b;
        }
        ekrw ekrwVarJ = c.j();
        ekrwVarJ.X(eksq.a, "BugleFileTransfer");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/resizing/v3/ResizingManagerV3", "resizeGroupIcon", 181, "ResizingManagerV3.kt")).q("Failed to resize group icon.");
        return null;
    }
}
