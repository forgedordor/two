package defpackage;

import com.google.android.ims.provisioning.config.MlsConfiguration;
import j$.util.DesugarCollections;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ccuo extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    boolean g;
    int h;
    final /* synthetic */ ccup i;
    final /* synthetic */ String j;
    final /* synthetic */ Optional k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccuo(ccup ccupVar, String str, Optional optional, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.i = ccupVar;
        this.j = str;
        this.k = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccuo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0366 */
    /* JADX DEBUG: Type inference failed for r3v75. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v83. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v31. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v33. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v35. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v39. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x02ed, code lost:
    
        if (defpackage.fdbq.f(r3.a, ((com.google.android.ims.provisioning.config.MlsConfiguration) r12).kdsUrl) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0366, code lost:
    
        if (r2 != r1) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01e6 A[PHI: r2 r3 r12 r13 r14
      0x01e6: PHI (r2v19 cchq) = (r2v16 cchq), (r2v22 cchq) binds: [B:28:0x01e2, B:12:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r3v24 java.lang.Object) = (r3v23 java.lang.Object), (r3v26 java.lang.Object) binds: [B:28:0x01e2, B:12:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r12v16 java.lang.Object) = (r12v15 java.lang.Object), (r12v18 java.lang.Object) binds: [B:28:0x01e2, B:12:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r13v14 java.lang.Object) = (r13v13 java.lang.Object), (r13v16 java.lang.Object) binds: [B:28:0x01e2, B:12:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r14v3 java.lang.String) = (r14v21 java.lang.String), (r14v22 java.lang.String) binds: [B:28:0x01e2, B:12:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x028e A[PHI: r2 r4 r12 r13
      0x028e: PHI (r2v41 ccil) = (r2v38 ccil), (r2v43 ccil) binds: [B:49:0x028c, B:8:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x028e: PHI (r4v22 java.lang.Object) = (r4v18 java.lang.Object), (r4v23 java.lang.Object) binds: [B:49:0x028c, B:8:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x028e: PHI (r12v29 ??) = (r12v42 ??), (r12v43 ??) binds: [B:49:0x028c, B:8:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x028e: PHI (r13v26 java.lang.Object) = (r13v23 java.lang.Object), (r13v27 java.lang.Object) binds: [B:49:0x028c, B:8:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02de A[PHI: r2 r3 r4 r12 r13 r14
      0x02de: PHI (r2v48 boolean) = (r2v45 boolean), (r2v67 boolean) binds: [B:54:0x02dc, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x02de: PHI (r3v55 java.lang.Object) = (r3v53 java.lang.Object), (r3v66 java.lang.Object) binds: [B:54:0x02dc, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x02de: PHI (r4v27 ccil) = (r4v25 ccil), (r4v30 ccil) binds: [B:54:0x02dc, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x02de: PHI (r12v34 java.lang.Object) = (r12v32 java.lang.Object), (r12v35 java.lang.Object) binds: [B:54:0x02dc, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x02de: PHI (r13v31 java.lang.Object) = (r13v38 java.lang.Object), (r13v39 java.lang.Object) binds: [B:54:0x02dc, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x02de: PHI (r14v13 java.lang.Object) = (r14v12 java.lang.Object), (r14v14 java.lang.Object) binds: [B:54:0x02dc, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0044 A[PHI: r2 r3 r4 r12 r13
      0x0044: PHI (r2v44 ccil) = (r2v41 ccil), (r2v47 ccil) binds: [B:51:0x02c0, B:6:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r3v50 java.lang.Object) = (r3v49 java.lang.Object), (r3v54 java.lang.Object) binds: [B:51:0x02c0, B:6:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r4v24 java.lang.Object) = (r4v22 java.lang.Object), (r4v26 java.lang.Object) binds: [B:51:0x02c0, B:6:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r12v31 java.lang.Object) = (r12v40 java.lang.Object), (r12v41 java.lang.Object) binds: [B:51:0x02c0, B:6:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r13v28 java.lang.Object) = (r13v26 java.lang.Object), (r13v30 java.lang.Object) binds: [B:51:0x02c0, B:6:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v29, types: [ccpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r13v33, types: [ccpl] */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6, types: [ccpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v48, types: [cctq] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        String str;
        Object obj2;
        Object obj3;
        cchq cchqVarA;
        Object objB;
        String str2;
        Object objA;
        Object obj4;
        ?? r14;
        Object obj5;
        final ccio ccioVar;
        Object objC2;
        ccio ccioVar2;
        Object obj6;
        Object obj7;
        ccil ccilVarA;
        Object objD;
        Object obj8;
        Object obj9;
        Object obj10;
        ?? r12;
        Object objA2;
        Object obj11;
        Object obj12;
        Object obj13;
        ccil ccilVar;
        boolean zBooleanValue;
        Object objB2;
        Object obj14;
        cccv cccvVar;
        Object objD2;
        ?? r13;
        fcyl fcylVar = fcyl.a;
        switch (this.h) {
            case 0:
                fctl.b(obj);
                ccup ccupVar = this.i;
                if (!((dflr) ccupVar.i.b()).a()) {
                    ekrw ekrwVarH = ccup.a.h();
                    ekrwVarH.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 74, "MlsRcsConfigurationListener.kt")).q("Provisioning for MLS not enabled, skip MLS listener");
                    return null;
                }
                String strI = ((dgsz) ccupVar.j.b()).i(this.j);
                if (strI == null) {
                    strI = String.valueOf(ccupVar.f.b()).concat("-fallbackId");
                }
                String str3 = strI;
                ekrg ekrgVar = ccup.a;
                ekrw ekrwVarE = ekrgVar.e();
                ekrz ekrzVar = eksq.a;
                ekrwVarE.X(ekrzVar, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarE;
                ekrz ekrzVar2 = cqnc.af;
                ekrdVar.X(ekrzVar2, str3);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 83, "MlsRcsConfigurationListener.kt")).q("Provisioning for MLS enabled, continue MLS RCS config listener.");
                Optional optional = this.k;
                if (optional.isEmpty()) {
                    ekrw ekrwVarH2 = ekrgVar.h();
                    ekrwVarH2.X(ekrzVar, "BugleE2eeMls");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                    ekrdVar2.X(ekrzVar2, str3);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 88, "MlsRcsConfigurationListener.kt")).q("missing RCS config, skip MLS listener");
                    ccrj.d(ccupVar.g, str3, emey.RCS_MLS_PROVISIONING_ACS_FAILURE, 2, null, null, null, 56);
                    return null;
                }
                ekrw ekrwVarE2 = ekrgVar.e();
                ekrwVarE2.X(ekrzVar, "BugleE2eeMls");
                ekrd ekrdVar3 = (ekrd) ekrwVarE2;
                ekrdVar3.X(ekrzVar2, str3);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 99, "MlsRcsConfigurationListener.kt")).q("RCS configuration present, continue MLS listener.");
                if (((dgiq) optional.get()).u().isEmpty()) {
                    ekrw ekrwVarH3 = ekrgVar.h();
                    ekrwVarH3.X(ekrzVar, "BugleE2eeMls");
                    ekrd ekrdVar4 = (ekrd) ekrwVarH3;
                    ekrdVar4.X(ekrzVar2, str3);
                    ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 105, "MlsRcsConfigurationListener.kt")).q("RCS config missing MLS component, skip MLS listener");
                    ccrj.d(ccupVar.g, str3, emey.RCS_MLS_PROVISIONING_ACS_FAILURE, 3, null, null, null, 56);
                    return null;
                }
                ekrw ekrwVarE3 = ekrgVar.e();
                ekrwVarE3.X(ekrzVar, "BugleE2eeMls");
                ekrd ekrdVar5 = (ekrd) ekrwVarE3;
                ekrdVar5.X(ekrzVar2, str3);
                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 116, "MlsRcsConfigurationListener.kt")).q("MLS config present, continue MLS listener.");
                ccrj.d(ccupVar.g, str3, emey.RCS_MLS_PROVISIONING_ACS_SUCCESS, 0, null, null, null, 60);
                aubq aubqVarA = ((asqx) ccupVar.d.b()).a(((cqej) ccupVar.b.b()).b((dgiq) optional.get()), false);
                ccpm ccpmVar = (ccpm) ccupVar.c.b();
                aubqVarA.getClass();
                this.a = str3;
                this.h = 1;
                objC = ccpmVar.c(aubqVarA);
                str = str3;
                if (objC != fcylVar) {
                    obj2 = (ccpl) objC;
                    obj3 = (MlsConfiguration) ((dgiq) this.k.get()).u().get();
                    cchqVarA = this.i.l.a(this.j, 4);
                    this.a = str;
                    this.b = obj2;
                    this.c = obj3;
                    this.d = cchqVarA;
                    this.h = 2;
                    objB = cchqVarA.b(this);
                    str2 = str;
                    if (objB != fcylVar) {
                        ccio ccioVar3 = (ccio) objB;
                        this.a = str2;
                        this.b = obj2;
                        this.c = obj3;
                        this.d = ccioVar3;
                        this.h = 3;
                        objA = cchqVarA.a(this);
                        if (objA != fcylVar) {
                            obj4 = str2;
                            r14 = obj2;
                            obj5 = obj3;
                            ccioVar = ccioVar3;
                            ccio ccioVar4 = (ccio) objA;
                            if (ccioVar == null && ccioVar4 != null) {
                                ekrw ekrwVarE4 = ccup.a.e();
                                ekrwVarE4.X(eksq.a, "BugleE2eeMls");
                                ekrd ekrdVar6 = (ekrd) ekrwVarE4;
                                ekrdVar6.X(cqnc.af, obj4);
                                ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 144, "MlsRcsConfigurationListener.kt")).q("Keypair data found, continue MLS listener.");
                                ccup ccupVar2 = this.i;
                                this.a = obj4;
                                this.b = r14;
                                this.c = obj5;
                                this.d = ccioVar;
                                this.e = ccioVar4;
                                ahmf ahmfVar = ccupVar2.k;
                                this.f = ahmfVar;
                                this.h = 4;
                                objC2 = r14.c();
                                if (objC2 != fcylVar) {
                                    ccioVar2 = ccioVar4;
                                    obj6 = ahmfVar;
                                    obj7 = r14;
                                    ccilVarA = ((ahmf) obj6).a((String) objC2, 4);
                                    this.a = obj4;
                                    this.b = obj7;
                                    this.c = obj5;
                                    this.d = ccioVar2;
                                    this.e = ccilVarA;
                                    this.f = null;
                                    this.h = 5;
                                    final String strM = ccil.m(3, ccilVarA.b);
                                    objD = ccilVarA.a.d(new fdap() { // from class: ccia
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj15) {
                                            cchw cchwVar = (cchw) obj15;
                                            cchwVar.getClass();
                                            cchr cchrVar = (cchr) cchwVar.toBuilder();
                                            cchrVar.getClass();
                                            DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                                            ccht cchtVar = ccht.a;
                                            evub evubVar = cchwVar.b;
                                            String str4 = strM;
                                            if (evubVar.containsKey(str4)) {
                                                cchtVar = (ccht) evubVar.get(str4);
                                            }
                                            ccio ccioVar5 = ccioVar;
                                            cchtVar.getClass();
                                            cchs cchsVar = (cchs) cchtVar.toBuilder();
                                            cchsVar.getClass();
                                            cchsVar.copyOnWrite();
                                            ((ccht) cchsVar.instance).f = ccioVar5.a;
                                            cchsVar.copyOnWrite();
                                            ((ccht) cchsVar.instance).g = ccioVar5.b;
                                            cchy.b(str4, cchx.a(cchsVar), cchrVar);
                                            return cchy.a(cchrVar);
                                        }
                                    }, this);
                                    if (objD != fcylVar) {
                                        objD = fctx.a;
                                    }
                                    if (objD != fcylVar) {
                                        objD = fctx.a;
                                    }
                                    if (objD != fcylVar) {
                                        obj8 = obj5;
                                        obj9 = obj7;
                                        obj10 = obj4;
                                        this.a = obj10;
                                        this.b = obj9;
                                        this.c = obj8;
                                        this.d = ccilVarA;
                                        this.e = null;
                                        this.h = 6;
                                        r12 = obj9;
                                        if (ccilVarA.g(ccioVar2, this) != fcylVar) {
                                            ekrw ekrwVarE5 = ccup.a.e();
                                            ekrwVarE5.X(eksq.a, "BugleE2eeMls");
                                            ekrd ekrdVar7 = (ekrd) ekrwVarE5;
                                            ekrdVar7.X(cqnc.af, obj10);
                                            ((ekrd) ekrdVar7.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 152, "MlsRcsConfigurationListener.kt")).q("Checking if certificates need to be refreshed");
                                            ccup ccupVar3 = this.i;
                                            this.a = obj10;
                                            this.b = r12;
                                            this.c = obj8;
                                            this.d = ccilVarA;
                                            this.h = 7;
                                            objA2 = ccupVar3.h.a(r12, this);
                                            obj11 = r12;
                                            if (objA2 != fcylVar) {
                                                obj12 = obj10;
                                                Object obj15 = obj11;
                                                obj13 = obj8;
                                                ccilVar = ccilVarA;
                                                zBooleanValue = ((Boolean) objA2).booleanValue();
                                                this.a = obj12;
                                                this.b = obj15;
                                                this.c = obj13;
                                                this.d = ccilVar;
                                                this.g = zBooleanValue;
                                                this.h = 8;
                                                objB2 = ccilVar.b(this);
                                                obj14 = obj15;
                                                if (objB2 != fcylVar) {
                                                    cccvVar = (cccv) objB2;
                                                    if (cccvVar != null) {
                                                        r13 = obj14;
                                                        break;
                                                    }
                                                    if (cccvVar != null) {
                                                        ekrw ekrwVarH4 = ccup.a.h();
                                                        ekrwVarH4.X(eksq.a, "BugleE2eeMls");
                                                        ekrd ekrdVar8 = (ekrd) ekrwVarH4;
                                                        ekrdVar8.X(cqnc.af, obj12);
                                                        ((ekrd) ekrdVar8.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 160, "MlsRcsConfigurationListener.kt")).t("KDS url not set, setting to: %s", ((MlsConfiguration) obj13).kdsUrl);
                                                    } else {
                                                        ekrw ekrwVarH5 = ccup.a.h();
                                                        ekrwVarH5.X(eksq.a, "BugleE2eeMls");
                                                        ekrd ekrdVar9 = (ekrd) ekrwVarH5;
                                                        ekrdVar9.X(cqnc.af, obj12);
                                                        ((ekrd) ekrdVar9.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 165, "MlsRcsConfigurationListener.kt")).D("KDS url was: %s, now setting to: %s. Fetching new certificate chain.", cccvVar, ((MlsConfiguration) obj13).kdsUrl);
                                                    }
                                                    final String str4 = ((MlsConfiguration) obj13).kdsUrl;
                                                    this.a = obj12;
                                                    this.b = obj14;
                                                    this.c = obj13;
                                                    this.d = null;
                                                    this.h = 9;
                                                    final String strM2 = ccil.m(3, ccilVar.b);
                                                    objD2 = ccilVar.a.d(new fdap() { // from class: ccic
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.fdap
                                                        public final Object invoke(Object obj16) {
                                                            cchw cchwVar = (cchw) obj16;
                                                            cchwVar.getClass();
                                                            cchr cchrVar = (cchr) cchwVar.toBuilder();
                                                            cchrVar.getClass();
                                                            DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                                                            ccht cchtVar = ccht.a;
                                                            evub evubVar = cchwVar.b;
                                                            String str5 = strM2;
                                                            if (evubVar.containsKey(str5)) {
                                                                cchtVar = (ccht) evubVar.get(str5);
                                                            }
                                                            String str6 = str4;
                                                            cchtVar.getClass();
                                                            cchs cchsVar = (cchs) cchtVar.toBuilder();
                                                            cchsVar.getClass();
                                                            str6.getClass();
                                                            cchsVar.copyOnWrite();
                                                            ((ccht) cchsVar.instance).i = str6;
                                                            cchy.b(str5, cchx.a(cchsVar), cchrVar);
                                                            return cchy.a(cchrVar);
                                                        }
                                                    }, this);
                                                    if (objD2 != fcylVar) {
                                                        objD2 = fctx.a;
                                                    }
                                                    if (objD2 != fcylVar) {
                                                        objD2 = fctx.a;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                ekrw ekrwVarJ = ccup.a.j();
                                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                                ekrd ekrdVar10 = (ekrd) ekrwVarJ;
                                ekrdVar10.X(cqnc.af, obj4);
                                ((ekrd) ekrdVar10.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 134, "MlsRcsConfigurationListener.kt")).q("keypair data not found, skip MLS listener.");
                                ccrj.d(this.i.g, (String) obj4, emey.RCS_MLS_PROVISIONING_FAILED_KEYPAIRS_MISSING, 0, null, null, null, 60);
                                return null;
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                ?? r2 = this.a;
                fctl.b(obj);
                str = r2;
                objC = obj;
                obj2 = (ccpl) objC;
                obj3 = (MlsConfiguration) ((dgiq) this.k.get()).u().get();
                cchqVarA = this.i.l.a(this.j, 4);
                this.a = str;
                this.b = obj2;
                this.c = obj3;
                this.d = cchqVarA;
                this.h = 2;
                objB = cchqVarA.b(this);
                str2 = str;
                if (objB != fcylVar) {
                }
                return fcylVar;
            case 2:
                cchqVarA = (cchq) this.d;
                obj3 = this.c;
                obj2 = this.b;
                ?? r142 = this.a;
                fctl.b(obj);
                objB = obj;
                str2 = r142;
                ccio ccioVar32 = (ccio) objB;
                this.a = str2;
                this.b = obj2;
                this.c = obj3;
                this.d = ccioVar32;
                this.h = 3;
                objA = cchqVarA.a(this);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 3:
                ccio ccioVar5 = (ccio) this.d;
                Object obj16 = this.c;
                Object obj17 = this.b;
                Object obj18 = this.a;
                fctl.b(obj);
                obj4 = obj18;
                r14 = obj17;
                obj5 = obj16;
                ccioVar = ccioVar5;
                objA = obj;
                ccio ccioVar42 = (ccio) objA;
                if (ccioVar == null) {
                }
                ekrw ekrwVarJ2 = ccup.a.j();
                ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar102 = (ekrd) ekrwVarJ2;
                ekrdVar102.X(cqnc.af, obj4);
                ((ekrd) ekrdVar102.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 134, "MlsRcsConfigurationListener.kt")).q("keypair data not found, skip MLS listener.");
                ccrj.d(this.i.g, (String) obj4, emey.RCS_MLS_PROVISIONING_FAILED_KEYPAIRS_MISSING, 0, null, null, null, 60);
                return null;
            case 4:
                obj6 = this.f;
                ccio ccioVar6 = (ccio) this.e;
                ccioVar = (ccio) this.d;
                obj5 = this.c;
                Object obj19 = this.b;
                obj4 = this.a;
                fctl.b(obj);
                ccioVar2 = ccioVar6;
                objC2 = obj;
                obj7 = obj19;
                ccilVarA = ((ahmf) obj6).a((String) objC2, 4);
                this.a = obj4;
                this.b = obj7;
                this.c = obj5;
                this.d = ccioVar2;
                this.e = ccilVarA;
                this.f = null;
                this.h = 5;
                final String strM3 = ccil.m(3, ccilVarA.b);
                objD = ccilVarA.a.d(new fdap() { // from class: ccia
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj152) {
                        cchw cchwVar = (cchw) obj152;
                        cchwVar.getClass();
                        cchr cchrVar = (cchr) cchwVar.toBuilder();
                        cchrVar.getClass();
                        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                        ccht cchtVar = ccht.a;
                        evub evubVar = cchwVar.b;
                        String str42 = strM3;
                        if (evubVar.containsKey(str42)) {
                            cchtVar = (ccht) evubVar.get(str42);
                        }
                        ccio ccioVar52 = ccioVar;
                        cchtVar.getClass();
                        cchs cchsVar = (cchs) cchtVar.toBuilder();
                        cchsVar.getClass();
                        cchsVar.copyOnWrite();
                        ((ccht) cchsVar.instance).f = ccioVar52.a;
                        cchsVar.copyOnWrite();
                        ((ccht) cchsVar.instance).g = ccioVar52.b;
                        cchy.b(str42, cchx.a(cchsVar), cchrVar);
                        return cchy.a(cchrVar);
                    }
                }, this);
                if (objD != fcylVar) {
                }
                if (objD != fcylVar) {
                }
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 5:
                ccilVarA = (ccil) this.e;
                ccio ccioVar7 = (ccio) this.d;
                Object obj20 = this.c;
                Object obj21 = this.b;
                Object obj22 = this.a;
                fctl.b(obj);
                ccioVar2 = ccioVar7;
                obj8 = obj20;
                obj9 = obj21;
                obj10 = obj22;
                this.a = obj10;
                this.b = obj9;
                this.c = obj8;
                this.d = ccilVarA;
                this.e = null;
                this.h = 6;
                r12 = obj9;
                if (ccilVarA.g(ccioVar2, this) != fcylVar) {
                }
                return fcylVar;
            case 6:
                ccilVarA = (ccil) this.d;
                obj8 = this.c;
                Object obj23 = this.b;
                obj10 = this.a;
                fctl.b(obj);
                r12 = obj23;
                ekrw ekrwVarE52 = ccup.a.e();
                ekrwVarE52.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar72 = (ekrd) ekrwVarE52;
                ekrdVar72.X(cqnc.af, obj10);
                ((ekrd) ekrdVar72.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 152, "MlsRcsConfigurationListener.kt")).q("Checking if certificates need to be refreshed");
                ccup ccupVar32 = this.i;
                this.a = obj10;
                this.b = r12;
                this.c = obj8;
                this.d = ccilVarA;
                this.h = 7;
                objA2 = ccupVar32.h.a(r12, this);
                obj11 = r12;
                if (objA2 != fcylVar) {
                }
                return fcylVar;
            case 7:
                ccilVarA = (ccil) this.d;
                obj8 = this.c;
                Object obj24 = this.b;
                obj10 = this.a;
                fctl.b(obj);
                objA2 = obj;
                obj11 = obj24;
                obj12 = obj10;
                Object obj152 = obj11;
                obj13 = obj8;
                ccilVar = ccilVarA;
                zBooleanValue = ((Boolean) objA2).booleanValue();
                this.a = obj12;
                this.b = obj152;
                this.c = obj13;
                this.d = ccilVar;
                this.g = zBooleanValue;
                this.h = 8;
                objB2 = ccilVar.b(this);
                obj14 = obj152;
                if (objB2 != fcylVar) {
                }
                return fcylVar;
            case 8:
                zBooleanValue = this.g;
                ccilVar = (ccil) this.d;
                obj13 = this.c;
                Object obj25 = this.b;
                obj12 = this.a;
                fctl.b(obj);
                objB2 = obj;
                obj14 = obj25;
                cccvVar = (cccv) objB2;
                if (cccvVar != null) {
                }
                if (cccvVar != null) {
                }
                final String str42 = ((MlsConfiguration) obj13).kdsUrl;
                this.a = obj12;
                this.b = obj14;
                this.c = obj13;
                this.d = null;
                this.h = 9;
                final String strM22 = ccil.m(3, ccilVar.b);
                objD2 = ccilVar.a.d(new fdap() { // from class: ccic
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj162) {
                        cchw cchwVar = (cchw) obj162;
                        cchwVar.getClass();
                        cchr cchrVar = (cchr) cchwVar.toBuilder();
                        cchrVar.getClass();
                        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                        ccht cchtVar = ccht.a;
                        evub evubVar = cchwVar.b;
                        String str5 = strM22;
                        if (evubVar.containsKey(str5)) {
                            cchtVar = (ccht) evubVar.get(str5);
                        }
                        String str6 = str42;
                        cchtVar.getClass();
                        cchs cchsVar = (cchs) cchtVar.toBuilder();
                        cchsVar.getClass();
                        str6.getClass();
                        cchsVar.copyOnWrite();
                        ((ccht) cchsVar.instance).i = str6;
                        cchy.b(str5, cchx.a(cchsVar), cchrVar);
                        return cchy.a(cchrVar);
                    }
                }, this);
                if (objD2 != fcylVar) {
                }
                if (objD2 != fcylVar) {
                }
                break;
            default:
                Object obj26 = this.c;
                Object obj27 = this.b;
                Object obj28 = this.a;
                fctl.b(obj);
                obj13 = obj26;
                obj14 = obj27;
                obj12 = obj28;
                zBooleanValue = true;
                r13 = obj14;
                if (!zBooleanValue) {
                    ccrj.d(this.i.g, (String) obj12, emey.RCS_MLS_PROVISIONING_KDS_SKIP_REFRESH_NOT_NEEDED, 0, null, null, null, 60);
                    ekrw ekrwVarH6 = ccup.a.h();
                    ekrwVarH6.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar11 = (ekrd) ekrwVarH6;
                    ekrdVar11.X(cqnc.af, obj12);
                    ((ekrd) ekrdVar11.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 183, "MlsRcsConfigurationListener.kt")).q("no certificates need to be refreshed, skip triggering certificate chain download");
                    return null;
                }
                ekrw ekrwVarE6 = ccup.a.e();
                ekrwVarE6.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar12 = (ekrd) ekrwVarE6;
                ekrdVar12.X(cqnc.af, obj12);
                ((ekrd) ekrdVar12.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsRcsConfigurationListener$onRcsConfigurationUpdate$1", "invokeSuspend", 189, "MlsRcsConfigurationListener.kt")).q("Certificates need to be refreshed, queueing the worker.");
                ccup ccupVar4 = this.i;
                cctu cctuVar = (cctu) cctv.a.createBuilder();
                cctuVar.getClass();
                ccps ccpsVarA = r13.a();
                cctuVar.copyOnWrite();
                cctv cctvVar = (cctv) cctuVar.instance;
                cctvVar.c = ccpsVarA;
                cctvVar.b |= 1;
                MlsConfiguration mlsConfiguration = (MlsConfiguration) obj13;
                evqs evqsVarX = evqs.x(mlsConfiguration.signedEncryptionIdentityProofTbs);
                cctuVar.copyOnWrite();
                ((cctv) cctuVar.instance).d = evqsVarX;
                String str5 = mlsConfiguration.acsPublicIdentityKey;
                evqs evqsVarA = str5 == null ? evqs.b : evqs.A(str5);
                cctt ccttVar = ccupVar4.e;
                evqsVarA.getClass();
                cctuVar.copyOnWrite();
                ((cctv) cctuVar.instance).e = evqsVarA;
                cctuVar.copyOnWrite();
                ((cctv) cctuVar.instance).f = "";
                evvo evvoVar = (evvo) evvp.a.createBuilder();
                evvoVar.getClass();
                evvq.b(mlsConfiguration.signedEncryptionIdentityExpirySeconds, evvoVar);
                evvp evvpVarA = evvq.a(evvoVar);
                cctuVar.copyOnWrite();
                cctv cctvVar2 = (cctv) cctuVar.instance;
                cctvVar2.g = evvpVarA;
                cctvVar2.b |= 2;
                obj12.getClass();
                cctuVar.copyOnWrite();
                ((cctv) cctuVar.instance).h = (String) obj12;
                evsn evsnVarBuild = cctuVar.build();
                evsnVarBuild.getClass();
                ((cazj) ccttVar.a.b()).a(cbcu.f("key_delivery_service_registration_work_handler", (cctv) evsnVarBuild));
                return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ccuo(this.i, this.j, this.k, fcxyVar);
    }
}
