package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.function.Function$CC;
import java.io.File;
import java.util.List;
import java.util.function.Function;
import org.chromium.net.CronetException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzps implements caar {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor");
    private static final List b = fcva.g(bvdl.CMS_MEDIA_DOWNLOAD_NOT_STARTED, bvdl.CMS_MEDIA_DOWNLOAD_FAILED, bvdl.CMS_MEDIA_DOWNLOADING);
    private final axlf c;
    private final bzop d;
    private final bzqa e;
    private final Context f;
    private final cqmr g;
    private final feav h;
    private final aukz i;
    private final appe j;
    private final appu k;
    private final cogw l;
    private final aqef m;
    private final fcsu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzps(axlf axlfVar, bzop bzopVar, bzqa bzqaVar, Context context, cqmr cqmrVar, feav feavVar, aukz aukzVar, appe appeVar, appu appuVar, cogw cogwVar, aqef aqefVar, fcsu fcsuVar) {
        axlfVar.getClass();
        context.getClass();
        cqmrVar.getClass();
        feavVar.getClass();
        aukzVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        this.c = axlfVar;
        this.d = bzopVar;
        this.e = bzqaVar;
        this.f = context;
        this.g = cqmrVar;
        this.h = feavVar;
        this.i = aukzVar;
        this.j = appeVar;
        this.k = appuVar;
        this.l = cogwVar;
        this.m = aqefVar;
        this.n = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cbcw f(Exception exc, String str, MessageIdType messageIdType, ConversationIdType conversationIdType) {
        boolean z = this.k.a() ? (exc instanceof CronetException) || (exc instanceof fbtf) : exc instanceof CronetException;
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleCmsMediaRestore");
        ((ekrd) ((ekrd) ekrwVarJ).g(exc).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor", "failWithException", 294, "CmsLocalMediaRestoreWorkItemProcessor.kt")).D("Unexpected exception occurred during media restore for part %s. Failing %s retry.", str, true != z ? "without" : "with");
        this.e.b(((Boolean) ((cczi) cpxw.n.get()).e()).booleanValue() ? bvdl.CMS_MEDIA_DOWNLOAD_FAILED : bvdl.CMS_MEDIA_DOWNLOAD_NOT_STARTED, conversationIdType, messageIdType, str);
        return z ? cbcw.m() : cbcw.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(Throwable th, int i) {
        this.i.w(7, i, th, 0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((cand) obj).c;
    }

    /* JADX DEBUG: Class process forced to load method for inline: emly.a(emcy):emcz */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r12v6, types: [cmfo, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cand candVar, fcxy fcxyVar) throws Throwable {
        bzpo bzpoVar;
        evvp evvpVarC;
        Object objC;
        long j;
        cand candVar2 = candVar;
        if (fcxyVar instanceof bzpo) {
            bzpoVar = (bzpo) fcxyVar;
            int i = bzpoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzpoVar.d = i - Integer.MIN_VALUE;
            } else {
                bzpoVar = new bzpo(this, fcxyVar);
            }
        }
        Object obj = bzpoVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bzpoVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            cana canaVar = candVar2.f;
            if (canaVar == null) {
                canaVar = cana.a;
            }
            int iB = canc.b(canaVar.d);
            if (iB != 0 && iB == 2) {
                return fctx.a;
            }
            evvpVarC = evxc.c(this.l.f().toEpochMilli());
            evvpVarC.getClass();
            Instant instantD = evxd.d(evvpVarC);
            evvp evvpVar = candVar2.e;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            long millis = eooc.a(instantD, evxd.d(evvpVar)).toMillis();
            cana canaVar2 = candVar2.f;
            if (canaVar2 == null) {
                canaVar2 = cana.a;
            }
            double d = (canaVar2.c / millis) * 1000.0d;
            emcy emcyVar = (emcy) emcz.a.createBuilder();
            emcyVar.getClass();
            emly.g(3, emcyVar);
            cana canaVar3 = candVar2.f;
            if (canaVar3 == null) {
                canaVar3 = cana.a;
            }
            emly.f(canaVar3.c, emcyVar);
            emly.d(millis, emcyVar);
            emly.c(d, emcyVar);
            emly.e(emec.MEDIA_RESTORE, emcyVar);
            emly.b(true, emcyVar);
            this.i.o(emly.a(emcyVar));
            aurx aurxVar = (aurx) this.n.b();
            eiju eijuVarH = aurxVar.e.get().h().h(new ejvr() { // from class: auri
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    evrj evrjVar = ((aumq) obj2).R;
                    return evrjVar == null ? evrj.a : evrjVar;
                }
            }, aurxVar.f);
            bzpoVar.e = candVar2;
            bzpoVar.f = evvpVarC;
            bzpoVar.a = millis;
            bzpoVar.d = 1;
            objC = fdxs.c(eijuVarH, bzpoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            j = millis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = bzpoVar.a;
            evvp evvpVar2 = bzpoVar.f;
            cand candVar3 = bzpoVar.e;
            fctl.b(obj);
            evvpVarC = evvpVar2;
            candVar2 = candVar3;
            objC = obj;
        }
        objC.getClass();
        long millis2 = evxd.c((evrj) objC).toMillis();
        cana canaVar4 = candVar2.f;
        if (canaVar4 == null) {
            canaVar4 = cana.a;
        }
        double d2 = (canaVar4.c / millis2) * 1000.0d;
        emcy emcyVar2 = (emcy) emcz.a.createBuilder();
        emcyVar2.getClass();
        emly.g(3, emcyVar2);
        cana canaVar5 = candVar2.f;
        if (canaVar5 == null) {
            canaVar5 = cana.a;
        }
        emly.f(canaVar5.c, emcyVar2);
        emly.d(millis2, emcyVar2);
        emly.c(d2, emcyVar2);
        emly.e(emec.MEDIA_RESTORE, emcyVar2);
        emly.b(false, emcyVar2);
        this.i.o(emly.a(emcyVar2));
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor", "logMediaDownloadStageEvent", 369, "CmsLocalMediaRestoreWorkItemProcessor.kt");
        evvp evvpVar3 = candVar2.e;
        if (evvpVar3 == null) {
            evvpVar3 = evvp.a;
        }
        evvpVar3.getClass();
        Instant instantD2 = evxd.d(evvpVar3);
        evvpVarC.getClass();
        Instant instantD3 = evxd.d(evvpVarC);
        cana canaVar6 = candVar2.f;
        if (canaVar6 == null) {
            canaVar6 = cana.a;
        }
        ekrdVar.K("CMS initial restore media download completed: started at %s and ended at %s. %s files were downloaded with a user-perceived duration of %s ms and a work duration of %s ms.", instantD2, instantD3, new Integer(canaVar6.c), new Long(j), new Long(millis2));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0060 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: android.net.Uri */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0260 A[Catch: all -> 0x02ac, Exception -> 0x02ae, TRY_ENTER, TRY_LEAVE, TryCatch #15 {Exception -> 0x02ae, all -> 0x02ac, blocks: (B:68:0x0260, B:79:0x02b4, B:80:0x02f8), top: B:132:0x025e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x030f A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:15:0x0057, B:71:0x0285, B:87:0x0307, B:89:0x030f, B:90:0x0312), top: B:122:0x0035 }] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3, types: [fcyl, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, int i, cayy cayyVar, fcxy fcxyVar) throws Throwable {
        bzpr bzprVar;
        feav feavVar;
        String str2;
        cayy cayyVar2;
        feav feavVar2;
        int i2;
        int i3;
        MessageIdType messageIdTypeV;
        ConversationIdType conversationIdTypeU;
        String str3;
        String strG;
        String str4;
        String strI;
        String str5;
        String str6;
        String str7;
        cbcw cbcwVarK;
        String str8;
        int i4;
        ConversationIdType conversationIdType;
        Object objC;
        MessageIdType messageIdType;
        byte[] bArr;
        PartsTable.BindData bindData;
        String str9;
        bzop bzopVar;
        String str10;
        feav feavVar3;
        String str11;
        PartsTable.BindData bindData2;
        Uri uri;
        Uri uri2;
        ConversationIdType conversationIdType2;
        MessageIdType messageIdType2;
        String str12;
        Uri uri3;
        Uri uriE;
        Uri uri4;
        if (fcxyVar instanceof bzpr) {
            bzprVar = (bzpr) fcxyVar;
            int i5 = bzprVar.i;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                bzprVar.i = i5 - Integer.MIN_VALUE;
            } else {
                bzprVar = new bzpr(this, fcxyVar);
            }
        }
        bzpr bzprVar2 = bzprVar;
        Object objC2 = bzprVar2.g;
        Uri uri5 = fcyl.a;
        int i6 = bzprVar2.i;
        String str13 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor";
        try {
            try {
                if (i6 == 0) {
                    fctl.b(objC2);
                    feav feavVar4 = this.h;
                    str2 = str;
                    bzprVar2.j = str2;
                    cayyVar2 = cayyVar;
                    bzprVar2.a = cayyVar2;
                    bzprVar2.b = feavVar4;
                    bzprVar2.f = i;
                    bzprVar2.i = 1;
                    if (feavVar4.b(bzprVar2) != uri5) {
                        feavVar2 = feavVar4;
                        i2 = i;
                    }
                    return uri5;
                }
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i4 = bzprVar2.f;
                            uri4 = (Uri) bzprVar2.e;
                            uri3 = (Uri) bzprVar2.d;
                            conversationIdType2 = (ConversationIdType) bzprVar2.c;
                            messageIdType2 = (MessageIdType) bzprVar2.b;
                            feavVar2 = (feav) bzprVar2.a;
                            str12 = bzprVar2.j;
                            try {
                                fctl.b(objC2);
                                str5 = "restoreMediaFromCms";
                                str8 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor";
                                ekrw ekrwVarH = a.h();
                                ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
                                ((ekrd) ekrwVarH.h(str8, str5, 258, "CmsLocalMediaRestoreWorkItemProcessor.kt")).D("Restoring media from Cms completed successfully. partId=%s localUri=%s", str12, uri4);
                                cbcwVarK = cbcw.i();
                                bxlf.i(this.f, uri3);
                            } catch (Exception e) {
                                e = e;
                                if (this.j.a()) {
                                    g(e, i4);
                                }
                                messageIdType2.getClass();
                                conversationIdType2.getClass();
                                cbcwVarK = f(e, str12, messageIdType2, conversationIdType2);
                                bxlf.i(this.f, uri3);
                                feavVar2.d();
                                return cbcwVarK;
                            }
                            feavVar2.d();
                            return cbcwVarK;
                        }
                        int i7 = bzprVar2.f;
                        String str14 = (String) bzprVar2.e;
                        conversationIdType = (ConversationIdType) bzprVar2.d;
                        messageIdTypeV = (MessageIdType) bzprVar2.c;
                        PartsTable.BindData bindData3 = (PartsTable.BindData) bzprVar2.b;
                        feavVar = (feav) bzprVar2.a;
                        String str15 = bzprVar2.j;
                        try {
                            try {
                                fctl.b(objC2);
                                str4 = "Failed to persist media for Part Id ";
                                str10 = str14;
                                feavVar3 = feavVar;
                                bindData2 = bindData3;
                                str3 = "%s";
                                str5 = "restoreMediaFromCms";
                                str8 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor";
                                str11 = str15;
                                i4 = i7;
                            } catch (Exception e2) {
                                e = e2;
                                str2 = str15;
                                i4 = i7;
                            }
                        } catch (Throwable th) {
                            th = th;
                            feavVar.d();
                            throw th;
                        }
                        try {
                            uri = (Uri) objC2;
                            try {
                                Context context = this.f;
                                uriE = cqmz.e(context, uri, new File(context.getFilesDir(), "cms_attachments"), str10, bindData2.J(), this.g);
                                uri2 = uri;
                                try {
                                } catch (Exception e3) {
                                    e = e3;
                                    conversationIdType2 = conversationIdType;
                                    messageIdType2 = messageIdTypeV;
                                    str12 = str11;
                                    uri3 = uri2;
                                    feavVar2 = feavVar3;
                                    if (this.j.a()) {
                                    }
                                    messageIdType2.getClass();
                                    conversationIdType2.getClass();
                                    cbcwVarK = f(e, str12, messageIdType2, conversationIdType2);
                                    bxlf.i(this.f, uri3);
                                    feavVar2.d();
                                    return cbcwVarK;
                                } catch (Throwable th2) {
                                    th = th2;
                                    uri5 = uri2;
                                    bxlf.i(this.f, uri5);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                uri2 = uri;
                            } catch (Throwable th3) {
                                th = th3;
                                uri2 = uri;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            feavVar = feavVar3;
                            str2 = str11;
                        } catch (Throwable th4) {
                            th = th4;
                            feavVar = feavVar3;
                            feavVar.d();
                            throw th;
                        }
                        if (uriE != null) {
                            String str16 = str5;
                            String str17 = str8;
                            String str18 = str4 + str11 + ". downloadedUri=" + uri2 + ", fileName=" + bindData2.J() + ".";
                            RuntimeException runtimeException = new RuntimeException(str18);
                            ekrw ekrwVarJ = a.j();
                            ekrwVarJ.X(eksq.a, "BugleCmsMediaRestore");
                            ((ekrd) ekrwVarJ.h(str17, str16, 241, "CmsLocalMediaRestoreWorkItemProcessor.kt")).t(str3, str18);
                            throw runtimeException;
                        }
                        bzqa bzqaVar = this.e;
                        conversationIdType.getClass();
                        messageIdTypeV.getClass();
                        bzprVar2.j = str11;
                        bzprVar2.a = feavVar3;
                        bzprVar2.b = messageIdTypeV;
                        bzprVar2.c = conversationIdType;
                        bzprVar2.d = uri2;
                        bzprVar2.e = uriE;
                        bzprVar2.f = i4;
                        bzprVar2.i = 4;
                        if (bzqaVar.a(bindData2, conversationIdType, messageIdTypeV, str11, uriE, bzprVar2) != uri5) {
                            conversationIdType2 = conversationIdType;
                            messageIdType2 = messageIdTypeV;
                            str12 = str11;
                            uri3 = uri2;
                            feavVar2 = feavVar3;
                            uri4 = uriE;
                            ekrw ekrwVarH2 = a.h();
                            ekrwVarH2.X(eksq.a, "BugleCmsMediaRestore");
                            ((ekrd) ekrwVarH2.h(str8, str5, 258, "CmsLocalMediaRestoreWorkItemProcessor.kt")).D("Restoring media from Cms completed successfully. partId=%s localUri=%s", str12, uri4);
                            cbcwVarK = cbcw.i();
                            bxlf.i(this.f, uri3);
                            feavVar2.d();
                            return cbcwVarK;
                        }
                        return uri5;
                    }
                    int i8 = bzprVar2.f;
                    bzopVar = bzprVar2.m;
                    String str19 = bzprVar2.l;
                    bArr = bzprVar2.k;
                    String str20 = (String) bzprVar2.e;
                    conversationIdType = (ConversationIdType) bzprVar2.d;
                    MessageIdType messageIdType3 = (MessageIdType) bzprVar2.c;
                    PartsTable.BindData bindData4 = (PartsTable.BindData) bzprVar2.b;
                    feav feavVar5 = (feav) bzprVar2.a;
                    str9 = bzprVar2.j;
                    try {
                        fctl.b(objC2);
                        str4 = "Failed to persist media for Part Id ";
                        strI = str20;
                        str5 = "restoreMediaFromCms";
                        str8 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor";
                        objC = objC2;
                        messageIdType = messageIdType3;
                        bindData = bindData4;
                        conversationIdTypeU = conversationIdType;
                        feavVar2 = feavVar5;
                        str3 = "%s";
                        strG = str19;
                        i3 = i8;
                        try {
                            eiju eijuVarA = bzopVar.a(strG, bArr, (efwo) objC);
                            bzprVar2.j = str9;
                            bzprVar2.a = feavVar2;
                            bzprVar2.b = bindData;
                            bzprVar2.c = messageIdType;
                            bzprVar2.d = conversationIdTypeU;
                            bzprVar2.e = strI;
                            bzprVar2.k = null;
                            bzprVar2.l = null;
                            bzprVar2.m = null;
                            bzprVar2.f = i3;
                            bzprVar2.i = 3;
                            objC2 = fdxs.c(eijuVarA, bzprVar2);
                            if (objC2 != uri5) {
                                str10 = strI;
                                feavVar3 = feavVar2;
                                conversationIdType = conversationIdTypeU;
                                messageIdTypeV = messageIdType;
                                str11 = str9;
                                i4 = i3;
                                bindData2 = bindData;
                                uri = (Uri) objC2;
                                Context context2 = this.f;
                                uriE = cqmz.e(context2, uri, new File(context2.getFilesDir(), "cms_attachments"), str10, bindData2.J(), this.g);
                                uri2 = uri;
                                if (uriE != null) {
                                }
                            }
                            return uri5;
                        } catch (Exception e6) {
                            e = e6;
                            str2 = str9;
                            i4 = i3;
                            feavVar = feavVar2;
                            conversationIdType = conversationIdTypeU;
                            messageIdTypeV = messageIdType;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        str2 = str9;
                        messageIdTypeV = messageIdType3;
                        feavVar = feavVar5;
                        i4 = i8;
                    } catch (Throwable th5) {
                        th = th5;
                        feavVar = feavVar5;
                        feavVar.d();
                        throw th;
                    }
                    if (this.j.a()) {
                        g(e, i4);
                    }
                    messageIdTypeV.getClass();
                    conversationIdType.getClass();
                    cbcwVarK = f(e, str2, messageIdTypeV, conversationIdType);
                    feavVar2 = feavVar;
                    feavVar2.d();
                    return cbcwVarK;
                }
                i2 = bzprVar2.f;
                feav feavVar6 = (feav) bzprVar2.b;
                cayyVar2 = (cayy) bzprVar2.a;
                String str21 = bzprVar2.j;
                fctl.b(objC2);
                feavVar2 = feavVar6;
                str2 = str21;
                i3 = ((caxm) cayyVar2.a()).c;
                ekrg ekrgVar = a;
                ekrw ekrwVarH3 = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH3.X(ekrzVar, "BugleCmsMediaRestore");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor", "restoreMediaFromCms", 142, "CmsLocalMediaRestoreWorkItemProcessor.kt")).t("Restoring media from Cms. partId=%s", str2);
                PartsTable.BindData bindDataA = PartsTable.a(str2);
                if (bindDataA == null) {
                    String strA = a.a(str2, "Failed to query part data in PartsTable for media restoration of Part Id ", ". Failing without retry.");
                    ekrw ekrwVarJ2 = ekrgVar.j();
                    ekrwVarJ2.X(ekrzVar, "BugleCmsMediaRestore");
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor", "restoreMediaFromCms", 149, "CmsLocalMediaRestoreWorkItemProcessor.kt")).t("%s", strA);
                    if (this.j.a()) {
                        g(new bzpn(cpyz.NO_RETRY, strA), i3);
                    }
                    cbcwVarK = cbcw.k();
                } else {
                    messageIdTypeV = bindDataA.v();
                    conversationIdTypeU = bindDataA.u();
                    str3 = "%s";
                    strG = bindDataA.G();
                    str4 = "Failed to persist media for Part Id ";
                    strI = bindDataA.I();
                    str5 = "restoreMediaFromCms";
                    bvdl bvdlVarY = bindDataA.y();
                    if (messageIdTypeV.c() || TextUtils.isEmpty(strG) || strI == null || !le.p(strI)) {
                        str6 = str3;
                        str7 = str5;
                    } else {
                        str8 = "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/CmsLocalMediaRestoreWorkItemProcessor";
                        if (b.contains(bvdlVarY)) {
                            bzqa bzqaVar2 = this.e;
                            bvdl bvdlVar = bvdl.CMS_MEDIA_DOWNLOADING;
                            conversationIdTypeU.getClass();
                            messageIdTypeV.getClass();
                            bzqaVar2.b(bvdlVar, conversationIdTypeU, messageIdTypeV, str2);
                            try {
                                bzop bzopVar2 = this.d;
                                byte[] bArrQ = bindDataA.Q();
                                eiju eijuVarB = this.c.b(i2);
                                bzprVar2.j = str2;
                                bzprVar2.a = feavVar2;
                                bzprVar2.b = bindDataA;
                                bzprVar2.c = messageIdTypeV;
                                bzprVar2.d = conversationIdTypeU;
                                bzprVar2.e = strI;
                                bzprVar2.k = bArrQ;
                                bzprVar2.l = strG;
                                bzprVar2.m = (bzow) bzopVar2;
                                bzprVar2.f = i3;
                                bzprVar2.i = 2;
                                objC = fdxs.c(eijuVarB, bzprVar2);
                                if (objC != uri5) {
                                    messageIdType = messageIdTypeV;
                                    bArr = bArrQ;
                                    bindData = bindDataA;
                                    str9 = str2;
                                    bzopVar = bzopVar2;
                                    eiju eijuVarA2 = bzopVar.a(strG, bArr, (efwo) objC);
                                    bzprVar2.j = str9;
                                    bzprVar2.a = feavVar2;
                                    bzprVar2.b = bindData;
                                    bzprVar2.c = messageIdType;
                                    bzprVar2.d = conversationIdTypeU;
                                    bzprVar2.e = strI;
                                    bzprVar2.k = null;
                                    bzprVar2.l = null;
                                    bzprVar2.m = null;
                                    bzprVar2.f = i3;
                                    bzprVar2.i = 3;
                                    objC2 = fdxs.c(eijuVarA2, bzprVar2);
                                    if (objC2 != uri5) {
                                    }
                                }
                                return uri5;
                            } catch (Exception e8) {
                                e = e8;
                                i4 = i3;
                                feavVar = feavVar2;
                                conversationIdType = conversationIdTypeU;
                            }
                        } else {
                            str6 = str3;
                            str7 = str5;
                            str13 = str8;
                        }
                    }
                    String str22 = "Invalid part data for media restoration of Part Id " + str2 + ". Failing without retry. messageId=" + messageIdTypeV + " blobId=" + strG + " contentType=" + strI + " processingStatus=" + bvdlVarY;
                    ekrw ekrwVarJ3 = ekrgVar.j();
                    ekrwVarJ3.X(ekrzVar, "BugleCmsMediaRestore");
                    ((ekrd) ekrwVarJ3.h(str13, str7, 181, "CmsLocalMediaRestoreWorkItemProcessor.kt")).t(str6, str22);
                    if (this.j.a()) {
                        g(new IllegalStateException(str22), i3);
                    }
                    if (((Boolean) ((cczi) cpxw.n.get()).e()).booleanValue()) {
                        bzqa bzqaVar3 = this.e;
                        bvdl bvdlVar2 = bvdl.CMS_MEDIA_DOWNLOAD_FAILED;
                        conversationIdTypeU.getClass();
                        messageIdTypeV.getClass();
                        bzqaVar3.b(bvdlVar2, conversationIdTypeU, messageIdTypeV, str2);
                    }
                    cbcwVarK = cbcw.k();
                }
                feavVar2.d();
                return cbcwVarK;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            feavVar = 3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return e(cayyVar, (cand) obj2, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c5, code lost:
    
        if (r10 == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00eb, code lost:
    
        if (b(r9, r0) == r1) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cayy cayyVar, cand candVar, fcxy fcxyVar) throws Throwable {
        bzpp bzppVar;
        fdhu fdhuVar;
        if (fcxyVar instanceof bzpp) {
            bzppVar = (bzpp) fcxyVar;
            int i = bzppVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzppVar.c = i - Integer.MIN_VALUE;
            } else {
                bzppVar = new bzpp(this, fcxyVar);
            }
        }
        Object objB = bzppVar.a;
        Object obj = fcyl.a;
        int i2 = bzppVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            cana canaVar = candVar.f;
            if (canaVar == null) {
                canaVar = cana.a;
            }
            int iB = canc.b(canaVar.d);
            if (iB == 0 || iB != 2) {
                cana canaVar2 = candVar.f;
                if (canaVar2 == null) {
                    canaVar2 = cana.a;
                }
                int iB2 = canc.b(canaVar2.d);
                if (iB2 == 0 || iB2 != 3) {
                    if (this.m.a()) {
                        ayrq ayrqVar = ayrq.a;
                        bzpq bzpqVar = new bzpq(this, candVar, cayyVar, null);
                        bzppVar.c = 2;
                        objB = ayrqVar.b("CmsLocalMediaRestoreWorkItemProcessor#processCmsWorkItem", bzpqVar, bzppVar);
                        if (objB != obj) {
                            fdhuVar = (fdhu) objB;
                            long j = fdhuVar.b;
                            bzppVar.d = fdhuVar;
                            bzppVar.c = 3;
                            final aurx aurxVar = (aurx) this.n.b();
                            Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(j), fdhi.d(j));
                            durationOfSeconds.getClass();
                            final evrj evrjVarA = evxd.a(durationOfSeconds);
                            objB = fdxs.c(aurxVar.B(new Function() { // from class: aupu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    final aumg aumgVar = (aumg) obj2;
                                    dqsn dqsnVar = (dqsn) aurxVar.h.b();
                                    final evrj evrjVar = evrjVarA;
                                    dqsnVar.d("CmsSettingsDataService#incrementMediaDownloadDuration", new Runnable() { // from class: aupt
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            cqce cqceVar = aurx.a;
                                            aumg aumgVar2 = aumgVar;
                                            evrj evrjVar2 = ((aumq) aumgVar2.instance).R;
                                            if (evrjVar2 == null) {
                                                evrjVar2 = evrj.a;
                                            }
                                            evrj evrjVarA2 = evwz.a(evwz.c(evrjVar2).plus(evwz.c(evrjVar)));
                                            aumgVar2.copyOnWrite();
                                            aumq aumqVar = (aumq) aumgVar2.instance;
                                            evrjVarA2.getClass();
                                            aumqVar.R = evrjVarA2;
                                            aumqVar.c |= 8192;
                                        }
                                    });
                                    return aumgVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).h(new ejvr() { // from class: auqb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    cqce cqceVar = aurx.a;
                                    return null;
                                }
                            }, eoqg.a), bzppVar);
                        }
                    } else {
                        String str = candVar.d;
                        str.getClass();
                        int i3 = candVar.c;
                        bzppVar.c = 4;
                        Object objC = c(str, i3, cayyVar, bzppVar);
                        if (objC != obj) {
                            return objC;
                        }
                    }
                }
                return obj;
            }
            if (this.m.a()) {
                bzppVar.c = 1;
            }
            return cbcw.i();
        }
        if (i2 == 1) {
            fctl.b(objB);
            return cbcw.i();
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                return objB;
            }
            fdhuVar = bzppVar.d;
            fctl.b(objB);
            return fdhuVar.a;
        }
        fctl.b(objB);
        fdhuVar = (fdhu) objB;
        long j2 = fdhuVar.b;
        bzppVar.d = fdhuVar;
        bzppVar.c = 3;
        final aurx aurxVar2 = (aurx) this.n.b();
        Duration durationOfSeconds2 = Duration.ofSeconds(fdhi.h(j2), fdhi.d(j2));
        durationOfSeconds2.getClass();
        final evrj evrjVarA2 = evxd.a(durationOfSeconds2);
        objB = fdxs.c(aurxVar2.B(new Function() { // from class: aupu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                final aumg aumgVar = (aumg) obj2;
                dqsn dqsnVar = (dqsn) aurxVar2.h.b();
                final evrj evrjVar = evrjVarA2;
                dqsnVar.d("CmsSettingsDataService#incrementMediaDownloadDuration", new Runnable() { // from class: aupt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        cqce cqceVar = aurx.a;
                        aumg aumgVar2 = aumgVar;
                        evrj evrjVar2 = ((aumq) aumgVar2.instance).R;
                        if (evrjVar2 == null) {
                            evrjVar2 = evrj.a;
                        }
                        evrj evrjVarA22 = evwz.a(evwz.c(evrjVar2).plus(evwz.c(evrjVar)));
                        aumgVar2.copyOnWrite();
                        aumq aumqVar = (aumq) aumgVar2.instance;
                        evrjVarA22.getClass();
                        aumqVar.R = evrjVarA22;
                        aumqVar.c |= 8192;
                    }
                });
                return aumgVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).h(new ejvr() { // from class: auqb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                cqce cqceVar = aurx.a;
                return null;
            }
        }, eoqg.a), bzppVar);
    }
}
