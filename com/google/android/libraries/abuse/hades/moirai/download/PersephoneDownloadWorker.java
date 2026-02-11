package com.google.android.libraries.abuse.hades.moirai.download;

import android.content.Context;
import androidx.car.app.model.Alert;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.a;
import defpackage.dhnv;
import defpackage.dhoc;
import defpackage.dhpi;
import defpackage.dhpj;
import defpackage.dhpk;
import defpackage.dhpl;
import defpackage.dhpt;
import defpackage.dhpv;
import defpackage.dhpw;
import defpackage.dhqh;
import defpackage.dhqi;
import defpackage.dhqj;
import defpackage.dhqk;
import defpackage.dhql;
import defpackage.dhqv;
import defpackage.dhqw;
import defpackage.dhqx;
import defpackage.dhub;
import defpackage.dhuh;
import defpackage.dhvy;
import defpackage.dhwn;
import defpackage.dhwz;
import defpackage.dhxa;
import defpackage.dhxi;
import defpackage.dhzs;
import defpackage.dhzt;
import defpackage.diep;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.eldz;
import defpackage.etqb;
import defpackage.etqc;
import defpackage.etqj;
import defpackage.etqy;
import defpackage.evqs;
import defpackage.evsn;
import defpackage.evtg;
import defpackage.fctl;
import defpackage.fctx;
import defpackage.fcva;
import defpackage.fcwa;
import defpackage.fcxy;
import defpackage.fcyl;
import defpackage.fdap;
import defpackage.fdct;
import defpackage.fddu;
import defpackage.fdxs;
import defpackage.pzs;
import defpackage.qam;
import defpackage.qan;
import defpackage.qao;
import defpackage.qap;
import defpackage.sds;
import defpackage.sdt;
import defpackage.seo;
import defpackage.sep;
import j$.util.Optional;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class PersephoneDownloadWorker extends CoroutineWorker {
    private static final ekrg f = ekrg.c("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker");
    public final Context e;
    private final dhxi g;
    private final dhqw h;
    private final diep i;
    private final dhoc j;
    private final dhxa k;
    private final dhpt l;
    private final dhpk m;
    private final dhpv n;
    private final dhub o;
    private final dhpl p;
    private final dhpi q;
    private final seo r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersephoneDownloadWorker(Context context, WorkerParameters workerParameters, dhxi dhxiVar, dhqw dhqwVar, diep diepVar, dhoc dhocVar, dhxa dhxaVar, dhpt dhptVar, dhpk dhpkVar, dhpv dhpvVar, dhub dhubVar, dhpl dhplVar, dhpi dhpiVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        dhxiVar.getClass();
        dhqwVar.getClass();
        diepVar.getClass();
        dhxaVar.getClass();
        dhptVar.getClass();
        dhpkVar.getClass();
        dhpvVar.getClass();
        dhubVar.getClass();
        dhplVar.getClass();
        this.e = context;
        this.g = dhxiVar;
        this.h = dhqwVar;
        this.i = diepVar;
        this.j = dhocVar;
        this.k = dhxaVar;
        this.l = dhptVar;
        this.m = dhpkVar;
        this.n = dhpvVar;
        this.o = dhubVar;
        this.p = dhplVar;
        this.q = dhpiVar;
        seo seoVar = (seo) sep.a.createBuilder();
        seoVar.getClass();
        this.r = seoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ void m(PersephoneDownloadWorker persephoneDownloadWorker, dhnv dhnvVar, evqs evqsVar, int i, int i2, int i3, int i4) {
        seo seoVar = persephoneDownloadWorker.r;
        seoVar.copyOnWrite();
        sep sepVar = (sep) seoVar.instance;
        sep sepVar2 = sep.a;
        sepVar.c = i - 1;
        int i5 = 1;
        sepVar.b |= 1;
        seoVar.copyOnWrite();
        sep sepVar3 = (sep) seoVar.instance;
        if ((i4 & 8) != 0) {
            i2 = 1;
        }
        if (i2 == 0) {
            throw null;
        }
        int i6 = i2 - 1;
        if ((i4 & 16) != 0) {
            i3 = 0;
        }
        sepVar3.g = i6;
        sepVar3.b |= 16;
        if (i3 != 0) {
            int i7 = i3 - 2;
            if (i7 != 0) {
                if (i7 != 1) {
                    i5 = 3;
                    if (i7 != 2) {
                        if (i7 != 3) {
                            ((ekrd) f.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "addLog", 327, "PersephoneDownloadWorker.kt")).q("No download status to provide to protectionDownload");
                            i5 = 0;
                        } else {
                            i5 = 4;
                        }
                    }
                } else {
                    i5 = 2;
                }
            }
        }
        if (i5 != 0) {
            seoVar.copyOnWrite();
            sep sepVar4 = (sep) seoVar.instance;
            sepVar4.f = i5 - 1;
            sepVar4.b |= 8;
        }
        dhuh dhuhVarA = persephoneDownloadWorker.o.a(dhnvVar.b);
        if (dhuhVarA != null) {
            evsn evsnVarBuild = seoVar.build();
            evsnVarBuild.getClass();
            dhuhVarA.b(dhnvVar, evqsVar, (sep) evsnVarBuild);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final qap n(int i) {
        ekrg ekrgVar = f;
        ((ekrd) ekrgVar.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "retryOrFail", 215, "PersephoneDownloadWorker.kt")).r("Current retry count: %s", i);
        ((ekrd) ekrgVar.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "retryOrFail", 216, "PersephoneDownloadWorker.kt")).r("Max download retry attempts: %s", Alert.DURATION_SHOW_INDEFINITELY);
        if (i < Integer.MAX_VALUE) {
            ((ekrd) ekrgVar.j().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "retryOrFail", 219, "PersephoneDownloadWorker.kt")).q("Retrying.");
            return new qan();
        }
        ((ekrd) ekrgVar.j().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "retryOrFail", 224, "PersephoneDownloadWorker.kt")).q("Download worker reached max retry attempts. Abandoning download work.");
        return new qam();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object o(dhnv dhnvVar, int i) {
        evqs evqsVar = evqs.b;
        evqsVar.getClass();
        m(this, dhnvVar, evqsVar, 4, i, 0, 16);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:214:0x0568 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:216:0x056b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:218:0x056e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:222:0x0578 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:226:0x0581 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:228:0x0584 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:232:0x058b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:234:0x058e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:236:0x0591 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:242:0x05a5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:244:0x05a7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:252:0x05b5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:256:0x05bf */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:312:0x0422 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:317:0x0404 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:321:0x051c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:332:0x055b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:352:0x0345 */
    /* JADX DEBUG: Type inference failed for r5v13. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0368, code lost:
    
        if (defpackage.fctx.a != r11) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
    
        if (defpackage.fctx.a != r11) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0248, code lost:
    
        if (r0.d(r2, r8) != r11) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0126: MOVE (r4 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:295), block:B:44:0x0123 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x012d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:302), block:B:46:0x012b */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00ee: MOVE (r4 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:239), block:B:34:0x00eb */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00f6: MOVE (r2 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:247), block:B:36:0x00f3 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0465 A[Catch: dhwn -> 0x0581, dhqx -> 0x0587, Exception -> 0x058b, TRY_LEAVE, TryCatch #6 {dhqx -> 0x0587, blocks: (B:156:0x0422, B:172:0x044c, B:174:0x0465), top: B:312:0x0422 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0542 A[Catch: Exception -> 0x056e, dhwn -> 0x0573, dhqx -> 0x0578, TRY_LEAVE, TryCatch #34 {dhwn -> 0x0573, blocks: (B:194:0x051e, B:199:0x0536, B:204:0x0542), top: B:321:0x051c }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x051e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:359:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:362:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023c A[PHI: r2
      0x023c: PHI (r2v33 dhnv) = (r2v30 dhnv), (r2v35 dhnv) binds: [B:84:0x023a, B:72:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r13v20, types: [dhqh] */
    /* JADX WARN: Type inference failed for: r15v100 */
    /* JADX WARN: Type inference failed for: r15v101 */
    /* JADX WARN: Type inference failed for: r15v102 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v40 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v43 */
    /* JADX WARN: Type inference failed for: r15v44 */
    /* JADX WARN: Type inference failed for: r15v45 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Type inference failed for: r15v47 */
    /* JADX WARN: Type inference failed for: r15v48, types: [eldz] */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v51 */
    /* JADX WARN: Type inference failed for: r15v59 */
    /* JADX WARN: Type inference failed for: r15v60 */
    /* JADX WARN: Type inference failed for: r15v61 */
    /* JADX WARN: Type inference failed for: r15v62 */
    /* JADX WARN: Type inference failed for: r15v63 */
    /* JADX WARN: Type inference failed for: r15v64 */
    /* JADX WARN: Type inference failed for: r15v67 */
    /* JADX WARN: Type inference failed for: r15v68 */
    /* JADX WARN: Type inference failed for: r15v69 */
    /* JADX WARN: Type inference failed for: r15v70 */
    /* JADX WARN: Type inference failed for: r15v71 */
    /* JADX WARN: Type inference failed for: r15v72 */
    /* JADX WARN: Type inference failed for: r15v73, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v76 */
    /* JADX WARN: Type inference failed for: r15v77 */
    /* JADX WARN: Type inference failed for: r15v78 */
    /* JADX WARN: Type inference failed for: r15v79 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v80 */
    /* JADX WARN: Type inference failed for: r15v81 */
    /* JADX WARN: Type inference failed for: r15v82 */
    /* JADX WARN: Type inference failed for: r15v83 */
    /* JADX WARN: Type inference failed for: r15v84 */
    /* JADX WARN: Type inference failed for: r15v85 */
    /* JADX WARN: Type inference failed for: r15v86 */
    /* JADX WARN: Type inference failed for: r15v87 */
    /* JADX WARN: Type inference failed for: r15v97 */
    /* JADX WARN: Type inference failed for: r15v98 */
    /* JADX WARN: Type inference failed for: r15v99 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.libraries.abuse.hades.moirai.download.PersephoneDownloadWorker, qaq] */
    /* JADX WARN: Type inference failed for: r1v10, types: [etqc] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27, types: [com.google.android.libraries.abuse.hades.moirai.download.PersephoneDownloadWorker] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [com.google.android.libraries.abuse.hades.moirai.download.PersephoneDownloadWorker] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v37, types: [com.google.android.libraries.abuse.hades.moirai.download.PersephoneDownloadWorker] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v14, types: [ekrw] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v93, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r4v45, types: [ekrw] */
    /* JADX WARN: Type inference failed for: r4v48, types: [ekrw] */
    /* JADX WARN: Type inference failed for: r5v20, types: [ekrw] */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Exception {
        dhqj dhqjVar;
        Exception exc;
        String str;
        String str2;
        dhnv dhnvVar;
        dhnv dhnvVarB;
        fcyl fcylVar;
        String str3;
        dhnv dhnvVar2;
        dhnv dhnvVar3;
        dhnv dhnvVar4;
        String str4;
        dhnv dhnvVar5;
        dhnv dhnvVar6;
        String str5;
        ?? F;
        String str6;
        String str7;
        dhnv dhnvVar7;
        String str8;
        PersephoneDownloadWorker persephoneDownloadWorker;
        PersephoneDownloadWorker persephoneDownloadWorker2;
        PersephoneDownloadWorker persephoneDownloadWorker3;
        Object objO;
        PersephoneDownloadWorker persephoneDownloadWorker4;
        String str9;
        long j;
        dhnv dhnvVar8;
        dhqw dhqwVar;
        dhnv dhnvVar9;
        dhwz dhwzVarA;
        dhqh dhqhVar;
        dhnv dhnvVar10;
        boolean z;
        long j2;
        Object objB;
        dhqh dhqhVar2;
        boolean z2;
        dhqw dhqwVar2;
        dhnv dhnvVar11;
        Map map;
        dhnv dhnvVar12;
        String str10;
        boolean z3;
        dhnv dhnvVar13;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        int i;
        dhqk dhqkVar;
        int i2;
        Object objA;
        Object objD;
        int i3;
        dhqv dhqvVar;
        boolean zBooleanValue;
        int i4;
        String str17;
        String str18;
        Object objF;
        long j3;
        dhwz dhwzVar;
        String str19;
        dhnv dhnvVar14;
        PersephoneDownloadWorker persephoneDownloadWorker5;
        evqs evqsVar;
        evqs evqsVar2;
        ?? r12;
        long j4;
        dhqv dhqvVar2;
        etqc etqcVar;
        int iA;
        etqc etqcVar2;
        String str20;
        int serializedSize;
        String strD;
        dhpv dhpvVar;
        PersephoneDownloadWorker persephoneDownloadWorker6;
        final ?? r1 = this;
        if (fcxyVar instanceof dhqj) {
            dhqjVar = (dhqj) fcxyVar;
            int i5 = dhqjVar.j;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dhqjVar.j = i5 - Integer.MIN_VALUE;
            } else {
                dhqjVar = new dhqj(r1, fcxyVar);
            }
        }
        dhqj dhqjVar2 = dhqjVar;
        Object obj = dhqjVar2.h;
        fcyl fcylVar2 = fcyl.a;
        ?? r2 = dhqjVar2.j;
        String str21 = "PersephoneDownloadWorker.kt";
        try {
            try {
                try {
                    try {
                        try {
                        } catch (dhwn e) {
                            e = e;
                            F = "doWork";
                            str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                        }
                    } catch (dhwn e2) {
                        e = e2;
                    }
                } catch (dhqx e3) {
                    e = e3;
                    str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                    fcylVar = fcylVar2;
                    str4 = "Persephone sync failed: %s";
                    dhnvVar6 = dhnvVar5;
                    str5 = "doWork";
                    persephoneDownloadWorker3 = r1;
                } catch (Exception e4) {
                    exc = e4;
                    str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                    fcylVar = fcylVar2;
                    dhnvVarB = dhnvVar4;
                    str = "doWork";
                    persephoneDownloadWorker = r1;
                }
            } catch (dhqx e5) {
                e = e5;
                str3 = "doWork";
                str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                dhnvVar3 = r2;
                fcylVar = fcylVar2;
                dhnvVar7 = dhnvVar3;
                str7 = str3;
                str4 = "Persephone sync failed: %s";
                persephoneDownloadWorker3 = r1;
                dhnvVar6 = dhnvVar7;
                str5 = str7;
                ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                dhqjVar2.a = e;
                dhqjVar2.b = null;
                dhqjVar2.c = null;
                dhqjVar2.k = null;
                dhqjVar2.d = null;
                dhqjVar2.j = 13;
                objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                persephoneDownloadWorker4 = persephoneDownloadWorker3;
                if (objO == fcylVar) {
                }
                return n(persephoneDownloadWorker4.e());
            } catch (Exception e6) {
                e = e6;
                dhnvVarB = r2;
            }
        } catch (dhqx e7) {
            e = e7;
            str3 = "doWork";
            str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
            dhnvVar3 = dhnvVar2;
            fcylVar = fcylVar2;
            dhnvVar7 = dhnvVar3;
            str7 = str3;
            str4 = "Persephone sync failed: %s";
            persephoneDownloadWorker3 = r1;
            dhnvVar6 = dhnvVar7;
            str5 = str7;
            ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
            dhqjVar2.a = e;
            dhqjVar2.b = null;
            dhqjVar2.c = null;
            dhqjVar2.k = null;
            dhqjVar2.d = null;
            dhqjVar2.j = 13;
            objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
            persephoneDownloadWorker4 = persephoneDownloadWorker3;
            if (objO == fcylVar) {
            }
            return n(persephoneDownloadWorker4.e());
        } catch (Exception e8) {
            exc = e8;
            str = "doWork";
            str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
            dhnvVarB = dhnvVar;
            fcylVar = fcylVar2;
            persephoneDownloadWorker = r1;
        }
        switch (r2) {
            case 0:
                fctl.b(obj);
                ekrg ekrgVar = f;
                ((ekrd) ekrgVar.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "doWork", 86, "PersephoneDownloadWorker.kt")).q("Download worker starts doWork()");
                long epochMilli = r1.i.f().toEpochMilli();
                pzs pzsVarF = r1.f();
                pzsVarF.getClass();
                dhnvVarB = dhpw.b(pzsVarF);
                if (dhnvVarB == null) {
                    ((ekrd) ekrgVar.j().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "doWork", 91, "PersephoneDownloadWorker.kt")).q("ClientId was not found in input data.");
                    return new qam();
                }
                dhpl dhplVar = r1.p;
                String str22 = dhnvVarB.b;
                if (!dhplVar.c(str22)) {
                    ((ekrd) ekrgVar.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "doWork", 96, "PersephoneDownloadWorker.kt")).t("Aborting downloads for disabled client role: %s", str22);
                    dhxi dhxiVar = r1.g;
                    dhqjVar2.a = dhnvVarB;
                    dhqjVar2.j = 1;
                    if (dhxiVar.a(dhnvVarB, dhqjVar2) != fcylVar2) {
                        dhnvVar9 = dhnvVarB;
                        dhwzVarA = r1.k.a(dhnvVar9);
                        dhqjVar2.a = dhnvVar9;
                        dhqjVar2.j = 2;
                        if (dhwzVarA.g(dhqjVar2) != fcylVar2) {
                            dhpv dhpvVar2 = r1.n;
                            dhqjVar2.a = null;
                            dhqjVar2.j = 3;
                            break;
                        }
                    }
                } else {
                    dhuh dhuhVarA = r1.o.a(str22);
                    if (dhuhVarA != null) {
                        dhuhVarA.f(dhnvVarB, 3);
                    }
                    try {
                        try {
                            dhqw dhqwVar3 = r1.h;
                            try {
                                final dhoc dhocVar = r1.j;
                                dhqh dhqhVar3 = dhocVar != null ? new fdap() { // from class: dhqh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        String str23 = (String) obj2;
                                        str23.getClass();
                                        return dhocVar.a(r1.e, str23);
                                    }
                                } : null;
                                dhqjVar2.a = dhnvVarB;
                                dhqjVar2.b = dhqwVar3;
                                dhqjVar2.c = dhnvVarB;
                                dhqjVar2.k = dhqhVar3;
                                dhqjVar2.e = epochMilli;
                                dhqjVar2.j = 4;
                                Object objK = r1.k(dhnvVarB, dhqjVar2);
                                if (objK != fcylVar2) {
                                    j = epochMilli;
                                    dhnv dhnvVar15 = dhnvVarB;
                                    dhnvVar8 = dhnvVar15;
                                    dhqwVar = dhqwVar3;
                                    obj = objK;
                                    dhnvVar10 = dhnvVar15;
                                    dhqhVar = dhqhVar3;
                                    try {
                                        Map map2 = (Map) obj;
                                        dhpt dhptVar = r1.l;
                                        z = dhptVar.b;
                                        boolean z4 = dhptVar.e;
                                        dhxi dhxiVar2 = r1.g;
                                        dhqjVar2.a = dhnvVar10;
                                        dhqjVar2.b = dhqwVar;
                                        dhqjVar2.c = dhnvVar8;
                                        dhqjVar2.k = dhqhVar;
                                        dhqjVar2.d = map2;
                                        dhqh dhqhVar4 = dhqhVar;
                                        j2 = j;
                                        dhqjVar2.e = j2;
                                        dhqjVar2.f = z;
                                        dhqjVar2.g = z4;
                                        dhnv dhnvVar16 = dhnvVar8;
                                        dhqjVar2.j = 5;
                                        objB = dhxiVar2.b(dhnvVar10, dhqjVar2);
                                        if (objB != fcylVar2) {
                                            dhqhVar2 = dhqhVar4;
                                            z2 = z4;
                                            obj = objB;
                                            dhqwVar2 = dhqwVar;
                                            dhnvVar11 = dhnvVar16;
                                            dhnvVar12 = dhnvVar10;
                                            map = map2;
                                            if (obj == null) {
                                                str10 = "PersephoneDownloadWorker.kt";
                                                z3 = true;
                                            } else {
                                                str10 = "PersephoneDownloadWorker.kt";
                                                z3 = false;
                                            }
                                            try {
                                                try {
                                                    dhqjVar2.a = dhnvVar12;
                                                    dhnvVar13 = dhnvVar12;
                                                } catch (dhwn e9) {
                                                    e = e9;
                                                    F = "doWork";
                                                    str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                                                    str8 = "Persephone sync failed: %s";
                                                    str21 = str10;
                                                    ((ekrd) f.i().h(str2, F, 196, str21)).t(str8, e.getMessage());
                                                    throw null;
                                                }
                                            } catch (dhqx e10) {
                                                e = e10;
                                                dhnvVar13 = dhnvVar12;
                                            } catch (Exception e11) {
                                                e = e11;
                                                dhnvVar13 = dhnvVar12;
                                            }
                                            try {
                                                dhqjVar2.b = null;
                                                dhqjVar2.c = null;
                                                dhqjVar2.k = null;
                                                dhqjVar2.d = null;
                                                dhqjVar2.e = j2;
                                                dhqjVar2.j = 6;
                                                str14 = "doWork";
                                                str15 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                                                Map map3 = map;
                                                str16 = str10;
                                                i = 1;
                                                dhqkVar = null;
                                                i2 = 2;
                                                try {
                                                    try {
                                                        objA = dhqwVar2.a(dhnvVar11, dhqhVar2, map3, z, z2, z3, dhqjVar2);
                                                        dhqjVar2 = dhqjVar2;
                                                        if (objA != fcylVar2) {
                                                            dhnvVarB = dhnvVar13;
                                                            try {
                                                                dhqv dhqvVar3 = (dhqv) objA;
                                                                dhqk dhqkVar2 = new dhqk(r1, dhqvVar3, dhnvVarB, dhqkVar);
                                                                dhxi dhxiVar3 = r1.g;
                                                                etqc etqcVar3 = dhqvVar3.a;
                                                                if (i != r1.l.b) {
                                                                    dhqkVar2 = dhqkVar;
                                                                }
                                                                dhqjVar2.a = dhnvVarB;
                                                                dhqjVar2.b = dhqvVar3;
                                                                dhqjVar2.e = j2;
                                                                dhqjVar2.j = 7;
                                                                objD = dhxiVar3.d(dhnvVarB, etqcVar3, dhqkVar2, dhqjVar2);
                                                                if (objD != fcylVar2) {
                                                                    i3 = i2;
                                                                    dhqvVar = dhqvVar3;
                                                                    dhnvVar10 = dhnvVarB;
                                                                    try {
                                                                        zBooleanValue = ((Boolean) objD).booleanValue();
                                                                        i4 = i3;
                                                                        str17 = str14;
                                                                        str18 = str15;
                                                                        str21 = str16;
                                                                        try {
                                                                            ekrd ekrdVar = (ekrd) f.h().h(str18, str17, 139, str21);
                                                                            F = eldz.h.f();
                                                                            try {
                                                                                r1 = dhqvVar.a;
                                                                                ekrdVar.t("Downloaded protections with protection token: %s", F.j(r1.e.I()));
                                                                                try {
                                                                                    if (zBooleanValue) {
                                                                                        try {
                                                                                            dhqjVar2.a = dhnvVar10;
                                                                                            dhqjVar2.b = null;
                                                                                            dhqjVar2.j = 8;
                                                                                            evqs evqsVar3 = r1.e;
                                                                                            evqsVar3.getClass();
                                                                                            str15 = str18;
                                                                                            PersephoneDownloadWorker persephoneDownloadWorker7 = this;
                                                                                            String str23 = str17;
                                                                                            m(persephoneDownloadWorker7, dhnvVar10, evqsVar3, 3, 31, 0, 16);
                                                                                            r1 = persephoneDownloadWorker7;
                                                                                            dhnvVar10 = dhnvVar10;
                                                                                            F = str23;
                                                                                            persephoneDownloadWorker5 = persephoneDownloadWorker7;
                                                                                            dhnvVar14 = dhnvVar10;
                                                                                            str19 = str23;
                                                                                            break;
                                                                                        } catch (dhqx e12) {
                                                                                            e = e12;
                                                                                            r1 = this;
                                                                                            F = str17;
                                                                                            str15 = str18;
                                                                                            fcylVar = fcylVar2;
                                                                                            str8 = "Persephone sync failed: %s";
                                                                                            str2 = str15;
                                                                                            str4 = str8;
                                                                                            persephoneDownloadWorker3 = r1;
                                                                                            dhnvVar6 = dhnvVar10;
                                                                                            str5 = F;
                                                                                            ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                            dhqjVar2.a = e;
                                                                                            dhqjVar2.b = null;
                                                                                            dhqjVar2.c = null;
                                                                                            dhqjVar2.k = null;
                                                                                            dhqjVar2.d = null;
                                                                                            dhqjVar2.j = 13;
                                                                                            objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                            persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                            if (objO == fcylVar) {
                                                                                            }
                                                                                            return n(persephoneDownloadWorker4.e());
                                                                                        } catch (dhwn e13) {
                                                                                            e = e13;
                                                                                            F = str17;
                                                                                            str8 = "Persephone sync failed: %s";
                                                                                            str2 = str18;
                                                                                            ((ekrd) f.i().h(str2, F, 196, str21)).t(str8, e.getMessage());
                                                                                            throw null;
                                                                                        } catch (Exception e14) {
                                                                                            e = e14;
                                                                                            r1 = this;
                                                                                            F = str17;
                                                                                            str15 = str18;
                                                                                            fcylVar = fcylVar2;
                                                                                            str2 = str15;
                                                                                            dhnvVarB = dhnvVar10;
                                                                                            persephoneDownloadWorker2 = r1;
                                                                                            str6 = F;
                                                                                            exc = e;
                                                                                            persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                                            str = str6;
                                                                                            ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                                            dhqjVar2.a = exc;
                                                                                            dhqjVar2.b = null;
                                                                                            dhqjVar2.c = null;
                                                                                            dhqjVar2.k = null;
                                                                                            dhqjVar2.d = null;
                                                                                            dhqjVar2.j = 17;
                                                                                            if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        PersephoneDownloadWorker persephoneDownloadWorker8 = this;
                                                                                        String str24 = str17;
                                                                                        str15 = str18;
                                                                                        long epochMilli2 = persephoneDownloadWorker8.i.f().toEpochMilli();
                                                                                        seo seoVar = persephoneDownloadWorker8.r;
                                                                                        long j5 = epochMilli2 - j2;
                                                                                        seoVar.copyOnWrite();
                                                                                        sep sepVar = (sep) seoVar.instance;
                                                                                        sep sepVar2 = sep.a;
                                                                                        sepVar.b |= 2;
                                                                                        sepVar.d = j5;
                                                                                        dhwz dhwzVarA2 = persephoneDownloadWorker8.k.a(dhnvVar10);
                                                                                        dhqjVar2.a = dhnvVar10;
                                                                                        dhqjVar2.b = dhqvVar;
                                                                                        dhqjVar2.c = dhwzVarA2;
                                                                                        dhqjVar2.e = epochMilli2;
                                                                                        dhqjVar2.j = 9;
                                                                                        objF = dhwzVarA2.f(dhqjVar2);
                                                                                        r1 = persephoneDownloadWorker8;
                                                                                        dhnvVar10 = dhnvVar10;
                                                                                        F = str24;
                                                                                        if (objF != fcylVar2) {
                                                                                            j3 = epochMilli2;
                                                                                            dhwzVar = dhwzVarA2;
                                                                                            r1 = persephoneDownloadWorker8;
                                                                                            dhnvVar10 = dhnvVar10;
                                                                                            F = str24;
                                                                                            try {
                                                                                                boolean zBooleanValue2 = ((Boolean) objF).booleanValue();
                                                                                                etqc etqcVar4 = dhqvVar.a;
                                                                                                evqsVar = etqcVar4.e;
                                                                                                evqsVar2 = etqcVar4.d;
                                                                                                evqsVar2.getClass();
                                                                                                boolean z5 = dhqvVar.d;
                                                                                                String str25 = dhqvVar.e;
                                                                                                dhqjVar2.a = dhnvVar10;
                                                                                                dhqjVar2.b = dhqvVar;
                                                                                                dhqjVar2.c = null;
                                                                                                dhqjVar2.e = j3;
                                                                                                dhqjVar2.f = zBooleanValue2;
                                                                                                dhqjVar2.j = 10;
                                                                                                long j6 = j3;
                                                                                                r12 = zBooleanValue2;
                                                                                                j4 = j6;
                                                                                                str2 = str15;
                                                                                                try {
                                                                                                    try {
                                                                                                        r1 = r1;
                                                                                                        dhnvVar10 = dhnvVar10;
                                                                                                        F = F;
                                                                                                        if (dhwzVar.h(evqsVar, evqsVar2, j4, dhqjVar2) != fcylVar2) {
                                                                                                            r1 = r1;
                                                                                                            dhnvVar10 = dhnvVar10;
                                                                                                            F = F;
                                                                                                            dhqvVar2 = dhqvVar;
                                                                                                            ekrg ekrgVar2 = f;
                                                                                                            ekrd ekrdVar2 = (ekrd) ekrgVar2.h().h(str2, F, 166, str21);
                                                                                                            etqcVar = dhqvVar2.a;
                                                                                                            str8 = "Persephone sync failed: %s";
                                                                                                            try {
                                                                                                                try {
                                                                                                                    iA = etqb.a(etqcVar.h);
                                                                                                                } catch (dhqx e15) {
                                                                                                                    e = e15;
                                                                                                                    fcylVar = fcylVar2;
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (iA != 0) {
                                                                                                                        etqcVar2 = etqcVar;
                                                                                                                    } else {
                                                                                                                        int i6 = i4;
                                                                                                                        etqcVar2 = etqcVar;
                                                                                                                        if (iA == i6) {
                                                                                                                            str20 = "STATUS_UNSPECIFIED";
                                                                                                                        } else if (iA == 3) {
                                                                                                                            str20 = "FULL_PACKAGE_DOWNLOADED";
                                                                                                                        } else if (iA == 4) {
                                                                                                                            str20 = "PARTIAL_PACKAGE_UPDATED";
                                                                                                                        } else if (iA == 5) {
                                                                                                                            str20 = "PARTIAL_UPDATE_EMPTY";
                                                                                                                        }
                                                                                                                        ekrdVar2.C("Download worker finished %s download at %s", str20, j4);
                                                                                                                        ekrd ekrdVar3 = (ekrd) ekrgVar2.h().h(str2, F, 174, str21);
                                                                                                                        serializedSize = etqcVar2.getSerializedSize();
                                                                                                                        if (serializedSize < 1000) {
                                                                                                                            strD = a.D(serializedSize, " Bytes");
                                                                                                                            fcxyVar = fcylVar2;
                                                                                                                        } else {
                                                                                                                            fcxyVar = fcylVar2;
                                                                                                                            double d = serializedSize;
                                                                                                                            if (d < 1000000.0d) {
                                                                                                                                double d2 = d / 1000.0d;
                                                                                                                                Locale locale = Locale.getDefault();
                                                                                                                                Object[] objArr = new Object[i];
                                                                                                                                objArr[0] = Double.valueOf(d2);
                                                                                                                                strD = String.format(locale, "%.2f KB", Arrays.copyOf(objArr, i));
                                                                                                                                strD.getClass();
                                                                                                                            } else if (d < 1.0E9d) {
                                                                                                                                Locale locale2 = Locale.getDefault();
                                                                                                                                Object[] objArr2 = new Object[i];
                                                                                                                                objArr2[0] = Double.valueOf(d / 1000000.0d);
                                                                                                                                strD = String.format(locale2, "%.2f MB", Arrays.copyOf(objArr2, i));
                                                                                                                                strD.getClass();
                                                                                                                            } else {
                                                                                                                                Locale locale3 = Locale.getDefault();
                                                                                                                                Object[] objArr3 = new Object[i];
                                                                                                                                objArr3[0] = Integer.valueOf(serializedSize / 1000000000);
                                                                                                                                strD = String.format(locale3, "%.2f GB", Arrays.copyOf(objArr3, i));
                                                                                                                                strD.getClass();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        ekrdVar3.t("Download worker downloaded protection of size: %s", strD);
                                                                                                                        ((ekrd) ekrgVar2.h().h(str2, F, 180, str21)).q("Download worker schedules the next download");
                                                                                                                        dhpvVar = r1.n;
                                                                                                                        dhqjVar2.a = dhnvVar10;
                                                                                                                        dhqjVar2.b = dhqvVar2;
                                                                                                                        dhqjVar2.f = r12;
                                                                                                                        dhqjVar2.j = 11;
                                                                                                                        fcylVar = fcxyVar;
                                                                                                                        if (dhpvVar.c(dhnvVar10, dhqjVar2) == fcylVar) {
                                                                                                                            return fcylVar;
                                                                                                                        }
                                                                                                                        dhnvVarB = dhnvVar10;
                                                                                                                        dhnvVar10 = r12;
                                                                                                                        r1 = r1;
                                                                                                                        F = F;
                                                                                                                        try {
                                                                                                                            dhqjVar2.a = dhnvVarB;
                                                                                                                            dhqjVar2.b = null;
                                                                                                                            dhqjVar2.j = 12;
                                                                                                                            String str26 = dhqvVar2.e;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (dhnvVar10 == null) {
                                                                                                                                        try {
                                                                                                                                            etqc etqcVar5 = dhqvVar2.a;
                                                                                                                                            evqs evqsVar4 = etqcVar5.e;
                                                                                                                                            evqsVar4.getClass();
                                                                                                                                            int iA2 = etqb.a(etqcVar5.h);
                                                                                                                                            int i7 = iA2 == 0 ? i : iA2;
                                                                                                                                            dhnv dhnvVar17 = dhnvVarB;
                                                                                                                                            m(r1, dhnvVar17, evqsVar4, 8, 0, i7, 8);
                                                                                                                                            persephoneDownloadWorker6 = this;
                                                                                                                                            dhnvVar10 = dhnvVar17;
                                                                                                                                        } catch (dhqx e16) {
                                                                                                                                            e = e16;
                                                                                                                                            dhnvVar10 = dhnvVarB;
                                                                                                                                            r1 = this;
                                                                                                                                            str4 = str8;
                                                                                                                                            persephoneDownloadWorker3 = r1;
                                                                                                                                            dhnvVar6 = dhnvVar10;
                                                                                                                                            str5 = F;
                                                                                                                                            ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                                                                            dhqjVar2.a = e;
                                                                                                                                            dhqjVar2.b = null;
                                                                                                                                            dhqjVar2.c = null;
                                                                                                                                            dhqjVar2.k = null;
                                                                                                                                            dhqjVar2.d = null;
                                                                                                                                            dhqjVar2.j = 13;
                                                                                                                                            objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                                                                            persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                                                                            if (objO == fcylVar) {
                                                                                                                                            }
                                                                                                                                            return n(persephoneDownloadWorker4.e());
                                                                                                                                        } catch (Exception e17) {
                                                                                                                                            e = e17;
                                                                                                                                            dhnvVar10 = dhnvVarB;
                                                                                                                                            r1 = this;
                                                                                                                                            dhnvVarB = dhnvVar10;
                                                                                                                                            persephoneDownloadWorker2 = r1;
                                                                                                                                            str6 = F;
                                                                                                                                            exc = e;
                                                                                                                                            persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                                                                                            str = str6;
                                                                                                                                            ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                                                                                            dhqjVar2.a = exc;
                                                                                                                                            dhqjVar2.b = null;
                                                                                                                                            dhqjVar2.c = null;
                                                                                                                                            dhqjVar2.k = null;
                                                                                                                                            dhqjVar2.d = null;
                                                                                                                                            dhqjVar2.j = 17;
                                                                                                                                            if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        dhnvVar10 = dhnvVarB;
                                                                                                                                        etqc etqcVar6 = dhqvVar2.a;
                                                                                                                                        evqs evqsVar5 = etqcVar6.e;
                                                                                                                                        evqsVar5.getClass();
                                                                                                                                        int iA3 = etqb.a(etqcVar6.h);
                                                                                                                                        r1 = this;
                                                                                                                                        try {
                                                                                                                                            m(r1, dhnvVar10, evqsVar5, 2, 0, iA3 == 0 ? i : iA3, 8);
                                                                                                                                            persephoneDownloadWorker6 = r1;
                                                                                                                                            dhnvVar10 = dhnvVar10;
                                                                                                                                        } catch (dhqx e18) {
                                                                                                                                            e = e18;
                                                                                                                                            str4 = str8;
                                                                                                                                            persephoneDownloadWorker3 = r1;
                                                                                                                                            dhnvVar6 = dhnvVar10;
                                                                                                                                            str5 = F;
                                                                                                                                            ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                                                                            dhqjVar2.a = e;
                                                                                                                                            dhqjVar2.b = null;
                                                                                                                                            dhqjVar2.c = null;
                                                                                                                                            dhqjVar2.k = null;
                                                                                                                                            dhqjVar2.d = null;
                                                                                                                                            dhqjVar2.j = 13;
                                                                                                                                            objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                                                                            persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                                                                            if (objO == fcylVar) {
                                                                                                                                            }
                                                                                                                                            return n(persephoneDownloadWorker4.e());
                                                                                                                                        } catch (Exception e19) {
                                                                                                                                            e = e19;
                                                                                                                                            dhnvVarB = dhnvVar10;
                                                                                                                                            persephoneDownloadWorker2 = r1;
                                                                                                                                            str6 = F;
                                                                                                                                            exc = e;
                                                                                                                                            persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                                                                                            str = str6;
                                                                                                                                            ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                                                                                            dhqjVar2.a = exc;
                                                                                                                                            dhqjVar2.b = null;
                                                                                                                                            dhqjVar2.c = null;
                                                                                                                                            dhqjVar2.k = null;
                                                                                                                                            dhqjVar2.d = null;
                                                                                                                                            dhqjVar2.j = 17;
                                                                                                                                            if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    r1 = persephoneDownloadWorker6;
                                                                                                                                    dhnvVar10 = dhnvVar10;
                                                                                                                                    F = F;
                                                                                                                                    if (fctx.a == fcylVar) {
                                                                                                                                        return fcylVar;
                                                                                                                                    }
                                                                                                                                    return new qao();
                                                                                                                                } catch (dhwn e20) {
                                                                                                                                    e = e20;
                                                                                                                                    ((ekrd) f.i().h(str2, F, 196, str21)).t(str8, e.getMessage());
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                            } catch (dhqx e21) {
                                                                                                                                e = e21;
                                                                                                                            } catch (Exception e22) {
                                                                                                                                e = e22;
                                                                                                                            }
                                                                                                                        } catch (dhqx e23) {
                                                                                                                            e = e23;
                                                                                                                            dhnvVar10 = dhnvVarB;
                                                                                                                            str4 = str8;
                                                                                                                            persephoneDownloadWorker3 = r1;
                                                                                                                            dhnvVar6 = dhnvVar10;
                                                                                                                            str5 = F;
                                                                                                                            ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                                                            dhqjVar2.a = e;
                                                                                                                            dhqjVar2.b = null;
                                                                                                                            dhqjVar2.c = null;
                                                                                                                            dhqjVar2.k = null;
                                                                                                                            dhqjVar2.d = null;
                                                                                                                            dhqjVar2.j = 13;
                                                                                                                            objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                                                            persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                                                            if (objO == fcylVar) {
                                                                                                                            }
                                                                                                                            return n(persephoneDownloadWorker4.e());
                                                                                                                        } catch (Exception e24) {
                                                                                                                            e = e24;
                                                                                                                            dhnvVar10 = dhnvVarB;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (serializedSize < 1000) {
                                                                                                                    }
                                                                                                                    ekrdVar3.t("Download worker downloaded protection of size: %s", strD);
                                                                                                                    ((ekrd) ekrgVar2.h().h(str2, F, 180, str21)).q("Download worker schedules the next download");
                                                                                                                    dhpvVar = r1.n;
                                                                                                                    dhqjVar2.a = dhnvVar10;
                                                                                                                    dhqjVar2.b = dhqvVar2;
                                                                                                                    dhqjVar2.f = r12;
                                                                                                                    dhqjVar2.j = 11;
                                                                                                                    fcylVar = fcxyVar;
                                                                                                                    if (dhpvVar.c(dhnvVar10, dhqjVar2) == fcylVar) {
                                                                                                                    }
                                                                                                                } catch (dhqx e25) {
                                                                                                                    e = e25;
                                                                                                                    fcylVar = fcxyVar;
                                                                                                                    str4 = str8;
                                                                                                                    persephoneDownloadWorker3 = r1;
                                                                                                                    dhnvVar6 = dhnvVar10;
                                                                                                                    str5 = F;
                                                                                                                    ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                                                    dhqjVar2.a = e;
                                                                                                                    dhqjVar2.b = null;
                                                                                                                    dhqjVar2.c = null;
                                                                                                                    dhqjVar2.k = null;
                                                                                                                    dhqjVar2.d = null;
                                                                                                                    dhqjVar2.j = 13;
                                                                                                                    objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                                                    persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                                                    if (objO == fcylVar) {
                                                                                                                    }
                                                                                                                    return n(persephoneDownloadWorker4.e());
                                                                                                                } catch (Exception e26) {
                                                                                                                    e = e26;
                                                                                                                    fcylVar = fcxyVar;
                                                                                                                    dhnvVarB = dhnvVar10;
                                                                                                                    persephoneDownloadWorker2 = r1;
                                                                                                                    str6 = F;
                                                                                                                    exc = e;
                                                                                                                    persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                                                                    str = str6;
                                                                                                                    ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                                                                    dhqjVar2.a = exc;
                                                                                                                    dhqjVar2.b = null;
                                                                                                                    dhqjVar2.c = null;
                                                                                                                    dhqjVar2.k = null;
                                                                                                                    dhqjVar2.d = null;
                                                                                                                    dhqjVar2.j = 17;
                                                                                                                    if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                                                                    }
                                                                                                                }
                                                                                                                str20 = "UNRECOGNIZED";
                                                                                                                ekrdVar2.C("Download worker finished %s download at %s", str20, j4);
                                                                                                                ekrd ekrdVar32 = (ekrd) ekrgVar2.h().h(str2, F, 174, str21);
                                                                                                                serializedSize = etqcVar2.getSerializedSize();
                                                                                                            } catch (dhwn e27) {
                                                                                                                e = e27;
                                                                                                                ((ekrd) f.i().h(str2, F, 196, str21)).t(str8, e.getMessage());
                                                                                                                throw null;
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (Exception e28) {
                                                                                                        e = e28;
                                                                                                        fcylVar = fcylVar2;
                                                                                                        dhnvVarB = dhnvVar10;
                                                                                                        persephoneDownloadWorker2 = r1;
                                                                                                        str6 = F;
                                                                                                        exc = e;
                                                                                                        persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                                                        str = str6;
                                                                                                        ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                                                        dhqjVar2.a = exc;
                                                                                                        dhqjVar2.b = null;
                                                                                                        dhqjVar2.c = null;
                                                                                                        dhqjVar2.k = null;
                                                                                                        dhqjVar2.d = null;
                                                                                                        dhqjVar2.j = 17;
                                                                                                        if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                                                            return fcylVar;
                                                                                                        }
                                                                                                        throw exc;
                                                                                                    }
                                                                                                } catch (dhqx e29) {
                                                                                                    e = e29;
                                                                                                    fcylVar = fcylVar2;
                                                                                                    str8 = "Persephone sync failed: %s";
                                                                                                    str4 = str8;
                                                                                                    persephoneDownloadWorker3 = r1;
                                                                                                    dhnvVar6 = dhnvVar10;
                                                                                                    str5 = F;
                                                                                                    ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                                    dhqjVar2.a = e;
                                                                                                    dhqjVar2.b = null;
                                                                                                    dhqjVar2.c = null;
                                                                                                    dhqjVar2.k = null;
                                                                                                    dhqjVar2.d = null;
                                                                                                    dhqjVar2.j = 13;
                                                                                                    objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                                    persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                                    if (objO == fcylVar) {
                                                                                                    }
                                                                                                    return n(persephoneDownloadWorker4.e());
                                                                                                } catch (dhwn e30) {
                                                                                                    e = e30;
                                                                                                    str8 = "Persephone sync failed: %s";
                                                                                                    ((ekrd) f.i().h(str2, F, 196, str21)).t(str8, e.getMessage());
                                                                                                    throw null;
                                                                                                }
                                                                                            } catch (dhqx e31) {
                                                                                                e = e31;
                                                                                                fcylVar = fcylVar2;
                                                                                                str8 = "Persephone sync failed: %s";
                                                                                                str2 = str15;
                                                                                                str4 = str8;
                                                                                                persephoneDownloadWorker3 = r1;
                                                                                                dhnvVar6 = dhnvVar10;
                                                                                                str5 = F;
                                                                                                ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                                dhqjVar2.a = e;
                                                                                                dhqjVar2.b = null;
                                                                                                dhqjVar2.c = null;
                                                                                                dhqjVar2.k = null;
                                                                                                dhqjVar2.d = null;
                                                                                                dhqjVar2.j = 13;
                                                                                                objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                                persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                                if (objO == fcylVar) {
                                                                                                }
                                                                                                return n(persephoneDownloadWorker4.e());
                                                                                            } catch (Exception e32) {
                                                                                                e = e32;
                                                                                                fcylVar = fcylVar2;
                                                                                                str2 = str15;
                                                                                                dhnvVarB = dhnvVar10;
                                                                                                persephoneDownloadWorker2 = r1;
                                                                                                str6 = F;
                                                                                                exc = e;
                                                                                                persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                                                str = str6;
                                                                                                ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                                                dhqjVar2.a = exc;
                                                                                                dhqjVar2.b = null;
                                                                                                dhqjVar2.c = null;
                                                                                                dhqjVar2.k = null;
                                                                                                dhqjVar2.d = null;
                                                                                                dhqjVar2.j = 17;
                                                                                                if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (dhqx e33) {
                                                                                    e = e33;
                                                                                } catch (Exception e34) {
                                                                                    e = e34;
                                                                                }
                                                                            } catch (dhqx e35) {
                                                                                e = e35;
                                                                                r1 = this;
                                                                                F = str17;
                                                                                str2 = str18;
                                                                                fcylVar = fcylVar2;
                                                                                str8 = "Persephone sync failed: %s";
                                                                                str4 = str8;
                                                                                persephoneDownloadWorker3 = r1;
                                                                                dhnvVar6 = dhnvVar10;
                                                                                str5 = F;
                                                                                ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                                dhqjVar2.a = e;
                                                                                dhqjVar2.b = null;
                                                                                dhqjVar2.c = null;
                                                                                dhqjVar2.k = null;
                                                                                dhqjVar2.d = null;
                                                                                dhqjVar2.j = 13;
                                                                                objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                                persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                                if (objO == fcylVar) {
                                                                                }
                                                                                return n(persephoneDownloadWorker4.e());
                                                                            } catch (dhwn e36) {
                                                                                e = e36;
                                                                                F = str17;
                                                                                str2 = str18;
                                                                                str8 = "Persephone sync failed: %s";
                                                                                ((ekrd) f.i().h(str2, F, 196, str21)).t(str8, e.getMessage());
                                                                                throw null;
                                                                            } catch (Exception e37) {
                                                                                e = e37;
                                                                                r1 = this;
                                                                                F = str17;
                                                                                str2 = str18;
                                                                                fcylVar = fcylVar2;
                                                                                dhnvVarB = dhnvVar10;
                                                                                persephoneDownloadWorker2 = r1;
                                                                                str6 = F;
                                                                                exc = e;
                                                                                persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                                str = str6;
                                                                                ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                                dhqjVar2.a = exc;
                                                                                dhqjVar2.b = null;
                                                                                dhqjVar2.c = null;
                                                                                dhqjVar2.k = null;
                                                                                dhqjVar2.d = null;
                                                                                dhqjVar2.j = 17;
                                                                                if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                                }
                                                                            }
                                                                        } catch (dhqx e38) {
                                                                            e = e38;
                                                                        } catch (dhwn e39) {
                                                                            e = e39;
                                                                        } catch (Exception e40) {
                                                                            e = e40;
                                                                        }
                                                                    } catch (dhqx e41) {
                                                                        e = e41;
                                                                        fcylVar = fcylVar2;
                                                                        str8 = "Persephone sync failed: %s";
                                                                        F = str14;
                                                                        str2 = str15;
                                                                        str21 = str16;
                                                                        str4 = str8;
                                                                        persephoneDownloadWorker3 = r1;
                                                                        dhnvVar6 = dhnvVar10;
                                                                        str5 = F;
                                                                        ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                        dhqjVar2.a = e;
                                                                        dhqjVar2.b = null;
                                                                        dhqjVar2.c = null;
                                                                        dhqjVar2.k = null;
                                                                        dhqjVar2.d = null;
                                                                        dhqjVar2.j = 13;
                                                                        objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                        persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                        if (objO == fcylVar) {
                                                                        }
                                                                        return n(persephoneDownloadWorker4.e());
                                                                    } catch (Exception e42) {
                                                                        e = e42;
                                                                        fcylVar = fcylVar2;
                                                                        F = str14;
                                                                        str2 = str15;
                                                                        str21 = str16;
                                                                        dhnvVarB = dhnvVar10;
                                                                        persephoneDownloadWorker2 = r1;
                                                                        str6 = F;
                                                                        exc = e;
                                                                        persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                        str = str6;
                                                                        ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                        dhqjVar2.a = exc;
                                                                        dhqjVar2.b = null;
                                                                        dhqjVar2.c = null;
                                                                        dhqjVar2.k = null;
                                                                        dhqjVar2.d = null;
                                                                        dhqjVar2.j = 17;
                                                                        if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                        }
                                                                    }
                                                                }
                                                            } catch (dhqx e43) {
                                                                e = e43;
                                                                fcylVar = fcylVar2;
                                                                str8 = "Persephone sync failed: %s";
                                                                F = str14;
                                                                str2 = str15;
                                                                str21 = str16;
                                                                dhnvVar10 = dhnvVarB;
                                                                str4 = str8;
                                                                persephoneDownloadWorker3 = r1;
                                                                dhnvVar6 = dhnvVar10;
                                                                str5 = F;
                                                                ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                                dhqjVar2.a = e;
                                                                dhqjVar2.b = null;
                                                                dhqjVar2.c = null;
                                                                dhqjVar2.k = null;
                                                                dhqjVar2.d = null;
                                                                dhqjVar2.j = 13;
                                                                objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                                persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                                if (objO == fcylVar) {
                                                                }
                                                                return n(persephoneDownloadWorker4.e());
                                                            } catch (Exception e44) {
                                                                e = e44;
                                                                fcylVar = fcylVar2;
                                                                str6 = str14;
                                                                str2 = str15;
                                                                str21 = str16;
                                                                persephoneDownloadWorker2 = r1;
                                                                exc = e;
                                                                persephoneDownloadWorker = persephoneDownloadWorker2;
                                                                str = str6;
                                                                ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                                dhqjVar2.a = exc;
                                                                dhqjVar2.b = null;
                                                                dhqjVar2.c = null;
                                                                dhqjVar2.k = null;
                                                                dhqjVar2.d = null;
                                                                dhqjVar2.j = 17;
                                                                if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                                }
                                                            }
                                                        }
                                                    } catch (dhwn e45) {
                                                        e = e45;
                                                        str8 = "Persephone sync failed: %s";
                                                        F = str14;
                                                        str2 = str15;
                                                        str21 = str16;
                                                        ((ekrd) f.i().h(str2, F, 196, str21)).t(str8, e.getMessage());
                                                        throw null;
                                                    }
                                                } catch (dhqx e46) {
                                                    e = e46;
                                                    dhqjVar2 = dhqjVar2;
                                                    fcylVar = fcylVar2;
                                                    str13 = "Persephone sync failed: %s";
                                                    str12 = str14;
                                                    str2 = str15;
                                                    str21 = str16;
                                                    str4 = str13;
                                                    dhnvVar6 = dhnvVar13;
                                                    persephoneDownloadWorker3 = r1;
                                                    str5 = str12;
                                                    ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                    dhqjVar2.a = e;
                                                    dhqjVar2.b = null;
                                                    dhqjVar2.c = null;
                                                    dhqjVar2.k = null;
                                                    dhqjVar2.d = null;
                                                    dhqjVar2.j = 13;
                                                    objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                    persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                    if (objO == fcylVar) {
                                                    }
                                                    return n(persephoneDownloadWorker4.e());
                                                } catch (Exception e47) {
                                                    e = e47;
                                                    dhqjVar2 = dhqjVar2;
                                                    fcylVar = fcylVar2;
                                                    str11 = str14;
                                                    str2 = str15;
                                                    str21 = str16;
                                                    exc = e;
                                                    dhnvVarB = dhnvVar13;
                                                    persephoneDownloadWorker = r1;
                                                    str = str11;
                                                    ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                    dhqjVar2.a = exc;
                                                    dhqjVar2.b = null;
                                                    dhqjVar2.c = null;
                                                    dhqjVar2.k = null;
                                                    dhqjVar2.d = null;
                                                    dhqjVar2.j = 17;
                                                    if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                    }
                                                }
                                            } catch (dhqx e48) {
                                                e = e48;
                                                str12 = "doWork";
                                                str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                                                fcylVar = fcylVar2;
                                                str13 = "Persephone sync failed: %s";
                                                str21 = str10;
                                                str4 = str13;
                                                dhnvVar6 = dhnvVar13;
                                                persephoneDownloadWorker3 = r1;
                                                str5 = str12;
                                                ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                                dhqjVar2.a = e;
                                                dhqjVar2.b = null;
                                                dhqjVar2.c = null;
                                                dhqjVar2.k = null;
                                                dhqjVar2.d = null;
                                                dhqjVar2.j = 13;
                                                objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                                persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                                if (objO == fcylVar) {
                                                }
                                                return n(persephoneDownloadWorker4.e());
                                            } catch (Exception e49) {
                                                e = e49;
                                                str11 = "doWork";
                                                str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                                                fcylVar = fcylVar2;
                                                str21 = str10;
                                                exc = e;
                                                dhnvVarB = dhnvVar13;
                                                persephoneDownloadWorker = r1;
                                                str = str11;
                                                ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                                dhqjVar2.a = exc;
                                                dhqjVar2.b = null;
                                                dhqjVar2.c = null;
                                                dhqjVar2.k = null;
                                                dhqjVar2.d = null;
                                                dhqjVar2.j = 17;
                                                if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                                }
                                            }
                                        }
                                    } catch (dhqx e50) {
                                        e = e50;
                                        F = "doWork";
                                        str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                                        fcylVar = fcylVar2;
                                        str8 = "Persephone sync failed: %s";
                                        str4 = str8;
                                        persephoneDownloadWorker3 = r1;
                                        dhnvVar6 = dhnvVar10;
                                        str5 = F;
                                        ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                        dhqjVar2.a = e;
                                        dhqjVar2.b = null;
                                        dhqjVar2.c = null;
                                        dhqjVar2.k = null;
                                        dhqjVar2.d = null;
                                        dhqjVar2.j = 13;
                                        objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                        persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                        if (objO == fcylVar) {
                                        }
                                        return n(persephoneDownloadWorker4.e());
                                    } catch (Exception e51) {
                                        e = e51;
                                        F = "doWork";
                                        str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                                        fcylVar = fcylVar2;
                                        dhnvVarB = dhnvVar10;
                                        persephoneDownloadWorker2 = r1;
                                        str6 = F;
                                        exc = e;
                                        persephoneDownloadWorker = persephoneDownloadWorker2;
                                        str = str6;
                                        ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                                        dhqjVar2.a = exc;
                                        dhqjVar2.b = null;
                                        dhqjVar2.c = null;
                                        dhqjVar2.k = null;
                                        dhqjVar2.d = null;
                                        dhqjVar2.j = 17;
                                        if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                                        }
                                    }
                                }
                            } catch (dhqx e52) {
                                e = e52;
                                str9 = "doWork";
                                str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                                fcylVar = fcylVar2;
                                str4 = "Persephone sync failed: %s";
                                dhnvVar6 = dhnvVarB;
                                persephoneDownloadWorker3 = r1;
                                str5 = str9;
                                ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                                dhqjVar2.a = e;
                                dhqjVar2.b = null;
                                dhqjVar2.c = null;
                                dhqjVar2.k = null;
                                dhqjVar2.d = null;
                                dhqjVar2.j = 13;
                                objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                                persephoneDownloadWorker4 = persephoneDownloadWorker3;
                                if (objO == fcylVar) {
                                    return fcylVar;
                                }
                                return n(persephoneDownloadWorker4.e());
                            }
                        } catch (dhqx e53) {
                            e = e53;
                            str9 = "doWork";
                            str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                            fcylVar = fcylVar2;
                            str4 = "Persephone sync failed: %s";
                        }
                    } catch (Exception e54) {
                        e = e54;
                        str6 = "doWork";
                        str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                        fcylVar = fcylVar2;
                        persephoneDownloadWorker2 = r1;
                        exc = e;
                        persephoneDownloadWorker = persephoneDownloadWorker2;
                        str = str6;
                        ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                        dhqjVar2.a = exc;
                        dhqjVar2.b = null;
                        dhqjVar2.c = null;
                        dhqjVar2.k = null;
                        dhqjVar2.d = null;
                        dhqjVar2.j = 17;
                        if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                        }
                    }
                }
                return fcylVar2;
            case 1:
                dhnvVar9 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                dhwzVarA = r1.k.a(dhnvVar9);
                dhqjVar2.a = dhnvVar9;
                dhqjVar2.j = 2;
                if (dhwzVarA.g(dhqjVar2) != fcylVar2) {
                }
                return fcylVar2;
            case 2:
                dhnvVar9 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                dhpv dhpvVar22 = r1.n;
                dhqjVar2.a = null;
                dhqjVar2.j = 3;
                break;
            case 3:
                fctl.b(obj);
                return new qao();
            case 4:
                long j7 = dhqjVar2.e;
                dhqh dhqhVar5 = dhqjVar2.k;
                dhnv dhnvVar18 = (dhnv) dhqjVar2.c;
                dhqw dhqwVar4 = (dhqw) dhqjVar2.b;
                dhnv dhnvVar19 = (dhnv) dhqjVar2.a;
                try {
                    fctl.b(obj);
                    j = j7;
                    dhqhVar = dhqhVar5;
                    dhnvVar8 = dhnvVar18;
                    dhqwVar = dhqwVar4;
                    dhnvVar10 = dhnvVar19;
                    Map map22 = (Map) obj;
                    dhpt dhptVar2 = r1.l;
                    z = dhptVar2.b;
                    boolean z42 = dhptVar2.e;
                    dhxi dhxiVar22 = r1.g;
                    dhqjVar2.a = dhnvVar10;
                    dhqjVar2.b = dhqwVar;
                    dhqjVar2.c = dhnvVar8;
                    dhqjVar2.k = dhqhVar;
                    dhqjVar2.d = map22;
                    dhqh dhqhVar42 = dhqhVar;
                    j2 = j;
                    dhqjVar2.e = j2;
                    dhqjVar2.f = z;
                    dhqjVar2.g = z42;
                    dhnv dhnvVar162 = dhnvVar8;
                    dhqjVar2.j = 5;
                    objB = dhxiVar22.b(dhnvVar10, dhqjVar2);
                    if (objB != fcylVar2) {
                    }
                    return fcylVar2;
                } catch (dhqx e55) {
                    e = e55;
                    str7 = "doWork";
                    str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                    fcylVar = fcylVar2;
                    dhnvVar7 = dhnvVar19;
                    str4 = "Persephone sync failed: %s";
                    persephoneDownloadWorker3 = r1;
                    dhnvVar6 = dhnvVar7;
                    str5 = str7;
                    ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                    dhqjVar2.a = e;
                    dhqjVar2.b = null;
                    dhqjVar2.c = null;
                    dhqjVar2.k = null;
                    dhqjVar2.d = null;
                    dhqjVar2.j = 13;
                    objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                    persephoneDownloadWorker4 = persephoneDownloadWorker3;
                    if (objO == fcylVar) {
                    }
                    return n(persephoneDownloadWorker4.e());
                } catch (Exception e56) {
                    exc = e56;
                    str = "doWork";
                    str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                    fcylVar = fcylVar2;
                    dhnvVarB = dhnvVar19;
                    persephoneDownloadWorker = r1;
                    ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                    dhqjVar2.a = exc;
                    dhqjVar2.b = null;
                    dhqjVar2.c = null;
                    dhqjVar2.k = null;
                    dhqjVar2.d = null;
                    dhqjVar2.j = 17;
                    if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                    }
                }
                break;
            case 5:
                boolean z6 = dhqjVar2.g;
                z = dhqjVar2.f;
                j2 = dhqjVar2.e;
                ?? r15 = dhqjVar2.d;
                dhqhVar2 = dhqjVar2.k;
                dhnv dhnvVar20 = (dhnv) dhqjVar2.c;
                dhqw dhqwVar5 = (dhqw) dhqjVar2.b;
                z2 = z6;
                dhnv dhnvVar21 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                dhnvVar11 = dhnvVar20;
                dhqwVar2 = dhqwVar5;
                dhnvVar12 = dhnvVar21;
                map = r15;
                if (obj == null) {
                }
                dhqjVar2.a = dhnvVar12;
                dhnvVar13 = dhnvVar12;
                dhqjVar2.b = null;
                dhqjVar2.c = null;
                dhqjVar2.k = null;
                dhqjVar2.d = null;
                dhqjVar2.e = j2;
                dhqjVar2.j = 6;
                str14 = "doWork";
                str15 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                Map map32 = map;
                str16 = str10;
                i = 1;
                dhqkVar = null;
                i2 = 2;
                objA = dhqwVar2.a(dhnvVar11, dhqhVar2, map32, z, z2, z3, dhqjVar2);
                dhqjVar2 = dhqjVar2;
                if (objA != fcylVar2) {
                }
                return fcylVar2;
            case 6:
                j2 = dhqjVar2.e;
                dhnv dhnvVar22 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                objA = obj;
                dhnvVarB = dhnvVar22;
                str14 = "doWork";
                str15 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                dhqkVar = null;
                str16 = "PersephoneDownloadWorker.kt";
                i = 1;
                i2 = 2;
                dhqv dhqvVar32 = (dhqv) objA;
                dhqk dhqkVar22 = new dhqk(r1, dhqvVar32, dhnvVarB, dhqkVar);
                dhxi dhxiVar32 = r1.g;
                etqc etqcVar32 = dhqvVar32.a;
                if (i != r1.l.b) {
                }
                dhqjVar2.a = dhnvVarB;
                dhqjVar2.b = dhqvVar32;
                dhqjVar2.e = j2;
                dhqjVar2.j = 7;
                objD = dhxiVar32.d(dhnvVarB, etqcVar32, dhqkVar22, dhqjVar2);
                if (objD != fcylVar2) {
                }
                return fcylVar2;
            case 7:
                j2 = dhqjVar2.e;
                dhqv dhqvVar4 = (dhqv) dhqjVar2.b;
                dhnv dhnvVar23 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                dhqvVar = dhqvVar4;
                dhnvVar10 = dhnvVar23;
                str14 = "doWork";
                str15 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                str16 = "PersephoneDownloadWorker.kt";
                i3 = 2;
                objD = obj;
                i = 1;
                zBooleanValue = ((Boolean) objD).booleanValue();
                i4 = i3;
                str17 = str14;
                str18 = str15;
                str21 = str16;
                ekrd ekrdVar4 = (ekrd) f.h().h(str18, str17, 139, str21);
                F = eldz.h.f();
                r1 = dhqvVar.a;
                ekrdVar4.t("Downloaded protections with protection token: %s", F.j(r1.e.I()));
                if (zBooleanValue) {
                }
                return fcylVar2;
            case 8:
                dhnv dhnvVar24 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                str19 = "doWork";
                str15 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                persephoneDownloadWorker5 = r1;
                dhnvVar14 = dhnvVar24;
                try {
                    return new qam();
                } catch (dhqx e57) {
                    e = e57;
                    fcylVar = fcylVar2;
                    str4 = "Persephone sync failed: %s";
                    str2 = str15;
                    persephoneDownloadWorker3 = persephoneDownloadWorker5;
                    dhnvVar6 = dhnvVar14;
                    str5 = str19;
                    ((ekrd) f.i().h(str2, str5, 187, str21)).t(str4, e.getMessage());
                    dhqjVar2.a = e;
                    dhqjVar2.b = null;
                    dhqjVar2.c = null;
                    dhqjVar2.k = null;
                    dhqjVar2.d = null;
                    dhqjVar2.j = 13;
                    objO = persephoneDownloadWorker3.o(dhnvVar6, 33);
                    persephoneDownloadWorker4 = persephoneDownloadWorker3;
                    if (objO == fcylVar) {
                    }
                    return n(persephoneDownloadWorker4.e());
                } catch (Exception e58) {
                    e = e58;
                    dhnvVarB = dhnvVar14;
                    fcylVar = fcylVar2;
                    str2 = str15;
                    persephoneDownloadWorker2 = persephoneDownloadWorker5;
                    str6 = str19;
                    exc = e;
                    persephoneDownloadWorker = persephoneDownloadWorker2;
                    str = str6;
                    ((ekrd) f.i().h(str2, str, 208, str21)).t("Unknown exception during download: %s", exc.getMessage());
                    dhqjVar2.a = exc;
                    dhqjVar2.b = null;
                    dhqjVar2.c = null;
                    dhqjVar2.k = null;
                    dhqjVar2.d = null;
                    dhqjVar2.j = 17;
                    if (persephoneDownloadWorker.o(dhnvVarB, 32) == fcylVar) {
                    }
                }
                break;
            case 9:
                j3 = dhqjVar2.e;
                dhwz dhwzVar2 = (dhwz) dhqjVar2.c;
                dhqvVar = (dhqv) dhqjVar2.b;
                dhnv dhnvVar25 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                dhwzVar = dhwzVar2;
                str15 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                dhnvVar10 = dhnvVar25;
                i4 = 2;
                objF = obj;
                F = "doWork";
                i = 1;
                r1 = r1;
                boolean zBooleanValue22 = ((Boolean) objF).booleanValue();
                etqc etqcVar42 = dhqvVar.a;
                evqsVar = etqcVar42.e;
                evqsVar2 = etqcVar42.d;
                evqsVar2.getClass();
                boolean z52 = dhqvVar.d;
                String str252 = dhqvVar.e;
                dhqjVar2.a = dhnvVar10;
                dhqjVar2.b = dhqvVar;
                dhqjVar2.c = null;
                dhqjVar2.e = j3;
                dhqjVar2.f = zBooleanValue22;
                dhqjVar2.j = 10;
                long j62 = j3;
                r12 = zBooleanValue22;
                j4 = j62;
                str2 = str15;
                r1 = r1;
                dhnvVar10 = dhnvVar10;
                F = F;
                if (dhwzVar.h(evqsVar, evqsVar2, j4, dhqjVar2) != fcylVar2) {
                }
                return fcylVar2;
            case 10:
                boolean z7 = dhqjVar2.f;
                long j8 = dhqjVar2.e;
                dhqvVar = (dhqv) dhqjVar2.b;
                dhnv dhnvVar26 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                j4 = j8;
                r12 = z7;
                dhnvVar10 = dhnvVar26;
                i = 1;
                i4 = 2;
                F = "doWork";
                r1 = r1;
                dhqvVar2 = dhqvVar;
                ekrg ekrgVar22 = f;
                ekrd ekrdVar22 = (ekrd) ekrgVar22.h().h(str2, F, 166, str21);
                etqcVar = dhqvVar2.a;
                str8 = "Persephone sync failed: %s";
                iA = etqb.a(etqcVar.h);
                if (iA != 0) {
                }
                str20 = "UNRECOGNIZED";
                ekrdVar22.C("Download worker finished %s download at %s", str20, j4);
                ekrd ekrdVar322 = (ekrd) ekrgVar22.h().h(str2, F, 174, str21);
                serializedSize = etqcVar2.getSerializedSize();
                if (serializedSize < 1000) {
                }
                ekrdVar322.t("Download worker downloaded protection of size: %s", strD);
                ((ekrd) ekrgVar22.h().h(str2, F, 180, str21)).q("Download worker schedules the next download");
                dhpvVar = r1.n;
                dhqjVar2.a = dhnvVar10;
                dhqjVar2.b = dhqvVar2;
                dhqjVar2.f = r12;
                dhqjVar2.j = 11;
                fcylVar = fcxyVar;
                if (dhpvVar.c(dhnvVar10, dhqjVar2) == fcylVar) {
                }
                break;
            case 11:
                ?? r22 = dhqjVar2.f;
                dhqvVar2 = (dhqv) dhqjVar2.b;
                dhnv dhnvVar27 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                F = "doWork";
                str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                dhnvVarB = dhnvVar27;
                fcylVar = fcylVar2;
                str8 = "Persephone sync failed: %s";
                i = 1;
                r1 = r1;
                dhnvVar10 = r22;
                dhqjVar2.a = dhnvVarB;
                dhqjVar2.b = null;
                dhqjVar2.j = 12;
                String str262 = dhqvVar2.e;
                if (dhnvVar10 == null) {
                }
                r1 = persephoneDownloadWorker6;
                dhnvVar10 = dhnvVar10;
                F = F;
                if (fctx.a == fcylVar) {
                }
                return new qao();
            case 12:
                dhnv dhnvVar28 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                F = "doWork";
                str2 = "com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker";
                fcylVar = fcylVar2;
                str8 = "Persephone sync failed: %s";
                r1 = r1;
                dhnvVar10 = dhnvVar28;
                return new qao();
            case 13:
                fctl.b(obj);
                persephoneDownloadWorker4 = r1;
                return n(persephoneDownloadWorker4.e());
            case 14:
                dhnv dhnvVar29 = (dhnv) dhqjVar2.a;
                fctl.b(obj);
                ((ekrd) f.i().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "doWork", BasePaymentResult.ERROR_REQUEST_FAILED, "PersephoneDownloadWorker.kt")).q("Secure service is unavailable.");
                dhqjVar2.a = null;
                dhqjVar2.j = 15;
                evqs evqsVar6 = evqs.b;
                evqsVar6.getClass();
                m(r1, dhnvVar29, evqsVar6, 5, 34, 0, 16);
                break;
            case 15:
            case 16:
                fctl.b(obj);
                return n(r1.e());
            case 17:
                Exception exc2 = (Exception) dhqjVar2.a;
                fctl.b(obj);
                throw exc2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhqi dhqiVar;
        LinkedHashMap linkedHashMap;
        if (fcxyVar instanceof dhqi) {
            dhqiVar = (dhqi) fcxyVar;
            int i = dhqiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqiVar.d = i - Integer.MIN_VALUE;
            } else {
                dhqiVar = new dhqi(this, fcxyVar);
            }
        }
        Object objC = dhqiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dhqiVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            evtg<etqj> evtgVar = this.p.a(dhnvVar.b).b;
            evtgVar.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(evtgVar, 10)), 16));
            for (etqj etqjVar : evtgVar) {
                String str = etqjVar.b;
                str.getClass();
                linkedHashMap2.put(str, etqjVar.c);
            }
            dhpi dhpiVar = this.q;
            if (dhpiVar == null) {
                return linkedHashMap2;
            }
            ListenableFuture listenableFutureA = dhpiVar.a();
            dhqiVar.a = linkedHashMap2;
            dhqiVar.d = 1;
            objC = fdxs.c(listenableFutureA, dhqiVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            linkedHashMap = linkedHashMap2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dhqiVar.a;
            fctl.b(objC);
            linkedHashMap = obj;
        }
        return fcwa.j(linkedHashMap, (Map) objC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(dhqv dhqvVar, dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhql dhqlVar;
        byte[] bArr;
        if (fcxyVar instanceof dhql) {
            dhqlVar = (dhql) fcxyVar;
            int i = dhqlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhqlVar.c = i - Integer.MIN_VALUE;
            } else {
                dhqlVar = new dhql(this, fcxyVar);
            }
        }
        Object objA = dhqlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhqlVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            etqc etqcVar = dhqvVar.a;
            int i3 = etqcVar.b & 8;
            if (i3 == 0 || (bArr = dhqvVar.b) == null) {
                if (i3 == 0) {
                    ((ekrd) f.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "verifyBinaryTransparency", 346, "PersephoneDownloadWorker.kt")).q("No protection proof found in download blob response");
                } else if (dhqvVar.b == null) {
                    ((ekrd) f.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "verifyBinaryTransparency", 348, "PersephoneDownloadWorker.kt")).q("Response has protection proof, but verification key was not provided");
                }
                seo seoVar = this.r;
                sds sdsVar = (sds) sdt.a.createBuilder();
                sdsVar.copyOnWrite();
                sdt sdtVar = (sdt) sdsVar.instance;
                sdtVar.b |= 1;
                sdtVar.c = false;
                seoVar.copyOnWrite();
                sep sepVar = (sep) seoVar.instance;
                sdt sdtVar2 = (sdt) sdsVar.build();
                sep sepVar2 = sep.a;
                sdtVar2.getClass();
                sepVar.e = sdtVar2;
                sepVar.b |= 4;
                return Boolean.valueOf(!this.l.c);
            }
            evqs evqsVar = etqcVar.d;
            evqsVar.getClass();
            dhzt dhztVarA = dhzs.a(evqsVar);
            evqs evqsVar2 = etqcVar.c;
            evqsVar2.getClass();
            evtg evtgVar = etqcVar.g;
            evtgVar.getClass();
            boolean z = dhqvVar.d;
            String str = dhqvVar.e;
            evqs evqsVar3 = etqcVar.e;
            evqsVar3.getClass();
            dhvy dhvyVar = new dhvy(dhztVarA, null, evqsVar2, evtgVar, true, null, evqsVar3, dhnvVar);
            dhpk dhpkVar = this.m;
            etqy etqyVar = etqcVar.f;
            if (etqyVar == null) {
                etqyVar = etqy.a;
            }
            etqyVar.getClass();
            dhqlVar.c = 1;
            objA = dhpkVar.a(bArr, etqyVar, dhvyVar, dhqlVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        int i4 = ((dhpj) objA).a;
        seo seoVar2 = this.r;
        sds sdsVar2 = (sds) sdt.a.createBuilder();
        boolean z2 = i4 == 0;
        sdsVar2.copyOnWrite();
        sdt sdtVar3 = (sdt) sdsVar2.instance;
        sdtVar3.b |= 1;
        sdtVar3.c = z2;
        if (i4 != 0) {
            sdsVar2.copyOnWrite();
            sdt sdtVar4 = (sdt) sdsVar2.instance;
            sdtVar4.d = i4 - 1;
            sdtVar4.b |= 2;
        } else {
            i4 = 0;
        }
        seoVar2.copyOnWrite();
        sep sepVar3 = (sep) seoVar2.instance;
        sdt sdtVar5 = (sdt) sdsVar2.build();
        sep sepVar4 = sep.a;
        sdtVar5.getClass();
        sepVar3.e = sdtVar5;
        sepVar3.b |= 4;
        ekrd ekrdVar = (ekrd) f.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneDownloadWorker", "verifyBinaryTransparency", 380, "PersephoneDownloadWorker.kt");
        Boolean boolValueOf = Boolean.valueOf(i4 == 0);
        ekrdVar.t("Binary transparency check finished with result %s", boolValueOf);
        if (this.l.c) {
            return boolValueOf;
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PersephoneDownloadWorker(Context context, WorkerParameters workerParameters, dhxi dhxiVar, dhqw dhqwVar, diep diepVar, Optional<dhoc> optional, dhxa dhxaVar, dhpt dhptVar, dhpk dhpkVar, dhpv dhpvVar, dhub dhubVar, dhpl dhplVar, Optional<dhpi> optional2) {
        this(context, workerParameters, dhxiVar, dhqwVar, diepVar, (dhoc) fdct.b(optional), dhxaVar, dhptVar, dhpkVar, dhpvVar, dhubVar, dhplVar, (dhpi) fdct.b(optional2));
        context.getClass();
        workerParameters.getClass();
        dhxiVar.getClass();
        dhqwVar.getClass();
        diepVar.getClass();
        optional.getClass();
        dhxaVar.getClass();
        dhptVar.getClass();
        dhpkVar.getClass();
        dhpvVar.getClass();
        dhubVar.getClass();
        dhplVar.getClass();
        optional2.getClass();
    }
}
