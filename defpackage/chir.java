package defpackage;

import android.content.ContentValues;
import android.content.Context;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chir implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/sms/receive/ReceiveSmsInfoGatherer");
    private final cmqj b;
    private final aydh c;
    private final fcsu d;
    private final fcyh e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final Context l;
    private final cgxm m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chir(cmqj cmqjVar, aydh aydhVar, fcsu fcsuVar, fcyh fcyhVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, Context context) {
        cmqjVar.getClass();
        aydhVar.getClass();
        fcsuVar.getClass();
        fcyhVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        context.getClass();
        this.b = cmqjVar;
        this.c = aydhVar;
        this.d = fcsuVar;
        this.e = fcyhVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.j = fcsuVar6;
        this.k = fcsuVar7;
        this.l = context;
        this.m = new cgxm("ReceiveSmsInfoGatherer");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ContentValues f(chik chikVar, Long l) {
        chia chiaVar = chikVar.d;
        chjn chjnVar = chiaVar.e;
        ContentValues contentValues = new ContentValues();
        String str = chjnVar.a;
        if (str.length() > 0) {
            contentValues.put("subject", str);
        }
        contentValues.put("sub_id", Integer.valueOf(chjnVar.b));
        contentValues.put("reply_path_present", Integer.valueOf(chjnVar.c ? 1 : 0));
        String str2 = chjnVar.d;
        if (str2.length() > 0) {
            contentValues.put("service_center", str2);
        }
        contentValues.put("protocol", Integer.valueOf(chjnVar.e));
        contentValues.put("address", chiaVar.b.o());
        if (this.b.O()) {
            contentValues.put("date_sent", Long.valueOf(chiaVar.c.toEpochMilli()));
        }
        contentValues.put("date", Long.valueOf(chiaVar.d.toEpochMilli()));
        contentValues.put("body", chiaVar.a);
        contentValues.put("m_cls", Integer.valueOf(chiaVar.f - 1));
        if (l != null) {
            contentValues.put("thread_id", Long.valueOf(l.longValue()));
        }
        return contentValues;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r23v0, types: [chir] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(chik chikVar, fcxy fcxyVar) throws Throwable {
        chin chinVar;
        Throwable th;
        ?? r5;
        eieu eieuVarH;
        chik chikVar2;
        boolean z;
        eieu eieuVar;
        ContentValues contentValues;
        Object objE;
        chhu chhuVar;
        ContentValues contentValues2;
        eieu eieuVar2;
        chik chikVar3;
        chik chikVar4 = chikVar;
        if (fcxyVar instanceof chin) {
            chinVar = (chin) fcxyVar;
            int i = chinVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chinVar.d = i - Integer.MIN_VALUE;
            } else {
                chinVar = new chin(this, fcxyVar);
            }
        }
        Object objC = chinVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chinVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                if (!eicg.b(chinVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH = eiiy.h("ReceiveSmsInfoGatherer.buildRawTelephonyData");
                ((ekrd) a.h().h("com/google/android/apps/messaging/shared/pipeline/sms/receive/ReceiveSmsInfoGatherer", "buildRawTelephonyData", 210, "ReceiveSmsInfoGatherer.kt")).q("Resolved buildRawTelephonyData");
                cldr cldrVar = (cldr) this.d.b();
                chia chiaVar = chikVar4.d;
                eiju eijuVarA = cldrVar.a(chiaVar.a, chiaVar.e.b);
                eijuVarA.getClass();
                chinVar.e = chikVar4;
                chinVar.h = eieuVarH;
                chinVar.d = 1;
                objC = fdxs.c(eijuVarA, chinVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    chhu chhuVar2 = chinVar.g;
                    ContentValues contentValues3 = chinVar.f;
                    eieuVar2 = chinVar.h;
                    chikVar3 = chinVar.e;
                    fctl.b(objC);
                    chhuVar = chhuVar2;
                    contentValues2 = contentValues3;
                    chif chifVar = new chif(chikVar3.a, chikVar3.b, chikVar3.c, chikVar3.d, chhuVar, (chhz) objC, contentValues2);
                    fczl.a(eieuVar2, null);
                    return chifVar;
                }
                z = chinVar.a;
                contentValues = chinVar.f;
                eieuVar = chinVar.h;
                chikVar2 = chinVar.e;
                try {
                    fctl.b(objC);
                    chhu chhuVar3 = (chhu) objC;
                    chinVar.e = chikVar2;
                    chinVar.h = eieuVar;
                    chinVar.f = contentValues;
                    chinVar.g = chhuVar3;
                    chinVar.d = 3;
                    objE = e(chikVar2, chhuVar3, z, chinVar);
                    if (objE != fcylVar) {
                        chhuVar = chhuVar3;
                        contentValues2 = contentValues;
                        eieuVar2 = eieuVar;
                        chikVar3 = chikVar2;
                        objC = objE;
                        chif chifVar2 = new chif(chikVar3.a, chikVar3.b, chikVar3.c, chikVar3.d, chhuVar, (chhz) objC, contentValues2);
                        fczl.a(eieuVar2, null);
                        return chifVar2;
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    r5 = eieuVar;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(r5, th);
                        throw th3;
                    }
                }
            }
            eieuVarH = chinVar.h;
            chikVar4 = chinVar.e;
            fctl.b(objC);
            chia chiaVar2 = chikVar4.d;
            String strO = chiaVar2.b.o();
            boolean zI = craf.i(this.l);
            if (((Boolean) objC).booleanValue()) {
                chhz chhzVar = new chhz(true, true, true, zI, bvdk.UNARCHIVED, null, null);
                long jF = ((cmot) this.g.b()).f(cmmo.a, strO);
                if (jF == -1) {
                    ((ekrd) a.h().h("com/google/android/apps/messaging/shared/pipeline/sms/receive/ReceiveSmsInfoGatherer", "bugleDataForOtp", 268, "ReceiveSmsInfoGatherer.kt")).q("Resolved thread to an INVALID_THREAD_ID");
                    jF = -1;
                }
                chif chifVar3 = new chif(chikVar4.a, chikVar4.b, chikVar4.c, chiaVar2, new chhu(barn.a, new cnqj(jF), false), chhzVar, f(chikVar4, Long.valueOf(jF)));
                fczl.a(eieuVarH, null);
                return chifVar3;
            }
            ContentValues contentValuesF = f(chikVar4, null);
            chinVar.e = chikVar4;
            chinVar.h = eieuVarH;
            chinVar.f = contentValuesF;
            chinVar.a = zI;
            chinVar.d = 2;
            Object objD = d(chikVar4, strO, chinVar);
            if (objD != fcylVar) {
                chikVar2 = chikVar4;
                z = zI;
                objC = objD;
                eieuVar = eieuVarH;
                contentValues = contentValuesF;
                chhu chhuVar32 = (chhu) objC;
                chinVar.e = chikVar2;
                chinVar.h = eieuVar;
                chinVar.f = contentValues;
                chinVar.g = chhuVar32;
                chinVar.d = 3;
                objE = e(chikVar2, chhuVar32, z, chinVar);
                if (objE != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th4) {
            th = th4;
            r5 = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final /* synthetic */ Object c(Object obj, fcxy fcxyVar) {
        chil chilVar;
        chil chilVar2 = (chil) obj;
        if (chilVar2 instanceof chik) {
            ekrw ekrwVarH = cgxj.a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
            cgxm cgxmVar = this.m;
            int i = fdcj.a;
            ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chik.class).c());
            chilVar = chilVar2;
        } else {
            ekrw ekrwVarH2 = cgxj.a.h();
            ekrwVarH2.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
            cgxm cgxmVar2 = this.m;
            int i2 = fdcj.a;
            ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chik.class).c(), new fdbi(chilVar2.getClass()).c());
            chilVar = null;
        }
        chik chikVar = (chik) chilVar;
        return chikVar == null ? chilVar2 : eicj.a(this.e, new chiq(this, chikVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:23:0x006d, B:25:0x0078, B:27:0x00a9, B:28:0x00c0, B:31:0x00d7, B:32:0x00e4, B:21:0x004f), top: B:44:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d7 A[Catch: all -> 0x00e6, TRY_ENTER, TryCatch #1 {all -> 0x00e6, blocks: (B:23:0x006d, B:25:0x0078, B:27:0x00a9, B:28:0x00c0, B:31:0x00d7, B:32:0x00e4, B:21:0x004f), top: B:44:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(chik chikVar, String str, fcxy fcxyVar) throws Throwable {
        chio chioVar;
        eieu eieuVarH;
        Throwable th;
        eieu eieuVar;
        Object objC;
        Optional optional;
        if (fcxyVar instanceof chio) {
            chioVar = (chio) fcxyVar;
            int i = chioVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chioVar.c = i - Integer.MIN_VALUE;
            } else {
                chioVar = new chio(this, fcxyVar);
            }
        }
        Object obj = chioVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chioVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = chioVar.e;
            chik chikVar2 = chioVar.d;
            try {
                fctl.b(obj);
                eieuVarH = eieuVar;
                chikVar = chikVar2;
                objC = obj;
                objC.getClass();
                optional = (Optional) objC;
                if (optional.isPresent()) {
                    throw new IllegalStateException(a.u(chikVar.a, "Conversation was not matched for message "));
                }
                ConversationIdType conversationIdTypeC = ((aydb) optional.get()).a().C();
                conversationIdTypeC.getClass();
                cnqj cnqjVarA = ((avmr) this.h.b()).a(((aydb) optional.get()).a().C());
                if (!cnqjVarA.c()) {
                    ((ekrd) a.j().h("com/google/android/apps/messaging/shared/pipeline/sms/receive/ReceiveSmsInfoGatherer", "createConversationData", 137, "ReceiveSmsInfoGatherer.kt")).t("Unable to find threadId for conversation %s", conversationIdTypeC);
                }
                boolean zB = ((aydb) optional.get()).b();
                cnqjVarA.getClass();
                chhu chhuVar = new chhu(conversationIdTypeC, cnqjVarA, zB);
                fczl.a(eieuVarH, null);
                return chhuVar;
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
        if (!eicg.b(chioVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieuVarH = eiiy.h("ReceiveSmsInfoGatherer.createConversationData");
        try {
            chia chiaVar = chikVar.d;
            eiju eijuVarH = this.c.h(str, chiaVar.e.b, chiaVar.b, false);
            eijuVarH.getClass();
            chioVar.d = chikVar;
            chioVar.e = eieuVarH;
            chioVar.c = 1;
            objC = fdxs.c(eijuVarH, chioVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            objC.getClass();
            optional = (Optional) objC;
            if (optional.isPresent()) {
            }
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(chik chikVar, chhu chhuVar, boolean z, fcxy fcxyVar) throws Throwable {
        chip chipVar;
        Throwable th;
        eieu eieuVarH;
        ConversationIdType conversationIdType;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        eieu eieuVar;
        chik chikVar2 = chikVar;
        if (fcxyVar instanceof chip) {
            chipVar = (chip) fcxyVar;
            int i2 = chipVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chipVar.g = i2 - Integer.MIN_VALUE;
            } else {
                chipVar = new chip(this, fcxyVar);
            }
        }
        Object obj = chipVar.e;
        fcyl fcylVar = fcyl.a;
        int i3 = chipVar.g;
        try {
            if (i3 == 0) {
                fctl.b(obj);
                if (!eicg.b(chipVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH = eiiy.h("ReceiveSmsInfoGatherer.createMessageState");
                conversationIdType = chhuVar.a;
                fcsu fcsuVar = this.j;
                boolean zF = ((bwwe) fcsuVar.b()).f(conversationIdType);
                boolean zG = ((bwwe) fcsuVar.b()).g(conversationIdType);
                alqm alqmVar = chikVar2.d.b;
                i = (alqmVar.w() || !((cpjp) this.f.b()).d(alqmVar)) ? 0 : 1;
                akbs akbsVar = (akbs) this.i.b();
                ekgb ekgbVarR = ekgb.r(alqmVar);
                ekgbVarR.getClass();
                boolean z5 = chhuVar.c;
                chipVar.h = chikVar2;
                chipVar.j = eieuVarH;
                chipVar.i = conversationIdType;
                chipVar.a = z;
                chipVar.b = zF;
                chipVar.c = zG;
                chipVar.d = i;
                chipVar.g = 1;
                Object objD = akbsVar.d(conversationIdType, ekgbVarR, z5, chipVar);
                if (objD == fcylVar) {
                    return fcylVar;
                }
                obj = objD;
                z2 = zG;
                z3 = zF;
                z4 = z;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = chipVar.d;
                z2 = chipVar.c;
                z3 = chipVar.b;
                boolean z6 = chipVar.a;
                conversationIdType = chipVar.i;
                eieuVarH = chipVar.j;
                chik chikVar3 = chipVar.h;
                fctl.b(obj);
                i = i4;
                chikVar2 = chikVar3;
                z4 = z6;
            }
            eieuVar = eieuVarH;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Boolean bool = (Boolean) obj;
            boolean zBooleanValue = bool.booleanValue();
            boolean zA = ((crtq) this.k.b()).a(conversationIdType);
            boolean z7 = z3 || z2 || i != 0 || !zBooleanValue || zA;
            ekrd ekrdVar = (ekrd) a.h().h("com/google/android/apps/messaging/shared/pipeline/sms/receive/ReceiveSmsInfoGatherer", "createMessageState", 183, "ReceiveSmsInfoGatherer.kt");
            Boolean boolValueOf = Boolean.valueOf(z7);
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            Boolean boolValueOf3 = Boolean.valueOf(z2);
            boolean z8 = 1 == i;
            ekrdVar.L("New SMS notified %b read %b messageInObservableConversation %b blocked %b isAllowedByParents %b markAsNotifiedForSpam %b", boolValueOf, boolValueOf2, boolValueOf3, Boolean.valueOf(z8), bool, Boolean.valueOf(zA));
            bvdk bvdkVarE = this.c.e(chikVar2.d.b, z8);
            bvdkVarE.getClass();
            chhz chhzVar = new chhz(z7, zBooleanValue, false, z4, bvdkVarE, null, null);
            fczl.a(eieuVar, null);
            return chhzVar;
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
}
