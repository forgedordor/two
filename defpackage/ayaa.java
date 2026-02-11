package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.time.Duration;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayaa extends fcyz implements fdat {
    int a;
    final /* synthetic */ aymo b;
    final /* synthetic */ aybe c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    Object i;
    Object j;
    Object k;
    Object l;
    Object m;
    Object n;
    Object o;
    Object p;
    int q;
    long r;
    boolean s;
    boolean t;
    boolean u;
    private /* synthetic */ Object v;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayaa(fcxy fcxyVar, aymo aymoVar, aybe aybeVar) {
        super(2, fcxyVar);
        this.b = aymoVar;
        this.c = aybeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ayaa) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x09de, code lost:
    
        if (r0 != r10) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0a67, code lost:
    
        if (r3 != r10) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0a97  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0b1c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0b72  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0be8 A[PHI: r1 r2 r4 r6 r7 r8 r9 r10 r11 r12 r13 r14 r15 r18 r20
      0x0be8: PHI (r1v46 java.lang.Object) = (r1v37 java.lang.Object), (r1v48 java.lang.Object) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r2v71 long) = (r2v65 long), (r2v74 long) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r4v105 brvp) = (r4v97 brvp), (r4v108 brvp) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r6v60 int) = (r6v39 int), (r6v61 int) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r7v58 cmtz) = (r7v48 cmtz), (r7v59 cmtz) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r8v40 axzs) = (r8v31 axzs), (r8v42 axzs) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r9v59 baqv) = (r9v50 baqv), (r9v61 baqv) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r10v63 fdci) = (r10v54 fdci), (r10v65 fdci) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r11v57 java.lang.String) = (r11v48 java.lang.String), (r11v59 java.lang.String) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r12v50 fdce) = (r12v41 fdce), (r12v52 fdce) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r13v40 java.lang.String) = (r13v31 java.lang.String), (r13v42 java.lang.String) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r14v32 cmny) = (r14v23 cmny), (r14v34 cmny) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r15v29 fdci) = (r15v20 fdci), (r15v31 fdci) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r18v26 boolean) = (r18v21 boolean), (r18v27 boolean) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]
      0x0be8: PHI (r20v15 axcy) = (r20v9 axcy), (r20v16 axcy) binds: [B:169:0x0bfe, B:166:0x0be6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0c54  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0c84  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0d44 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0d9d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0db9  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0e54  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0e75  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0efc  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0f77  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0f9e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x1003  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x1017  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x1079  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x108d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x10e6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x1119 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x11e9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x11f3  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x1248  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x129b  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x12f1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x12f9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x134a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x13b7  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x13f7  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x085e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0878  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcxy fcxyVar;
        fdjx fdjxVar;
        int iB;
        Object objP;
        byte[] bArrA;
        long jE;
        Object objA;
        fcyh fcyhVarA;
        ayam ayamVar;
        axcy axcyVar;
        fdjx fdjxVar2;
        Object objQ;
        int i;
        axcy axcyVar2;
        fdjx fdjxVar3;
        cmny cmnyVar;
        fdci fdciVar;
        fdce fdceVar;
        fdci fdciVar2;
        fdce fdceVar2;
        cmny cmnyVar2;
        int i2;
        Object objA2;
        Object obj2;
        cmny cmnyVar3;
        fdjx fdjxVar4;
        String str;
        fdci fdciVar3;
        axcy axcyVar3;
        long j;
        fdce fdceVar3;
        int i3;
        cmtz cmtzVar;
        fdce fdceVar4;
        fdci fdciVar4;
        String str2;
        cczi ccziVar;
        Object objA3;
        axcy axcyVar4;
        cmtz cmtzVar2;
        String strN;
        int i4;
        cmtz cmtzVar3;
        String str3;
        cmny cmnyVar4;
        fdjx fdjxVar5;
        fdci fdciVar5;
        String str4;
        Object objA4;
        Object obj3;
        fdci fdciVar6;
        axcy axcyVar5;
        fdci fdciVar7;
        fdce fdceVar5;
        cmtz cmtzVar4;
        cmny cmnyVar5;
        fdci fdciVar8;
        alqm alqmVarF;
        cmtz cmtzVar5;
        fdci fdciVar9;
        long j2;
        baqv baqvVarA;
        AtomicBoolean atomicBoolean;
        long j3;
        Object objD;
        int i5;
        int i6;
        fdce fdceVar6;
        String str5;
        cmtz cmtzVar6;
        axzs axzsVar;
        cmtz cmtzVar7;
        Object objN;
        String str6;
        cmny cmnyVar6;
        fdci fdciVar10;
        axcy axcyVar6;
        baqv baqvVar;
        fdci fdciVar11;
        cmtz cmtzVar8;
        String str7;
        int i7;
        brvp brvpVarI;
        long j4;
        Object objA5;
        fdce fdceVar7;
        int i8;
        axzs axzsVar2;
        cmtz cmtzVar9;
        String str8;
        alqm alqmVarF2;
        long j5;
        Object objA6;
        Object obj4;
        baqv baqvVar2;
        cmtz cmtzVar10;
        String str9;
        fdci fdciVar12;
        axzs axzsVar3;
        axcy axcyVar7;
        String str10;
        fdci fdciVar13;
        fdce fdceVar8;
        Object obj5;
        boolean zBooleanValue;
        boolean z;
        cmny cmnyVar7;
        fdci fdciVar14;
        fdce fdceVar9;
        String str11;
        fdci fdciVar15;
        String str12;
        axzs axzsVar4;
        baqv baqvVar3;
        brvp brvpVar;
        int i9;
        cmtz cmtzVar11;
        long j6;
        axcy axcyVar8;
        axzs axzsVar5;
        axcy axcyVar9;
        Object objN2;
        cczi ccziVar2;
        long j7;
        boolean z2;
        int i10;
        fdci fdciVar16;
        String str13;
        cmny cmnyVar8;
        long j8;
        axzs axzsVar6;
        baqv baqvVar4;
        brvp brvpVar2;
        cmtz cmtzVar12;
        fdce fdceVar10;
        String str14;
        fdci fdciVar17;
        axzs axzsVar7;
        axzs axzsVar8;
        cmny cmnyVar9;
        boolean z3;
        Object objO;
        axzs axzsVar9;
        int i11;
        brvp brvpVar3;
        cmtz cmtzVar13;
        axzs axzsVar10;
        baqv baqvVar5;
        fdci fdciVar18;
        String str15;
        fdce fdceVar11;
        long j9;
        axzs axzsVar11;
        axzs axzsVar12;
        boolean zP;
        axzs axzsVar13;
        brvp brvpVar4;
        cmtz cmtzVar14;
        axzs axzsVar14;
        Object obj6;
        Object obj7;
        cmny cmnyVar10;
        fdci fdciVar19;
        brvp brvpVar5;
        axzs axzsVar15;
        cmtz cmtzVar15;
        Object obj8;
        boolean z4;
        fdce fdceVar12;
        boolean z5;
        Object objC;
        String str16;
        axzs axzsVar16;
        boolean z6;
        Object obj9;
        baqv baqvVar6;
        String str17;
        long j10;
        Object obj10;
        cmtz cmtzVar16;
        boolean z7;
        axzs axzsVar17;
        fdce fdceVar13;
        Object obj11;
        cmny cmnyVar11;
        int i12;
        boolean z8;
        fdci fdciVar20;
        Object obj12;
        Object objA7;
        Object obj13;
        boolean z9;
        cmny cmnyVar12;
        Object obj14;
        String str18;
        String str19;
        fdci fdciVar21;
        fdce fdceVar14;
        Object obj15;
        axzs axzsVar18;
        baqv baqvVar7;
        long j11;
        int i13;
        cmtz cmtzVar17;
        axzs axzsVar19;
        bvdk bvdkVar;
        fdce fdceVar15;
        fdci fdciVar22;
        boolean z10;
        String str20;
        Object obj16;
        long j12;
        int i14;
        fdci fdciVar23;
        baqv baqvVar8;
        boolean z11;
        cmny cmnyVar13;
        Object objA8;
        int i15;
        boolean z12;
        fdci fdciVar24;
        String str21;
        Object obj17;
        boolean z13;
        Object objD2;
        Object obj18;
        axcy axcyVar10;
        Object obj19;
        brvp brvpVar6;
        baqv baqvVar9;
        cmny cmnyVar14;
        fdce fdceVar16;
        String str22;
        boolean z14;
        axzs axzsVar20;
        Object obj20;
        int i16;
        long j13;
        boolean z15;
        long j14;
        boolean z16;
        fdce fdceVar17;
        Object obj21;
        String str23;
        brvp brvpVar7;
        bvdk bvdkVar2;
        ConversationIdType conversationIdType;
        boolean z17;
        Object objA9;
        Object obj22;
        fdce fdceVar18;
        Object obj23;
        ConversationIdType conversationIdType2;
        String str24;
        brvp brvpVar8;
        Object obj24;
        baqv baqvVar10;
        long j15;
        brvp brvpVar9;
        boolean z18;
        cmny cmnyVar15;
        String str25;
        boolean z19;
        boolean z20;
        Object obj25;
        fdce fdceVar19;
        fdci fdciVar25;
        String str26;
        int i17;
        bvdk bvdkVar3;
        Object objA10;
        String str27;
        String str28;
        fdce fdceVar20;
        boolean z21;
        boolean z22;
        brvp brvpVar10;
        cmny cmnyVar16;
        boolean z23;
        boolean z24;
        boolean z25;
        Object objA11;
        Object obj26;
        fdci fdciVar26;
        boolean z26;
        axcy axcyVar11;
        fdce fdceVar21;
        brvp brvpVar11;
        bvdk bvdkVar4;
        int i18;
        String str29;
        String str30;
        cmny cmnyVar17;
        boolean z27;
        boolean zG;
        Object obj27;
        brvp brvpVar12;
        axcy axcyVar12;
        String str31;
        cmny cmnyVar18;
        boolean z28;
        bvdk bvdkVar5;
        boolean z29;
        baqv baqvVar11;
        cmny cmnyVar19;
        ConversationIdType conversationIdType3;
        int i19;
        long j16;
        String str32;
        boolean z30;
        long j17;
        boolean z31;
        Object objA12;
        boolean z32;
        axcy axcyVar13;
        fdce fdceVar22;
        boolean z33;
        boolean z34;
        boolean z35;
        boolean z36;
        boolean z37;
        brvp brvpVar13;
        Object obj28;
        axcy axcyVar14;
        cmny cmnyVar20;
        fdce fdceVar23;
        long j18;
        boolean z38;
        Object objA13;
        Object obj29;
        fdce fdceVar24;
        Object obj30;
        String str33;
        String str34;
        axcy axcyVar15;
        int i20;
        bvdk bvdkVar6;
        fdci fdciVar27;
        cmny cmnyVar21;
        boolean z39;
        Object objL;
        cmny cmnyVar22;
        String str35;
        brvp brvpVar14;
        boolean z40;
        long j19;
        ConversationIdType conversationIdType4;
        baqv baqvVar12;
        fdci fdciVar28;
        fdce fdceVar25;
        fdce fdceVar26;
        boolean z41;
        cmny cmnyVar23;
        ConversationIdType conversationIdType5;
        Object objD3;
        int i21;
        fdci fdciVar29;
        fdci fdciVar30;
        boolean z42;
        cmny cmnyVar24;
        fcyh fcyhVarA2;
        ayaj ayajVar;
        fdci fdciVar31;
        Object objD4 = fcym.d();
        switch (this.a) {
            case 0:
                fcxyVar = null;
                fctl.b(obj);
                fdjxVar = (fdjx) this.v;
                aymo aymoVar = this.b;
                iB = aymoVar.b("sub_id", -1);
                int iB2 = aymoVar.b("mcc_mnc", 0);
                aymoVar.b("carrier_id", 0);
                aybe aybeVar = this.c;
                if (!aybeVar.Z.a(iB).p()) {
                    ((ains) aybeVar.ag.b()).g(!((ctce) aybeVar.K.b()).b() ? "Bugle.Mms.MmsDisabled.Receiving.Messages" : crad.d() ? "Bugle.Mms.MmsDisabled.Receiving.Messages.Samsung.Watch" : crad.a() ? "Bugle.Mms.MmsDisabled.Receiving.Messages.Pixel.Watch" : "Bugle.Mms.MmsDisabled.Receiving.Messages.Other.Oem.Watch", iB2);
                    if (((Boolean) axzp.b.e()).booleanValue()) {
                        aybe.a.r("Dropping incoming MMS: MMS is disabled by the carrier.");
                        return null;
                    }
                }
                if (((Boolean) axzp.a.e()).booleanValue() && !aybeVar.Z.a(iB).p()) {
                    aybe.a.r("Dropping incoming MMS: MMS is not supported by the carrier.");
                    return null;
                }
                this.v = fdjxVar;
                this.q = iB;
                this.a = 1;
                objP = aybeVar.p(this);
                if (objP == objD4) {
                    return objD4;
                }
                if (!((Boolean) objP).booleanValue()) {
                    aybe.a.r("Dropping incoming MMS because of an MMS policy");
                    return fcxyVar;
                }
                aymo aymoVar2 = this.b;
                aybe aybeVar2 = this.c;
                bArrA = aymoVar2.A("push_data");
                jE = aymoVar2.e("message_logging_id", 0L);
                fcyh fcyhVarA3 = eicg.a(aybeVar2.J);
                ayal ayalVar = new ayal(fcxyVar, aybeVar2, iB);
                this.v = fdjxVar;
                this.d = bArrA;
                this.q = iB;
                this.r = jE;
                this.a = 2;
                objA = fdil.a(fcyhVarA3, ayalVar, this);
                if (objA == objD4) {
                    return objD4;
                }
                objA.getClass();
                aybe aybeVar3 = this.c;
                axcy axcyVar16 = (axcy) objA;
                long epochMilli = aybeVar3.W.f().toEpochMilli();
                fcyhVarA = eicg.a(aybeVar3.J);
                ayamVar = new ayam(null, aybeVar3, epochMilli);
                this.v = fdjxVar;
                this.d = bArrA;
                this.e = axcyVar16;
                this.q = iB;
                this.r = jE;
                this.a = 3;
                if (fdil.a(fcyhVarA, ayamVar, this) != objD4) {
                    return objD4;
                }
                axcyVar = axcyVar16;
                fdjxVar2 = fdjxVar;
                int i22 = iB;
                byte[] bArr = bArrA;
                aybe aybeVar4 = this.c;
                Optional optionalB = axcyVar.b();
                final ayaf ayafVar = ayaf.a;
                Optional map = optionalB.map(new Function() { // from class: aybb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final /* synthetic */ Object apply(Object obj31) {
                        return ayafVar.invoke(obj31);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                Context context = aybeVar4.d;
                bArr.getClass();
                int iE = axcyVar.e();
                String str36 = (String) map.orElse(null);
                this.v = fdjxVar2;
                this.d = axcyVar;
                this.e = null;
                this.q = i22;
                this.r = jE;
                this.a = 4;
                objQ = aybeVar4.q(context, bArr, iE, str36, this);
                if (objQ != objD4) {
                    return objD4;
                }
                i = i22;
                axcyVar2 = axcyVar;
                fdjxVar3 = fdjxVar2;
                cmnyVar = (cmny) objQ;
                fdciVar = new fdci();
                String strD = cmnyVar == null ? cmnyVar.d() : null;
                long j20 = cmnyVar == null ? cmnyVar.i : -1L;
                fdceVar = new fdce();
                if (cmnyVar != null || strD == null) {
                    aybe.a.n("Skipping processing of incoming PDU");
                    fdciVar2 = fdciVar;
                    fdceVar2 = fdceVar;
                    cmnyVar2 = cmnyVar;
                    i2 = i;
                    aybe aybeVar5 = this.c;
                    fcyhVarA2 = eicg.a(aybeVar5.af);
                    ayajVar = new ayaj(null, aybeVar5);
                    this.v = cmnyVar2;
                    this.d = fdciVar2;
                    this.e = fdceVar2;
                    this.f = null;
                    this.g = null;
                    this.q = i2;
                    this.a = 26;
                    if (fdil.a(fcyhVarA2, ayajVar, this) == objD4) {
                        return objD4;
                    }
                    int i23 = i2;
                    fdce fdceVar27 = fdceVar2;
                    fdciVar31 = fdciVar2;
                    cmny cmnyVar25 = cmnyVar2;
                    if (fdciVar31.a != null) {
                        aybe aybeVar6 = this.c;
                        fcyh fcyhVarA4 = eicg.a(aybeVar6.J);
                        ayak ayakVar = new ayak(null, aybeVar6, fdciVar31, cmnyVar25, i23, fdceVar27);
                        this.v = fdciVar31;
                        this.d = null;
                        this.e = null;
                        this.a = 27;
                        if (fdil.a(fcyhVarA4, ayakVar, this) == objD4) {
                            return objD4;
                        }
                    }
                    cqca.u();
                    return fdciVar31.a;
                }
                if (!((Boolean) avos.a.e()).booleanValue()) {
                    aybe aybeVar7 = this.c;
                    fcyh fcyhVarA5 = eicg.a(aybeVar7.J);
                    ayan ayanVar = new ayan(null, aybeVar7, j20, strD, i);
                    this.v = fdjxVar3;
                    this.d = cmnyVar;
                    this.e = axcyVar2;
                    this.f = fdciVar;
                    this.g = strD;
                    this.h = fdceVar;
                    this.q = i;
                    this.r = jE;
                    this.a = 5;
                    objA2 = fdil.a(fcyhVarA5, ayanVar, this);
                    obj2 = objD4;
                    if (objA2 != obj2) {
                        cmnyVar3 = cmnyVar;
                        fdjxVar4 = fdjxVar3;
                        str = strD;
                        long j21 = jE;
                        fdciVar3 = fdciVar;
                        axcyVar3 = axcyVar2;
                        j = j21;
                        fdceVar3 = fdceVar;
                        i3 = i;
                        cmtzVar = (cmtz) objA2;
                        String str37 = str;
                        fdceVar4 = fdceVar3;
                        axcyVar2 = axcyVar3;
                        fdciVar4 = fdciVar3;
                        str2 = str37;
                        ccziVar = avos.a;
                        if (((Boolean) ccziVar.e()).booleanValue()) {
                        }
                        if (!((Boolean) ccziVar.e()).booleanValue()) {
                        }
                    }
                    return obj2;
                }
                cmnyVar3 = cmnyVar;
                fdjxVar4 = fdjxVar3;
                obj2 = objD4;
                cmtzVar = null;
                fdceVar4 = fdceVar;
                i3 = i;
                fdciVar4 = fdciVar;
                j = jE;
                str2 = strD;
                ccziVar = avos.a;
                if (((Boolean) ccziVar.e()).booleanValue() && cmtzVar == null) {
                    aybe.a.n("Can't receive MMS: thread data is null.");
                    return null;
                }
                if (!((Boolean) ccziVar.e()).booleanValue()) {
                    aybe aybeVar8 = this.c;
                    fcyh fcyhVarA6 = eicg.a(aybeVar8.J);
                    ayao ayaoVar = new ayao(null, aybeVar8, cmtzVar, str2);
                    this.v = fdjxVar4;
                    this.d = cmnyVar3;
                    this.e = axcyVar2;
                    this.f = fdciVar4;
                    this.g = str2;
                    this.h = fdceVar4;
                    this.i = cmtzVar;
                    this.q = i3;
                    this.r = j;
                    this.a = 6;
                    objA3 = fdil.a(fcyhVarA6, ayaoVar, this);
                    if (objA3 != obj2) {
                        cmtz cmtzVar18 = cmtzVar;
                        axcyVar4 = axcyVar2;
                        cmtzVar2 = cmtzVar18;
                        strN = (String) objA3;
                        i4 = i3;
                        cmtzVar3 = cmtzVar2;
                        str3 = str2;
                        fdciVar5 = fdciVar4;
                        cmnyVar4 = cmnyVar3;
                        fdjxVar5 = fdjxVar4;
                        str4 = strN;
                        fdci fdciVar32 = new fdci();
                        if (!((Boolean) avos.a.e()).booleanValue()) {
                        }
                    }
                    return obj2;
                }
                alqm alqmVar = cmnyVar3.r;
                if (alqmVar == null || (strN = alqmVar.n()) == null) {
                    strN = "ʼUNKNOWN_SENDER!ʼ";
                }
                i4 = i3;
                cmtzVar3 = cmtzVar;
                str3 = str2;
                cmnyVar4 = cmnyVar3;
                fdjxVar5 = fdjxVar4;
                axcyVar4 = axcyVar2;
                fdciVar5 = fdciVar4;
                str4 = strN;
                fdci fdciVar322 = new fdci();
                if (!((Boolean) avos.a.e()).booleanValue()) {
                    aybe aybeVar9 = this.c;
                    fcyh fcyhVarA7 = eicg.a(aybeVar9.J);
                    ayap ayapVar = new ayap(null, aybeVar9, cmtzVar3, str3, i4);
                    this.v = fdjxVar5;
                    this.d = cmnyVar4;
                    this.e = axcyVar4;
                    this.f = fdciVar5;
                    this.g = str3;
                    this.h = fdceVar4;
                    this.i = str4;
                    this.j = fdciVar322;
                    this.k = cmtzVar3;
                    this.l = fdciVar322;
                    this.q = i4;
                    this.r = j;
                    this.a = 7;
                    objA4 = fdil.a(fcyhVarA7, ayapVar, this);
                    obj3 = obj2;
                    if (objA4 != obj3) {
                        fdciVar6 = fdciVar5;
                        axcyVar5 = axcyVar4;
                        fdciVar7 = fdciVar322;
                        fdceVar5 = fdceVar4;
                        cmtzVar4 = cmtzVar3;
                        cmnyVar5 = cmnyVar4;
                        fdciVar8 = fdciVar7;
                        alqmVarF = (alqm) objA4;
                        cmtz cmtzVar19 = cmtzVar4;
                        fdciVar9 = fdciVar7;
                        cmtzVar5 = cmtzVar19;
                        fdciVar9.a = alqmVarF;
                        aybe aybeVar10 = this.c;
                        Object obj31 = obj3;
                        fdciVar8.a = ((alrj) aybeVar10.C.b()).g((alqm) fdciVar8.a, new ayab(str4));
                        if (!((Boolean) avos.a.e()).booleanValue()) {
                        }
                    }
                    return obj3;
                }
                alqm alqmVar2 = cmnyVar4.r;
                if ((alqmVar2 != null ? alqmVar2.n() : null) != null) {
                    alrj alrjVar = (alrj) this.c.C.b();
                    alqm alqmVar3 = cmnyVar4.r;
                    alqmVarF = alrjVar.u(alqmVar3 != null ? alqmVar3.n() : null, i4);
                } else {
                    alqmVarF = ((alrj) this.c.C.b()).f();
                }
                fdciVar6 = fdciVar5;
                axcyVar5 = axcyVar4;
                cmtzVar5 = cmtzVar3;
                cmnyVar5 = cmnyVar4;
                fdciVar8 = fdciVar322;
                obj3 = obj2;
                fdceVar5 = fdceVar4;
                fdciVar9 = fdciVar8;
                fdciVar9.a = alqmVarF;
                aybe aybeVar102 = this.c;
                Object obj312 = obj3;
                fdciVar8.a = ((alrj) aybeVar102.C.b()).g((alqm) fdciVar8.a, new ayab(str4));
                if (!((Boolean) avos.a.e()).booleanValue()) {
                    obj3 = obj312;
                    j2 = j;
                    baqvVarA = null;
                    i5 = i4;
                    if (!((Boolean) avos.a.e()).booleanValue() || !((Boolean) avow.g.e()).booleanValue()) {
                        i6 = i5;
                        fdceVar6 = fdceVar5;
                        str5 = str3;
                        cmtzVar6 = cmtzVar5;
                        axzsVar = null;
                        str6 = str4;
                        cmnyVar6 = cmnyVar5;
                        fdciVar10 = fdciVar8;
                        axcyVar6 = axcyVar5;
                        baqvVar = baqvVarA;
                        fdciVar11 = fdciVar6;
                        cczv cczvVar = alvx.a;
                        if (!((Boolean) new alvc().get()).booleanValue()) {
                            cmtzVar8 = cmtzVar6;
                            str7 = str5;
                            int i24 = i6;
                            i7 = i24;
                            brvpVarI = bbbd.i(i24, str6);
                            j2 = j2;
                            Object obj32 = obj3;
                            aybe aybeVar11 = this.c;
                            long j22 = j2;
                            fcyh fcyhVarA8 = eicg.a(aybeVar11.J);
                            ayar ayarVar = new ayar(null, aybeVar11, brvpVarI);
                            this.v = cmnyVar6;
                            this.d = axcyVar6;
                            this.e = fdciVar11;
                            this.f = str7;
                            this.g = fdceVar6;
                            this.h = str6;
                            this.i = fdciVar10;
                            this.j = baqvVar;
                            this.k = axzsVar;
                            this.l = cmtzVar8;
                            this.m = brvpVarI;
                            this.q = i7;
                            fdce fdceVar28 = fdceVar6;
                            axzs axzsVar21 = axzsVar;
                            j5 = j22;
                            this.r = j5;
                            this.a = 11;
                            objA6 = fdil.a(fcyhVarA8, ayarVar, this);
                            obj4 = obj32;
                            if (objA6 != obj4) {
                            }
                            return obj4;
                        }
                        if (!((Boolean) avos.a.e()).booleanValue()) {
                            aybe aybeVar12 = this.c;
                            fcyh fcyhVarA9 = eicg.a(aybeVar12.J);
                            ayaq ayaqVar = new ayaq(null, aybeVar12, cmtzVar6, str5, i6);
                            cmtz cmtzVar20 = cmtzVar6;
                            String str38 = str5;
                            int i25 = i6;
                            this.v = cmnyVar6;
                            this.d = axcyVar6;
                            this.e = fdciVar11;
                            this.f = str38;
                            this.g = fdceVar6;
                            this.h = str6;
                            this.i = fdciVar10;
                            this.j = baqvVar;
                            this.k = axzsVar;
                            this.l = cmtzVar20;
                            this.q = i25;
                            this.r = j2;
                            j4 = j2;
                            this.a = 10;
                            objA5 = fdil.a(fcyhVarA9, ayaqVar, this);
                            obj3 = obj3;
                            if (objA5 != obj3) {
                                fdceVar7 = fdceVar6;
                                i8 = i25;
                                axzsVar2 = axzsVar;
                                cmtzVar9 = cmtzVar20;
                                str8 = str38;
                                i7 = i8;
                                str5 = str8;
                                fdceVar6 = fdceVar7;
                                axzs axzsVar22 = axzsVar2;
                                alqmVarF2 = (alqm) objA5;
                                j2 = j4;
                                cmtzVar6 = cmtzVar9;
                                axzsVar = axzsVar22;
                                if (alqmVarF2 == null) {
                                }
                                brvpVarI = bbbd.g(i7, alqmVarF2);
                                cmtzVar8 = cmtzVar6;
                                str7 = str5;
                                Object obj322 = obj3;
                                aybe aybeVar112 = this.c;
                                long j222 = j2;
                                fcyh fcyhVarA82 = eicg.a(aybeVar112.J);
                                ayar ayarVar2 = new ayar(null, aybeVar112, brvpVarI);
                                this.v = cmnyVar6;
                                this.d = axcyVar6;
                                this.e = fdciVar11;
                                this.f = str7;
                                this.g = fdceVar6;
                                this.h = str6;
                                this.i = fdciVar10;
                                this.j = baqvVar;
                                this.k = axzsVar;
                                this.l = cmtzVar8;
                                this.m = brvpVarI;
                                this.q = i7;
                                fdce fdceVar282 = fdceVar6;
                                axzs axzsVar212 = axzsVar;
                                j5 = j222;
                                this.r = j5;
                                this.a = 11;
                                objA6 = fdil.a(fcyhVarA82, ayarVar2, this);
                                obj4 = obj322;
                                if (objA6 != obj4) {
                                }
                                return obj4;
                            }
                            return obj3;
                        }
                        alqmVarF2 = cmnyVar6.r;
                        i7 = i6;
                        if (alqmVarF2 == null) {
                            alqmVarF2 = ((alrj) this.c.C.b()).f();
                        }
                        brvpVarI = bbbd.g(i7, alqmVarF2);
                        cmtzVar8 = cmtzVar6;
                        str7 = str5;
                        Object obj3222 = obj3;
                        aybe aybeVar1122 = this.c;
                        long j2222 = j2;
                        fcyh fcyhVarA822 = eicg.a(aybeVar1122.J);
                        ayar ayarVar22 = new ayar(null, aybeVar1122, brvpVarI);
                        this.v = cmnyVar6;
                        this.d = axcyVar6;
                        this.e = fdciVar11;
                        this.f = str7;
                        this.g = fdceVar6;
                        this.h = str6;
                        this.i = fdciVar10;
                        this.j = baqvVar;
                        this.k = axzsVar;
                        this.l = cmtzVar8;
                        this.m = brvpVarI;
                        this.q = i7;
                        fdce fdceVar2822 = fdceVar6;
                        axzs axzsVar2122 = axzsVar;
                        j5 = j2222;
                        this.r = j5;
                        this.a = 11;
                        objA6 = fdil.a(fcyhVarA822, ayarVar22, this);
                        obj4 = obj3222;
                        if (objA6 != obj4) {
                            String str39 = str6;
                            baqvVar2 = baqvVar;
                            cmtzVar10 = cmtzVar8;
                            str9 = str39;
                            fdciVar12 = fdciVar10;
                            axzsVar3 = axzsVar2122;
                            obj = objA6;
                            axcyVar7 = axcyVar6;
                            str10 = str7;
                            fdciVar13 = fdciVar11;
                            fdceVar8 = fdceVar2822;
                            obj5 = obj4;
                            zBooleanValue = ((Boolean) obj).booleanValue();
                            if (!((Boolean) avos.a.e()).booleanValue() || !((Boolean) avow.h.e()).booleanValue()) {
                                axcy axcyVar17 = axcyVar7;
                                z = zBooleanValue;
                                cmnyVar7 = cmnyVar6;
                                fdciVar14 = fdciVar13;
                                fdceVar9 = fdceVar8;
                                str11 = str10;
                                fdciVar15 = fdciVar12;
                                str12 = str9;
                                axzsVar4 = axzsVar3;
                                baqvVar3 = baqvVar2;
                                brvpVar = brvpVarI;
                                i9 = i7;
                                cmtzVar11 = cmtzVar10;
                                j6 = j5;
                                axcyVar8 = axcyVar17;
                                axzsVar5 = null;
                                ccziVar2 = avos.a;
                                if (!((Boolean) ccziVar2.e()).booleanValue()) {
                                    cmtzVar11.getClass();
                                    if (cmtzVar11.c().isEmpty()) {
                                        j7 = j6;
                                        aybe.a.r("Received an MMS without recipient list; using 1:1 with sender.");
                                        cmtzVar11.c().add(((alrj) this.c.C.b()).u(str12, i9));
                                    } else {
                                        j7 = j6;
                                    }
                                    if (((Boolean) ccziVar2.e()).booleanValue() || !((Boolean) avow.i.e()).booleanValue()) {
                                        fdci fdciVar33 = fdciVar14;
                                        z2 = z;
                                        i10 = i9;
                                        fdciVar16 = fdciVar15;
                                        str13 = str12;
                                        cmnyVar8 = cmnyVar7;
                                        j8 = j7;
                                        axzsVar6 = axzsVar4;
                                        baqvVar4 = baqvVar3;
                                        brvpVar2 = brvpVar;
                                        cmtzVar12 = cmtzVar11;
                                        fdceVar10 = fdceVar9;
                                        str14 = str11;
                                        fdciVar17 = fdciVar33;
                                        axzsVar7 = axzsVar5;
                                        axzsVar8 = null;
                                        aybe aybeVar13 = this.c;
                                        axzsVar12 = axzsVar8;
                                        zP = aybeVar13.X.p(i10);
                                        axzsVar13 = axzsVar7;
                                        brvpVar4 = brvpVar2;
                                        cmtzVar14 = cmtzVar12;
                                        axzsVar14 = axzsVar6;
                                        fdkf fdkfVarB = fdil.b(aybeVar13.ae, eicg.a(fcyi.a), fdjz.b, new ayag(null, aybeVar13, i10));
                                        if (z2 && zP) {
                                            this.v = cmnyVar8;
                                            this.d = axcyVar8;
                                            this.e = fdciVar17;
                                            this.f = str14;
                                            this.g = fdceVar10;
                                            this.h = str13;
                                            this.i = fdciVar16;
                                            this.j = baqvVar4;
                                            this.k = axzsVar14;
                                            this.l = cmtzVar14;
                                            this.m = brvpVar4;
                                            this.n = fdceVar10;
                                            this.o = axzsVar13;
                                            obj6 = axzsVar12;
                                            this.p = obj6;
                                            this.q = i10;
                                            cmnyVar10 = cmnyVar8;
                                            fdciVar19 = fdciVar16;
                                            this.r = j8;
                                            this.s = false;
                                            z5 = true;
                                            this.t = true;
                                            this.a = 14;
                                            objC = fdkfVarB.c(this);
                                            obj7 = obj5;
                                            if (objC == obj7) {
                                                return obj7;
                                            }
                                            cmtzVar15 = cmtzVar14;
                                            obj8 = axzsVar13;
                                            str16 = str13;
                                            fdceVar12 = fdceVar10;
                                            axzsVar16 = axzsVar14;
                                            brvpVar5 = brvpVar4;
                                            z6 = z2;
                                            if (((Boolean) objC).booleanValue()) {
                                                z4 = z6;
                                                axzsVar15 = axzsVar16;
                                                str13 = str16;
                                                baqv baqvVar13 = baqvVar4;
                                                obj9 = obj8;
                                                baqvVar6 = baqvVar13;
                                                str17 = str13;
                                                j10 = j8;
                                                obj10 = obj6;
                                                cmtzVar16 = cmtzVar15;
                                                z7 = z4;
                                                axzsVar17 = axzsVar15;
                                                fdceVar13 = fdceVar12;
                                                obj11 = obj7;
                                                cmnyVar11 = cmnyVar10;
                                                i12 = i10;
                                                z8 = false;
                                                fdci fdciVar34 = fdciVar17;
                                                boolean z43 = zP;
                                                String str40 = str14;
                                                fdci fdciVar35 = fdciVar19;
                                                fdceVar10.a = z8;
                                                aybe aybeVar14 = this.c;
                                                fcyh fcyhVarA10 = eicg.a(aybeVar14.J);
                                                Object obj33 = obj9;
                                                fdciVar20 = fdciVar34;
                                                ayas ayasVar = new ayas(null, baqvVar6, aybeVar14, brvpVar5, z7, cmtzVar16);
                                                this.v = cmnyVar11;
                                                this.d = axcyVar8;
                                                this.e = fdciVar20;
                                                this.f = str40;
                                                this.g = fdceVar13;
                                                this.h = str17;
                                                this.i = fdciVar35;
                                                this.j = baqvVar6;
                                                this.k = axzsVar17;
                                                this.l = cmtzVar16;
                                                this.m = brvpVar5;
                                                this.n = obj33;
                                                obj12 = obj10;
                                                this.o = obj12;
                                                String str41 = str17;
                                                this.p = null;
                                                int i26 = i12;
                                                this.q = i26;
                                                axzs axzsVar23 = axzsVar17;
                                                long j23 = j10;
                                                this.r = j23;
                                                this.s = z7;
                                                this.t = z43;
                                                this.a = 15;
                                                objA7 = fdil.a(fcyhVarA10, ayasVar, this);
                                                obj13 = obj11;
                                                if (objA7 == obj13) {
                                                }
                                            } else {
                                                baqv baqvVar14 = baqvVar4;
                                                obj9 = obj8;
                                                baqvVar6 = baqvVar14;
                                                axzsVar17 = axzsVar16;
                                                j10 = j8;
                                                obj10 = obj6;
                                                cmtzVar16 = cmtzVar15;
                                                z7 = z6;
                                                fdceVar13 = fdceVar12;
                                                obj11 = obj7;
                                                cmnyVar11 = cmnyVar10;
                                                i12 = i10;
                                                z8 = z5;
                                                str17 = str16;
                                                fdci fdciVar342 = fdciVar17;
                                                boolean z432 = zP;
                                                String str402 = str14;
                                                fdci fdciVar352 = fdciVar19;
                                                fdceVar10.a = z8;
                                                aybe aybeVar142 = this.c;
                                                fcyh fcyhVarA102 = eicg.a(aybeVar142.J);
                                                Object obj332 = obj9;
                                                fdciVar20 = fdciVar342;
                                                ayas ayasVar2 = new ayas(null, baqvVar6, aybeVar142, brvpVar5, z7, cmtzVar16);
                                                this.v = cmnyVar11;
                                                this.d = axcyVar8;
                                                this.e = fdciVar20;
                                                this.f = str402;
                                                this.g = fdceVar13;
                                                this.h = str17;
                                                this.i = fdciVar352;
                                                this.j = baqvVar6;
                                                this.k = axzsVar17;
                                                this.l = cmtzVar16;
                                                this.m = brvpVar5;
                                                this.n = obj332;
                                                obj12 = obj10;
                                                this.o = obj12;
                                                String str412 = str17;
                                                this.p = null;
                                                int i262 = i12;
                                                this.q = i262;
                                                axzs axzsVar232 = axzsVar17;
                                                long j232 = j10;
                                                this.r = j232;
                                                this.s = z7;
                                                this.t = z432;
                                                this.a = 15;
                                                objA7 = fdil.a(fcyhVarA102, ayasVar2, this);
                                                obj13 = obj11;
                                                if (objA7 == obj13) {
                                                }
                                            }
                                        } else {
                                            obj6 = axzsVar12;
                                            obj7 = obj5;
                                            cmnyVar10 = cmnyVar8;
                                            fdciVar19 = fdciVar16;
                                            brvpVar5 = brvpVar4;
                                            axzsVar15 = axzsVar14;
                                            cmtzVar15 = cmtzVar14;
                                            obj8 = axzsVar13;
                                            z4 = z2;
                                            fdceVar12 = fdceVar10;
                                            baqv baqvVar132 = baqvVar4;
                                            obj9 = obj8;
                                            baqvVar6 = baqvVar132;
                                            str17 = str13;
                                            j10 = j8;
                                            obj10 = obj6;
                                            cmtzVar16 = cmtzVar15;
                                            z7 = z4;
                                            axzsVar17 = axzsVar15;
                                            fdceVar13 = fdceVar12;
                                            obj11 = obj7;
                                            cmnyVar11 = cmnyVar10;
                                            i12 = i10;
                                            z8 = false;
                                            fdci fdciVar3422 = fdciVar17;
                                            boolean z4322 = zP;
                                            String str4022 = str14;
                                            fdci fdciVar3522 = fdciVar19;
                                            fdceVar10.a = z8;
                                            aybe aybeVar1422 = this.c;
                                            fcyh fcyhVarA1022 = eicg.a(aybeVar1422.J);
                                            Object obj3322 = obj9;
                                            fdciVar20 = fdciVar3422;
                                            ayas ayasVar22 = new ayas(null, baqvVar6, aybeVar1422, brvpVar5, z7, cmtzVar16);
                                            this.v = cmnyVar11;
                                            this.d = axcyVar8;
                                            this.e = fdciVar20;
                                            this.f = str4022;
                                            this.g = fdceVar13;
                                            this.h = str17;
                                            this.i = fdciVar3522;
                                            this.j = baqvVar6;
                                            this.k = axzsVar17;
                                            this.l = cmtzVar16;
                                            this.m = brvpVar5;
                                            this.n = obj3322;
                                            obj12 = obj10;
                                            this.o = obj12;
                                            String str4122 = str17;
                                            this.p = null;
                                            int i2622 = i12;
                                            this.q = i2622;
                                            axzs axzsVar2322 = axzsVar17;
                                            long j2322 = j10;
                                            this.r = j2322;
                                            this.s = z7;
                                            this.t = z4322;
                                            this.a = 15;
                                            objA7 = fdil.a(fcyhVarA1022, ayasVar22, this);
                                            obj13 = obj11;
                                            if (objA7 == obj13) {
                                                return obj13;
                                            }
                                            cmny cmnyVar26 = cmnyVar11;
                                            z9 = z4322;
                                            cmnyVar12 = cmnyVar26;
                                            obj = objA7;
                                            obj14 = obj13;
                                            str18 = str4022;
                                            str19 = str4122;
                                            fdciVar21 = fdciVar3522;
                                            fdceVar14 = fdceVar13;
                                            obj15 = obj3322;
                                            axzsVar18 = axzsVar2322;
                                            baqvVar7 = baqvVar6;
                                            j11 = j2322;
                                            i13 = i2622;
                                            cmtzVar17 = cmtzVar16;
                                            axzsVar19 = axzsVar18;
                                            bvdk bvdkVar7 = (bvdk) obj;
                                            if (baqvVar7 != null) {
                                                boolean z44 = z9;
                                                aybe aybeVar15 = this.c;
                                                fcyh fcyhVarA11 = eicg.a(aybeVar15.J);
                                                ayat ayatVar = new ayat(null, aybeVar15, cmtzVar17, bvdkVar7, i13);
                                                boolean z45 = z7;
                                                bvdkVar = bvdkVar7;
                                                int i27 = i13;
                                                this.v = cmnyVar12;
                                                this.d = axcyVar8;
                                                this.e = fdciVar20;
                                                this.f = str18;
                                                this.g = fdceVar14;
                                                this.h = str19;
                                                this.i = fdciVar21;
                                                this.j = axzsVar19;
                                                this.k = brvpVar5;
                                                this.l = obj15;
                                                this.m = obj12;
                                                this.n = bvdkVar;
                                                cmnyVar13 = cmnyVar12;
                                                this.o = null;
                                                this.q = i27;
                                                this.r = j11;
                                                this.s = z45;
                                                this.t = z44;
                                                this.a = 16;
                                                String str42 = str19;
                                                objA8 = fdil.a(fcyhVarA11, ayatVar, this);
                                                obj4 = obj14;
                                                if (objA8 != obj4) {
                                                    Object obj34 = obj15;
                                                    i15 = i27;
                                                    z12 = z45;
                                                    fdciVar24 = fdciVar20;
                                                    str20 = str42;
                                                    str21 = str18;
                                                    obj17 = obj34;
                                                    z11 = z44;
                                                    fdci fdciVar36 = fdciVar21;
                                                    baqvVar8 = (baqv) objA8;
                                                    cmnyVar12 = cmnyVar13;
                                                    z10 = z12;
                                                    fdciVar23 = fdciVar36;
                                                    fdci fdciVar37 = fdciVar24;
                                                    obj16 = obj4;
                                                    fdceVar15 = fdceVar14;
                                                    fdciVar22 = fdciVar37;
                                                    long j24 = j11;
                                                    i14 = i15;
                                                    obj15 = obj17;
                                                    str18 = str21;
                                                    j12 = j24;
                                                    akbs akbsVar = (akbs) this.c.ah.b();
                                                    ConversationIdType conversationIdTypeA = baqvVar8.a();
                                                    List listB = fcva.b(fdciVar23.a);
                                                    boolean zB = baqvVar8.b();
                                                    this.v = cmnyVar12;
                                                    this.d = axcyVar8;
                                                    this.e = fdciVar22;
                                                    this.f = str18;
                                                    this.g = fdceVar15;
                                                    this.h = str20;
                                                    this.i = axzsVar19;
                                                    this.j = brvpVar5;
                                                    this.k = obj15;
                                                    this.l = obj12;
                                                    this.m = bvdkVar;
                                                    this.n = baqvVar8;
                                                    cmny cmnyVar27 = cmnyVar12;
                                                    this.o = null;
                                                    this.q = i14;
                                                    fdce fdceVar29 = fdceVar15;
                                                    this.r = j12;
                                                    boolean z46 = z10;
                                                    this.s = z46;
                                                    boolean z47 = z11;
                                                    this.t = z47;
                                                    this.a = 17;
                                                    z13 = z47;
                                                    objD2 = akbsVar.d(conversationIdTypeA, listB, zB, this);
                                                    obj4 = obj16;
                                                    if (objD2 != obj4) {
                                                        obj = objD2;
                                                        obj18 = obj4;
                                                        axcyVar10 = axcyVar8;
                                                        obj19 = obj15;
                                                        brvpVar6 = brvpVar5;
                                                        baqvVar9 = baqvVar8;
                                                        cmnyVar14 = cmnyVar27;
                                                        fdceVar16 = fdceVar29;
                                                        str22 = str18;
                                                        z14 = z46;
                                                        axzsVar20 = axzsVar19;
                                                        obj20 = obj12;
                                                        i16 = i14;
                                                        j13 = j12;
                                                        z15 = z14;
                                                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                                                        ConversationIdType conversationIdTypeA2 = baqvVar9.a();
                                                        if (axzsVar20 == null) {
                                                            baqvVar9.getClass();
                                                            j14 = j13;
                                                            emum emumVar = emum.RECEIVE_MMS_MESSAGE_USE_SENDER_RAW;
                                                            this.v = cmnyVar14;
                                                            this.d = axcyVar10;
                                                            this.e = fdciVar22;
                                                            this.f = str22;
                                                            this.g = fdceVar16;
                                                            this.h = str20;
                                                            this.i = brvpVar6;
                                                            this.j = obj19;
                                                            this.k = obj20;
                                                            this.l = bvdkVar;
                                                            this.m = baqvVar9;
                                                            this.n = conversationIdTypeA2;
                                                            this.q = i16;
                                                            Object obj35 = obj19;
                                                            brvp brvpVar15 = brvpVar6;
                                                            this.r = j14;
                                                            this.s = z15;
                                                            z17 = z13;
                                                            this.t = z17;
                                                            this.u = zBooleanValue2;
                                                            this.a = 18;
                                                            objA9 = axzsVar20.a(baqvVar9, emumVar, this);
                                                            obj22 = obj18;
                                                            if (objA9 == obj22) {
                                                                return obj22;
                                                            }
                                                            z16 = zBooleanValue2;
                                                            fdceVar18 = fdceVar16;
                                                            obj23 = obj35;
                                                            conversationIdType2 = conversationIdTypeA2;
                                                            str24 = str20;
                                                            brvpVar8 = brvpVar15;
                                                            z13 = z17;
                                                            obj21 = obj23;
                                                            brvpVar7 = brvpVar8;
                                                            fdceVar17 = fdceVar18;
                                                            obj18 = obj22;
                                                            bvdkVar2 = bvdkVar;
                                                            str23 = str24;
                                                            conversationIdType = conversationIdType2;
                                                            String str43 = str22;
                                                            obj24 = obj20;
                                                            baqvVar10 = baqvVar9;
                                                            boolean z48 = z15;
                                                            int i28 = i16;
                                                            j15 = j14;
                                                            if (obj21 != null) {
                                                                baqvVar10.getClass();
                                                                z18 = z48;
                                                                emum emumVar2 = emum.RECEIVE_MMS_MESSAGE_USE_SENDER_NORMALIZED;
                                                                this.v = cmnyVar14;
                                                                this.d = axcyVar10;
                                                                this.e = fdciVar22;
                                                                this.f = str43;
                                                                this.g = fdceVar17;
                                                                this.h = str23;
                                                                this.i = brvpVar7;
                                                                this.j = obj24;
                                                                this.k = bvdkVar2;
                                                                this.l = baqvVar10;
                                                                this.m = conversationIdType;
                                                                brvpVar9 = brvpVar7;
                                                                this.n = null;
                                                                this.q = i28;
                                                                this.r = j15;
                                                                this.s = z18;
                                                                this.t = z13;
                                                                this.u = z16;
                                                                this.a = 19;
                                                                objA10 = ((axzs) obj21).a(baqvVar10, emumVar2, this);
                                                                objD4 = obj18;
                                                                if (objA10 == objD4) {
                                                                    return objD4;
                                                                }
                                                                bvdk bvdkVar8 = bvdkVar2;
                                                                str27 = str23;
                                                                i17 = i28;
                                                                bvdkVar3 = bvdkVar8;
                                                                str28 = str43;
                                                                fdceVar20 = fdceVar17;
                                                                z21 = z13;
                                                                String str44 = str28;
                                                                obj18 = objD4;
                                                                str25 = str44;
                                                                cmnyVar15 = cmnyVar14;
                                                                z20 = z16;
                                                                z19 = z21;
                                                                fdciVar25 = fdciVar22;
                                                                obj25 = obj24;
                                                                fdceVar19 = fdceVar20;
                                                                str26 = str27;
                                                                z22 = z18;
                                                                brvpVar10 = brvpVar9;
                                                                if (obj25 != null) {
                                                                    baqvVar10.getClass();
                                                                    boolean z49 = z19;
                                                                    emum emumVar3 = emum.RECEIVE_MMS_MESSAGE_USE_THREAD_DATA_RECIPIENTS;
                                                                    this.v = cmnyVar15;
                                                                    this.d = axcyVar10;
                                                                    this.e = fdciVar25;
                                                                    this.f = str25;
                                                                    this.g = fdceVar19;
                                                                    this.h = str26;
                                                                    this.i = brvpVar10;
                                                                    this.j = bvdkVar3;
                                                                    this.k = baqvVar10;
                                                                    this.l = conversationIdType;
                                                                    cmnyVar16 = cmnyVar15;
                                                                    this.m = null;
                                                                    this.n = null;
                                                                    this.q = i17;
                                                                    this.r = j15;
                                                                    this.s = z22;
                                                                    this.t = z49;
                                                                    this.u = z20;
                                                                    this.a = 20;
                                                                    objA11 = ((axzs) obj25).a(baqvVar10, emumVar3, this);
                                                                    obj26 = obj18;
                                                                    if (objA11 != obj26) {
                                                                        fdciVar26 = fdciVar25;
                                                                        z24 = z20;
                                                                        z26 = z49;
                                                                        z23 = z22;
                                                                        z25 = z26;
                                                                        fdciVar25 = fdciVar26;
                                                                        obj18 = obj26;
                                                                        axcyVar11 = axcyVar10;
                                                                        fdceVar21 = fdceVar19;
                                                                        brvpVar11 = brvpVar10;
                                                                        bvdkVar4 = bvdkVar3;
                                                                        i18 = i17;
                                                                        str29 = str25;
                                                                        str30 = str26;
                                                                        cmnyVar17 = cmnyVar16;
                                                                        aybe aybeVar16 = this.c;
                                                                        z27 = z25;
                                                                        ((bwwe) aybeVar16.V.b()).f(conversationIdType);
                                                                        zG = ((bwwe) aybeVar16.V.b()).g(conversationIdType);
                                                                        cmnyVar17.l = false;
                                                                        if (!zG || z23) {
                                                                            obj27 = obj18;
                                                                            brvpVar12 = brvpVar11;
                                                                            axcyVar12 = axcyVar11;
                                                                            str31 = str30;
                                                                            cmnyVar18 = cmnyVar17;
                                                                            z28 = z27;
                                                                            bvdkVar5 = bvdkVar4;
                                                                            z29 = z24;
                                                                            baqvVar11 = baqvVar10;
                                                                            cmnyVar19 = cmnyVar18;
                                                                            conversationIdType3 = conversationIdType;
                                                                            i19 = i18;
                                                                            j16 = j15;
                                                                            str32 = str29;
                                                                            z30 = z23;
                                                                            z34 = z30;
                                                                            z35 = zG;
                                                                            z36 = true;
                                                                            z37 = z28;
                                                                            brvpVar13 = brvpVar12;
                                                                            obj28 = obj27;
                                                                            axcyVar14 = axcyVar12;
                                                                            cmnyVar20 = cmnyVar19;
                                                                            z24 = z29;
                                                                            fdceVar23 = fdceVar21;
                                                                            String str45 = str31;
                                                                            cmnyVar18.m = z36;
                                                                            aybe.a.q("New MMS is not read because conversation 2 is enabled");
                                                                            if (!z35) {
                                                                                aybe.a.q("New MMS is notified because messageInObservable");
                                                                            } else if (z34) {
                                                                                aybe.a.q("New MMS is notified because blocked");
                                                                            }
                                                                            aybe aybeVar17 = this.c;
                                                                            fcyh fcyhVarA12 = eicg.a(aybeVar17.J);
                                                                            ayai ayaiVar = new ayai(null, aybeVar17, conversationIdType3);
                                                                            this.v = cmnyVar20;
                                                                            this.d = axcyVar14;
                                                                            this.e = fdciVar25;
                                                                            this.f = str32;
                                                                            this.g = fdceVar23;
                                                                            this.h = str45;
                                                                            this.i = brvpVar13;
                                                                            this.j = bvdkVar5;
                                                                            this.k = baqvVar11;
                                                                            this.l = conversationIdType3;
                                                                            this.m = null;
                                                                            this.n = null;
                                                                            this.q = i19;
                                                                            j18 = j16;
                                                                            this.r = j18;
                                                                            z38 = z37;
                                                                            this.s = z38;
                                                                            cmny cmnyVar28 = cmnyVar20;
                                                                            this.t = z24;
                                                                            this.a = 22;
                                                                            objA13 = fdil.a(fcyhVarA12, ayaiVar, this);
                                                                            obj29 = obj28;
                                                                            if (objA13 != obj29) {
                                                                                return obj29;
                                                                            }
                                                                            obj = objA13;
                                                                            fdceVar24 = fdceVar23;
                                                                            obj30 = obj29;
                                                                            str33 = str45;
                                                                            str34 = str32;
                                                                            axcyVar15 = axcyVar14;
                                                                            i20 = i19;
                                                                            bvdkVar6 = bvdkVar5;
                                                                            fdciVar27 = fdciVar25;
                                                                            cmnyVar21 = cmnyVar28;
                                                                            z39 = z24;
                                                                            crbi crbiVar = (crbi) this.c.Y.b();
                                                                            this.v = cmnyVar21;
                                                                            this.d = axcyVar15;
                                                                            this.e = fdciVar27;
                                                                            this.f = str34;
                                                                            this.g = fdceVar24;
                                                                            this.h = str33;
                                                                            this.i = brvpVar13;
                                                                            this.j = bvdkVar6;
                                                                            this.k = baqvVar11;
                                                                            this.l = conversationIdType3;
                                                                            this.q = i20;
                                                                            this.r = j18;
                                                                            this.s = z38;
                                                                            fdce fdceVar30 = fdceVar24;
                                                                            this.t = z39;
                                                                            this.a = 23;
                                                                            objL = crbiVar.l((MessageCoreData) obj, this);
                                                                            obj26 = obj30;
                                                                            if (objL != obj26) {
                                                                                cmnyVar22 = cmnyVar21;
                                                                                str35 = str33;
                                                                                brvpVar14 = brvpVar13;
                                                                                z40 = z38;
                                                                                j19 = j18;
                                                                                conversationIdType4 = conversationIdType3;
                                                                                baqvVar12 = baqvVar11;
                                                                                fdciVar28 = fdciVar27;
                                                                                fdceVar25 = fdceVar30;
                                                                                axcy axcyVar18 = axcyVar15;
                                                                                bvdk bvdkVar9 = bvdkVar6;
                                                                                String str46 = str34;
                                                                                boolean z50 = z39;
                                                                                aybe aybeVar18 = this.c;
                                                                                fdceVar26 = fdceVar25;
                                                                                z41 = z40;
                                                                                cmnyVar23 = cmnyVar22;
                                                                                conversationIdType5 = conversationIdType4;
                                                                                eiju eijuVarA = aybeVar18.ai.a("ReceiveMmsMessageAction#executeAction", new ayad(aybeVar18, brvpVar14, fdceVar25, z40, cmnyVar22, conversationIdType4, axcyVar18, j19, str35, baqvVar12, z50, bvdkVar9, str46));
                                                                                eijuVarA.getClass();
                                                                                this.v = cmnyVar23;
                                                                                this.d = fdciVar28;
                                                                                this.e = fdceVar26;
                                                                                this.f = fdciVar28;
                                                                                this.g = conversationIdType5;
                                                                                this.h = null;
                                                                                this.i = null;
                                                                                this.j = null;
                                                                                this.k = null;
                                                                                this.l = null;
                                                                                this.q = i20;
                                                                                this.s = z41;
                                                                                this.a = 24;
                                                                                objD3 = auvw.d(eijuVarA, this);
                                                                                if (objD3 != obj26) {
                                                                                    i21 = i20;
                                                                                    fdciVar29 = fdciVar28;
                                                                                    fdciVar28.a = objD3;
                                                                                    if (!fdceVar26.a) {
                                                                                        ((eksl) aybe.U.h()).q("Creating notification from ReceiveMmsMessageAsyncAction");
                                                                                        aybe aybeVar19 = this.c;
                                                                                        ((cgpi) aybeVar19.ad.b()).b(conversationIdType5, Duration.ofMillis(((MessageCoreData) fdciVar29.a).o()), false);
                                                                                        eiju eijuVarA2 = aybeVar19.aa.a();
                                                                                        this.v = cmnyVar23;
                                                                                        this.d = fdciVar29;
                                                                                        this.e = fdceVar26;
                                                                                        this.f = null;
                                                                                        this.g = null;
                                                                                        this.q = i21;
                                                                                        this.s = z41;
                                                                                        this.a = 25;
                                                                                        if (auvw.d(eijuVarA2, this) != obj26) {
                                                                                            fdciVar30 = fdciVar29;
                                                                                            z42 = z41;
                                                                                            cmnyVar24 = cmnyVar23;
                                                                                            if (z42) {
                                                                                                String str47 = cmnyVar24.o;
                                                                                                if (str47 != null) {
                                                                                                    this.b.v("transaction_id", str47);
                                                                                                }
                                                                                                String str48 = cmnyVar24.n;
                                                                                                if (str48 != null) {
                                                                                                    this.b.v("content_location", str48);
                                                                                                }
                                                                                                this.c.c.v();
                                                                                            }
                                                                                            cmnyVar23 = cmnyVar24;
                                                                                            fdciVar29 = fdciVar30;
                                                                                        }
                                                                                    }
                                                                                    cqbd cqbdVarC = aybe.a.c();
                                                                                    cqbdVarC.I("Received MMS message.");
                                                                                    cqbdVarC.d(((MessageCoreData) fdciVar29.a).C());
                                                                                    cqbdVarC.w(((MessageCoreData) fdciVar29.a).t());
                                                                                    cqbdVarC.u(',');
                                                                                    cqbdVarC.c(((MessageCoreData) fdciVar29.a).A());
                                                                                    cqbdVarC.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, ((MessageCoreData) fdciVar29.a).u());
                                                                                    cqbdVarC.r();
                                                                                    i2 = i21;
                                                                                    objD4 = obj26;
                                                                                    fdciVar2 = fdciVar29;
                                                                                    cmnyVar2 = cmnyVar23;
                                                                                    fdceVar2 = fdceVar26;
                                                                                    aybe aybeVar52 = this.c;
                                                                                    fcyhVarA2 = eicg.a(aybeVar52.af);
                                                                                    ayajVar = new ayaj(null, aybeVar52);
                                                                                    this.v = cmnyVar2;
                                                                                    this.d = fdciVar2;
                                                                                    this.e = fdceVar2;
                                                                                    this.f = null;
                                                                                    this.g = null;
                                                                                    this.q = i2;
                                                                                    this.a = 26;
                                                                                    if (fdil.a(fcyhVarA2, ayajVar, this) == objD4) {
                                                                                    }
                                                                                    int i232 = i2;
                                                                                    fdce fdceVar272 = fdceVar2;
                                                                                    fdciVar31 = fdciVar2;
                                                                                    cmny cmnyVar252 = cmnyVar2;
                                                                                    if (fdciVar31.a != null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            fcyh fcyhVarA13 = eicg.a(aybeVar16.J);
                                                                            ayah ayahVar = new ayah(null, aybeVar16, conversationIdType);
                                                                            this.v = cmnyVar17;
                                                                            this.d = axcyVar11;
                                                                            this.e = fdciVar25;
                                                                            this.f = str29;
                                                                            this.g = fdceVar21;
                                                                            this.h = str30;
                                                                            this.i = brvpVar11;
                                                                            this.j = cmnyVar17;
                                                                            this.k = bvdkVar4;
                                                                            this.l = baqvVar10;
                                                                            this.m = conversationIdType;
                                                                            this.n = null;
                                                                            this.q = i18;
                                                                            j17 = j15;
                                                                            this.r = j17;
                                                                            this.s = false;
                                                                            z31 = z27;
                                                                            this.t = z31;
                                                                            this.u = z24;
                                                                            this.a = 21;
                                                                            objA12 = fdil.a(fcyhVarA13, ayahVar, this);
                                                                            obj27 = obj18;
                                                                            if (objA12 == obj27) {
                                                                                return obj27;
                                                                            }
                                                                            str31 = str30;
                                                                            z32 = zG;
                                                                            axcyVar13 = axcyVar11;
                                                                            fdceVar22 = fdceVar21;
                                                                            brvpVar12 = brvpVar11;
                                                                            z33 = z23;
                                                                            cmnyVar18 = cmnyVar17;
                                                                            if (((Boolean) objA12).booleanValue() && z24) {
                                                                                z34 = z33;
                                                                                z35 = z32;
                                                                                cmnyVar20 = cmnyVar17;
                                                                                brvpVar13 = brvpVar12;
                                                                                obj28 = obj27;
                                                                                bvdkVar5 = bvdkVar4;
                                                                                axcyVar14 = axcyVar13;
                                                                                z37 = z31;
                                                                                baqvVar11 = baqvVar10;
                                                                                fdceVar23 = fdceVar22;
                                                                                conversationIdType3 = conversationIdType;
                                                                                i19 = i18;
                                                                                j16 = j17;
                                                                                str32 = str29;
                                                                                z36 = false;
                                                                                String str452 = str31;
                                                                                cmnyVar18.m = z36;
                                                                                aybe.a.q("New MMS is not read because conversation 2 is enabled");
                                                                                if (!z35) {
                                                                                }
                                                                                aybe aybeVar172 = this.c;
                                                                                fcyh fcyhVarA122 = eicg.a(aybeVar172.J);
                                                                                ayai ayaiVar2 = new ayai(null, aybeVar172, conversationIdType3);
                                                                                this.v = cmnyVar20;
                                                                                this.d = axcyVar14;
                                                                                this.e = fdciVar25;
                                                                                this.f = str32;
                                                                                this.g = fdceVar23;
                                                                                this.h = str452;
                                                                                this.i = brvpVar13;
                                                                                this.j = bvdkVar5;
                                                                                this.k = baqvVar11;
                                                                                this.l = conversationIdType3;
                                                                                this.m = null;
                                                                                this.n = null;
                                                                                this.q = i19;
                                                                                j18 = j16;
                                                                                this.r = j18;
                                                                                z38 = z37;
                                                                                this.s = z38;
                                                                                cmny cmnyVar282 = cmnyVar20;
                                                                                this.t = z24;
                                                                                this.a = 22;
                                                                                objA13 = fdil.a(fcyhVarA122, ayaiVar2, this);
                                                                                obj29 = obj28;
                                                                                if (objA13 != obj29) {
                                                                                }
                                                                            } else {
                                                                                axcyVar12 = axcyVar13;
                                                                                zG = z32;
                                                                                z28 = z31;
                                                                                z29 = z24;
                                                                                cmnyVar19 = cmnyVar17;
                                                                                bvdkVar5 = bvdkVar4;
                                                                                baqvVar11 = baqvVar10;
                                                                                conversationIdType3 = conversationIdType;
                                                                                i19 = i18;
                                                                                j16 = j17;
                                                                                str32 = str29;
                                                                                z30 = z33;
                                                                                fdceVar21 = fdceVar22;
                                                                                z34 = z30;
                                                                                z35 = zG;
                                                                                z36 = true;
                                                                                z37 = z28;
                                                                                brvpVar13 = brvpVar12;
                                                                                obj28 = obj27;
                                                                                axcyVar14 = axcyVar12;
                                                                                cmnyVar20 = cmnyVar19;
                                                                                z24 = z29;
                                                                                fdceVar23 = fdceVar21;
                                                                                String str4522 = str31;
                                                                                cmnyVar18.m = z36;
                                                                                aybe.a.q("New MMS is not read because conversation 2 is enabled");
                                                                                if (!z35) {
                                                                                }
                                                                                aybe aybeVar1722 = this.c;
                                                                                fcyh fcyhVarA1222 = eicg.a(aybeVar1722.J);
                                                                                ayai ayaiVar22 = new ayai(null, aybeVar1722, conversationIdType3);
                                                                                this.v = cmnyVar20;
                                                                                this.d = axcyVar14;
                                                                                this.e = fdciVar25;
                                                                                this.f = str32;
                                                                                this.g = fdceVar23;
                                                                                this.h = str4522;
                                                                                this.i = brvpVar13;
                                                                                this.j = bvdkVar5;
                                                                                this.k = baqvVar11;
                                                                                this.l = conversationIdType3;
                                                                                this.m = null;
                                                                                this.n = null;
                                                                                this.q = i19;
                                                                                j18 = j16;
                                                                                this.r = j18;
                                                                                z38 = z37;
                                                                                this.s = z38;
                                                                                cmny cmnyVar2822 = cmnyVar20;
                                                                                this.t = z24;
                                                                                this.a = 22;
                                                                                objA13 = fdil.a(fcyhVarA1222, ayaiVar22, this);
                                                                                obj29 = obj28;
                                                                                if (objA13 != obj29) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    return obj26;
                                                                }
                                                                cmnyVar16 = cmnyVar15;
                                                                z23 = z22;
                                                                z24 = z20;
                                                                z25 = z19;
                                                                axcyVar11 = axcyVar10;
                                                                fdceVar21 = fdceVar19;
                                                                brvpVar11 = brvpVar10;
                                                                bvdkVar4 = bvdkVar3;
                                                                i18 = i17;
                                                                str29 = str25;
                                                                str30 = str26;
                                                                cmnyVar17 = cmnyVar16;
                                                                aybe aybeVar162 = this.c;
                                                                z27 = z25;
                                                                ((bwwe) aybeVar162.V.b()).f(conversationIdType);
                                                                zG = ((bwwe) aybeVar162.V.b()).g(conversationIdType);
                                                                cmnyVar17.l = false;
                                                                if (zG) {
                                                                }
                                                                obj27 = obj18;
                                                                brvpVar12 = brvpVar11;
                                                                axcyVar12 = axcyVar11;
                                                                str31 = str30;
                                                                cmnyVar18 = cmnyVar17;
                                                                z28 = z27;
                                                                bvdkVar5 = bvdkVar4;
                                                                z29 = z24;
                                                                baqvVar11 = baqvVar10;
                                                                cmnyVar19 = cmnyVar18;
                                                                conversationIdType3 = conversationIdType;
                                                                i19 = i18;
                                                                j16 = j15;
                                                                str32 = str29;
                                                                z30 = z23;
                                                                z34 = z30;
                                                                z35 = zG;
                                                                z36 = true;
                                                                z37 = z28;
                                                                brvpVar13 = brvpVar12;
                                                                obj28 = obj27;
                                                                axcyVar14 = axcyVar12;
                                                                cmnyVar20 = cmnyVar19;
                                                                z24 = z29;
                                                                fdceVar23 = fdceVar21;
                                                                String str45222 = str31;
                                                                cmnyVar18.m = z36;
                                                                aybe.a.q("New MMS is not read because conversation 2 is enabled");
                                                                if (!z35) {
                                                                }
                                                                aybe aybeVar17222 = this.c;
                                                                fcyh fcyhVarA12222 = eicg.a(aybeVar17222.J);
                                                                ayai ayaiVar222 = new ayai(null, aybeVar17222, conversationIdType3);
                                                                this.v = cmnyVar20;
                                                                this.d = axcyVar14;
                                                                this.e = fdciVar25;
                                                                this.f = str32;
                                                                this.g = fdceVar23;
                                                                this.h = str45222;
                                                                this.i = brvpVar13;
                                                                this.j = bvdkVar5;
                                                                this.k = baqvVar11;
                                                                this.l = conversationIdType3;
                                                                this.m = null;
                                                                this.n = null;
                                                                this.q = i19;
                                                                j18 = j16;
                                                                this.r = j18;
                                                                z38 = z37;
                                                                this.s = z38;
                                                                cmny cmnyVar28222 = cmnyVar20;
                                                                this.t = z24;
                                                                this.a = 22;
                                                                objA13 = fdil.a(fcyhVarA12222, ayaiVar222, this);
                                                                obj29 = obj28;
                                                                if (objA13 != obj29) {
                                                                }
                                                            } else {
                                                                brvpVar9 = brvpVar7;
                                                                z18 = z48;
                                                                cmnyVar15 = cmnyVar14;
                                                                str25 = str43;
                                                                z19 = z13;
                                                                z20 = z16;
                                                                obj25 = obj24;
                                                                fdceVar19 = fdceVar17;
                                                                fdciVar25 = fdciVar22;
                                                                str26 = str23;
                                                                i17 = i28;
                                                                bvdkVar3 = bvdkVar2;
                                                                z22 = z18;
                                                                brvpVar10 = brvpVar9;
                                                                if (obj25 != null) {
                                                                }
                                                            }
                                                        } else {
                                                            brvp brvpVar16 = brvpVar6;
                                                            j14 = j13;
                                                            z16 = zBooleanValue2;
                                                            fdceVar17 = fdceVar16;
                                                            obj21 = obj19;
                                                            str23 = str20;
                                                            brvpVar7 = brvpVar16;
                                                            bvdkVar2 = bvdkVar;
                                                            conversationIdType = conversationIdTypeA2;
                                                            String str432 = str22;
                                                            obj24 = obj20;
                                                            baqvVar10 = baqvVar9;
                                                            boolean z482 = z15;
                                                            int i282 = i16;
                                                            j15 = j14;
                                                            if (obj21 != null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                String str49 = str19;
                                                boolean z51 = z9;
                                                boolean z52 = z7;
                                                bvdkVar = bvdkVar7;
                                                fdceVar15 = fdceVar14;
                                                fdciVar22 = fdciVar20;
                                                z10 = z52;
                                                str20 = str49;
                                                obj16 = obj14;
                                                j12 = j11;
                                                i14 = i13;
                                                fdciVar23 = fdciVar21;
                                                baqvVar8 = baqvVar7;
                                                z11 = z51;
                                                akbs akbsVar2 = (akbs) this.c.ah.b();
                                                ConversationIdType conversationIdTypeA3 = baqvVar8.a();
                                                List listB2 = fcva.b(fdciVar23.a);
                                                boolean zB2 = baqvVar8.b();
                                                this.v = cmnyVar12;
                                                this.d = axcyVar8;
                                                this.e = fdciVar22;
                                                this.f = str18;
                                                this.g = fdceVar15;
                                                this.h = str20;
                                                this.i = axzsVar19;
                                                this.j = brvpVar5;
                                                this.k = obj15;
                                                this.l = obj12;
                                                this.m = bvdkVar;
                                                this.n = baqvVar8;
                                                cmny cmnyVar272 = cmnyVar12;
                                                this.o = null;
                                                this.q = i14;
                                                fdce fdceVar292 = fdceVar15;
                                                this.r = j12;
                                                boolean z462 = z10;
                                                this.s = z462;
                                                boolean z472 = z11;
                                                this.t = z472;
                                                this.a = 17;
                                                z13 = z472;
                                                objD2 = akbsVar2.d(conversationIdTypeA3, listB2, zB2, this);
                                                obj4 = obj16;
                                                if (objD2 != obj4) {
                                                }
                                            }
                                        }
                                    } else {
                                        aybe aybeVar20 = this.c;
                                        cmtzVar11.getClass();
                                        List listC = cmtzVar11.c();
                                        this.v = cmnyVar7;
                                        this.d = axcyVar8;
                                        this.e = fdciVar14;
                                        this.f = str11;
                                        this.g = fdceVar9;
                                        this.h = str12;
                                        this.i = fdciVar15;
                                        this.j = baqvVar3;
                                        this.k = axzsVar4;
                                        this.l = cmtzVar11;
                                        this.m = brvpVar;
                                        this.n = axzsVar5;
                                        this.q = i9;
                                        cmnyVar9 = cmnyVar7;
                                        fdci fdciVar38 = fdciVar14;
                                        this.r = j7;
                                        z3 = z;
                                        this.s = z3;
                                        this.a = 13;
                                        objO = aybeVar20.o(listC, this);
                                        objD4 = obj5;
                                        if (objO == objD4) {
                                            return objD4;
                                        }
                                        int i29 = i9;
                                        axzsVar9 = axzsVar5;
                                        i11 = i29;
                                        brvpVar3 = brvpVar;
                                        cmtzVar13 = cmtzVar11;
                                        axzsVar10 = axzsVar4;
                                        baqvVar5 = baqvVar3;
                                        fdciVar18 = fdciVar15;
                                        str15 = str12;
                                        fdceVar11 = fdceVar9;
                                        str14 = str11;
                                        fdciVar17 = fdciVar38;
                                        z2 = z3;
                                        obj5 = objD4;
                                        str13 = str15;
                                        cmnyVar8 = cmnyVar9;
                                        j8 = j7;
                                        axzsVar6 = axzsVar10;
                                        fdceVar10 = fdceVar11;
                                        baqvVar4 = baqvVar5;
                                        brvpVar2 = brvpVar3;
                                        i10 = i11;
                                        axzsVar8 = (axzs) objO;
                                        fdciVar16 = fdciVar18;
                                        cmtzVar12 = cmtzVar13;
                                        axzsVar7 = axzsVar9;
                                        aybe aybeVar132 = this.c;
                                        axzsVar12 = axzsVar8;
                                        zP = aybeVar132.X.p(i10);
                                        axzsVar13 = axzsVar7;
                                        brvpVar4 = brvpVar2;
                                        cmtzVar14 = cmtzVar12;
                                        axzsVar14 = axzsVar6;
                                        fdkf fdkfVarB2 = fdil.b(aybeVar132.ae, eicg.a(fcyi.a), fdjz.b, new ayag(null, aybeVar132, i10));
                                        if (z2) {
                                        }
                                        obj6 = axzsVar12;
                                        obj7 = obj5;
                                        cmnyVar10 = cmnyVar8;
                                        fdciVar19 = fdciVar16;
                                        brvpVar5 = brvpVar4;
                                        axzsVar15 = axzsVar14;
                                        cmtzVar15 = cmtzVar14;
                                        obj8 = axzsVar13;
                                        z4 = z2;
                                        fdceVar12 = fdceVar10;
                                        baqv baqvVar1322 = baqvVar4;
                                        obj9 = obj8;
                                        baqvVar6 = baqvVar1322;
                                        str17 = str13;
                                        j10 = j8;
                                        obj10 = obj6;
                                        cmtzVar16 = cmtzVar15;
                                        z7 = z4;
                                        axzsVar17 = axzsVar15;
                                        fdceVar13 = fdceVar12;
                                        obj11 = obj7;
                                        cmnyVar11 = cmnyVar10;
                                        i12 = i10;
                                        z8 = false;
                                        fdci fdciVar34222 = fdciVar17;
                                        boolean z43222 = zP;
                                        String str40222 = str14;
                                        fdci fdciVar35222 = fdciVar19;
                                        fdceVar10.a = z8;
                                        aybe aybeVar14222 = this.c;
                                        fcyh fcyhVarA10222 = eicg.a(aybeVar14222.J);
                                        Object obj33222 = obj9;
                                        fdciVar20 = fdciVar34222;
                                        ayas ayasVar222 = new ayas(null, baqvVar6, aybeVar14222, brvpVar5, z7, cmtzVar16);
                                        this.v = cmnyVar11;
                                        this.d = axcyVar8;
                                        this.e = fdciVar20;
                                        this.f = str40222;
                                        this.g = fdceVar13;
                                        this.h = str17;
                                        this.i = fdciVar35222;
                                        this.j = baqvVar6;
                                        this.k = axzsVar17;
                                        this.l = cmtzVar16;
                                        this.m = brvpVar5;
                                        this.n = obj33222;
                                        obj12 = obj10;
                                        this.o = obj12;
                                        String str41222 = str17;
                                        this.p = null;
                                        int i26222 = i12;
                                        this.q = i26222;
                                        axzs axzsVar23222 = axzsVar17;
                                        long j23222 = j10;
                                        this.r = j23222;
                                        this.s = z7;
                                        this.t = z43222;
                                        this.a = 15;
                                        objA7 = fdil.a(fcyhVarA10222, ayasVar222, this);
                                        obj13 = obj11;
                                        if (objA7 == obj13) {
                                        }
                                    }
                                }
                                cqca.u();
                                return fdciVar31.a;
                            }
                            alqm alqmVar4 = cmnyVar6.r;
                            if (alqmVar4 == null) {
                                axcyVar9 = axcyVar7;
                                obj4 = obj5;
                                z = zBooleanValue;
                                axcy axcyVar19 = axcyVar9;
                                aybe aybeVar21 = this.c;
                                long j25 = j5;
                                Optional optionalEmpty = Optional.empty();
                                brvp brvpVar17 = brvpVarI;
                                ekgb ekgbVarQ = ekgb.q();
                                ekgbVarQ.getClass();
                                axzsVar5 = new axzs(aybeVar21, optionalEmpty, ekgbVarQ);
                                i9 = i7;
                                cmnyVar7 = cmnyVar6;
                                axcyVar8 = axcyVar19;
                                fdceVar9 = fdceVar8;
                                fdciVar15 = fdciVar12;
                                axzsVar4 = axzsVar3;
                                brvpVar = brvpVar17;
                                j9 = j25;
                                obj5 = obj4;
                                fdciVar14 = fdciVar13;
                                str11 = str10;
                                str12 = str9;
                                baqvVar3 = baqvVar2;
                                cmtzVar11 = cmtzVar10;
                                j6 = j9;
                                ccziVar2 = avos.a;
                                if (!((Boolean) ccziVar2.e()).booleanValue()) {
                                }
                                cqca.u();
                                return fdciVar31.a;
                            }
                            aybe aybeVar22 = this.c;
                            this.v = cmnyVar6;
                            this.d = axcyVar7;
                            this.e = fdciVar13;
                            this.f = str10;
                            this.g = fdceVar8;
                            this.h = str9;
                            this.i = fdciVar12;
                            this.j = baqvVar2;
                            this.k = axzsVar3;
                            this.l = cmtzVar10;
                            this.m = brvpVarI;
                            this.q = i7;
                            this.r = j5;
                            axcyVar9 = axcyVar7;
                            this.s = zBooleanValue;
                            this.a = 12;
                            objN2 = aybeVar22.n(alqmVar4, this);
                            obj4 = obj5;
                            if (objN2 != obj4) {
                                z = zBooleanValue;
                                axzsVar11 = (axzs) objN2;
                                if (axzsVar11 != null) {
                                    axcy axcyVar192 = axcyVar9;
                                    aybe aybeVar212 = this.c;
                                    long j252 = j5;
                                    Optional optionalEmpty2 = Optional.empty();
                                    brvp brvpVar172 = brvpVarI;
                                    ekgb ekgbVarQ2 = ekgb.q();
                                    ekgbVarQ2.getClass();
                                    axzsVar5 = new axzs(aybeVar212, optionalEmpty2, ekgbVarQ2);
                                    i9 = i7;
                                    cmnyVar7 = cmnyVar6;
                                    axcyVar8 = axcyVar192;
                                    fdceVar9 = fdceVar8;
                                    fdciVar15 = fdciVar12;
                                    axzsVar4 = axzsVar3;
                                    brvpVar = brvpVar172;
                                    j9 = j252;
                                    obj5 = obj4;
                                    fdciVar14 = fdciVar13;
                                    str11 = str10;
                                    str12 = str9;
                                    baqvVar3 = baqvVar2;
                                    cmtzVar11 = cmtzVar10;
                                } else {
                                    obj5 = obj4;
                                    fdciVar14 = fdciVar13;
                                    str11 = str10;
                                    str12 = str9;
                                    baqvVar3 = baqvVar2;
                                    cmtzVar11 = cmtzVar10;
                                    j9 = j5;
                                    axzsVar5 = axzsVar11;
                                    cmnyVar7 = cmnyVar6;
                                    axcyVar8 = axcyVar9;
                                    fdceVar9 = fdceVar8;
                                    fdciVar15 = fdciVar12;
                                    axzsVar4 = axzsVar3;
                                    brvpVar = brvpVarI;
                                    i9 = i7;
                                }
                                j6 = j9;
                                ccziVar2 = avos.a;
                                if (!((Boolean) ccziVar2.e()).booleanValue()) {
                                }
                                cqca.u();
                                return fdciVar31.a;
                            }
                        }
                        return obj4;
                    }
                    aybe aybeVar23 = this.c;
                    Object obj36 = fdciVar8.a;
                    obj36.getClass();
                    this.v = cmnyVar5;
                    this.d = axcyVar5;
                    this.e = fdciVar6;
                    this.f = str3;
                    this.g = fdceVar5;
                    this.h = str4;
                    this.i = fdciVar8;
                    this.j = baqvVarA;
                    this.k = cmtzVar5;
                    cmtzVar7 = cmtzVar5;
                    this.l = null;
                    this.q = i5;
                    this.r = j2;
                    this.a = 9;
                    objN = aybeVar23.n((alqm) obj36, this);
                    break;
                } else {
                    atomicBoolean = new AtomicBoolean(false);
                    final ayae ayaeVar = new ayae(atomicBoolean, aybeVar102, fdciVar8, i4);
                    long j26 = j;
                    eiju eijuVarL = ((avpc) aybeVar102.ac.b()).l((alqm) fdciVar8.a, new fcsu() { // from class: aybc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fcsu
                        public final /* synthetic */ Object b() {
                            return ayaeVar.invoke();
                        }
                    });
                    eijuVarL.getClass();
                    this.v = cmnyVar5;
                    this.d = axcyVar5;
                    this.e = fdciVar6;
                    this.f = str3;
                    this.g = fdceVar5;
                    this.h = str4;
                    this.i = fdciVar8;
                    this.j = atomicBoolean;
                    this.k = cmtzVar5;
                    this.l = null;
                    this.q = i4;
                    j3 = j26;
                    this.r = j3;
                    this.a = 8;
                    objD = auvw.d(eijuVarL, this);
                    obj3 = obj312;
                    break;
                }
                break;
            case 1:
                fcxyVar = null;
                int i30 = this.q;
                fdjxVar = (fdjx) this.v;
                fctl.b(obj);
                iB = i30;
                objP = obj;
                if (!((Boolean) objP).booleanValue()) {
                }
                break;
            case 2:
                long j27 = this.r;
                iB = this.q;
                byte[] bArr2 = (byte[]) this.d;
                fdjx fdjxVar6 = (fdjx) this.v;
                fctl.b(obj);
                jE = j27;
                fdjxVar = fdjxVar6;
                objA = obj;
                bArrA = bArr2;
                objA.getClass();
                aybe aybeVar32 = this.c;
                axcy axcyVar162 = (axcy) objA;
                long epochMilli2 = aybeVar32.W.f().toEpochMilli();
                fcyhVarA = eicg.a(aybeVar32.J);
                ayamVar = new ayam(null, aybeVar32, epochMilli2);
                this.v = fdjxVar;
                this.d = bArrA;
                this.e = axcyVar162;
                this.q = iB;
                this.r = jE;
                this.a = 3;
                if (fdil.a(fcyhVarA, ayamVar, this) != objD4) {
                }
                break;
            case 3:
                long j28 = this.r;
                iB = this.q;
                axcy axcyVar20 = (axcy) this.e;
                bArrA = (byte[]) this.d;
                fdjx fdjxVar7 = (fdjx) this.v;
                fctl.b(obj);
                axcyVar = axcyVar20;
                fdjxVar2 = fdjxVar7;
                jE = j28;
                int i222 = iB;
                byte[] bArr3 = bArrA;
                aybe aybeVar42 = this.c;
                Optional optionalB2 = axcyVar.b();
                final fdap ayafVar2 = ayaf.a;
                Optional map2 = optionalB2.map(new Function() { // from class: aybb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final /* synthetic */ Object apply(Object obj313) {
                        return ayafVar2.invoke(obj313);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                Context context2 = aybeVar42.d;
                bArr3.getClass();
                int iE2 = axcyVar.e();
                String str362 = (String) map2.orElse(null);
                this.v = fdjxVar2;
                this.d = axcyVar;
                this.e = null;
                this.q = i222;
                this.r = jE;
                this.a = 4;
                objQ = aybeVar42.q(context2, bArr3, iE2, str362, this);
                if (objQ != objD4) {
                }
                break;
            case 4:
                long j29 = this.r;
                int i31 = this.q;
                axcyVar2 = (axcy) this.d;
                fdjxVar3 = (fdjx) this.v;
                fctl.b(obj);
                jE = j29;
                i = i31;
                objQ = obj;
                cmnyVar = (cmny) objQ;
                fdciVar = new fdci();
                if (cmnyVar == null) {
                }
                long j202 = cmnyVar == null ? cmnyVar.i : -1L;
                fdceVar = new fdce();
                if (cmnyVar != null) {
                }
                aybe.a.n("Skipping processing of incoming PDU");
                fdciVar2 = fdciVar;
                fdceVar2 = fdceVar;
                cmnyVar2 = cmnyVar;
                i2 = i;
                aybe aybeVar522 = this.c;
                fcyhVarA2 = eicg.a(aybeVar522.af);
                ayajVar = new ayaj(null, aybeVar522);
                this.v = cmnyVar2;
                this.d = fdciVar2;
                this.e = fdceVar2;
                this.f = null;
                this.g = null;
                this.q = i2;
                this.a = 26;
                if (fdil.a(fcyhVarA2, ayajVar, this) == objD4) {
                }
                int i2322 = i2;
                fdce fdceVar2722 = fdceVar2;
                fdciVar31 = fdciVar2;
                cmny cmnyVar2522 = cmnyVar2;
                if (fdciVar31.a != null) {
                }
                cqca.u();
                return fdciVar31.a;
            case 5:
                j = this.r;
                i3 = this.q;
                fdceVar3 = (fdce) this.h;
                str = (String) this.g;
                fdciVar3 = (fdci) this.f;
                axcyVar3 = (axcy) this.e;
                cmny cmnyVar29 = (cmny) this.d;
                fdjx fdjxVar8 = (fdjx) this.v;
                fctl.b(obj);
                fdjxVar4 = fdjxVar8;
                cmnyVar3 = cmnyVar29;
                obj2 = objD4;
                objA2 = obj;
                cmtzVar = (cmtz) objA2;
                String str372 = str;
                fdceVar4 = fdceVar3;
                axcyVar2 = axcyVar3;
                fdciVar4 = fdciVar3;
                str2 = str372;
                ccziVar = avos.a;
                if (((Boolean) ccziVar.e()).booleanValue()) {
                }
                if (!((Boolean) ccziVar.e()).booleanValue()) {
                }
                break;
            case 6:
                j = this.r;
                i3 = this.q;
                cmtzVar2 = (cmtz) this.i;
                fdceVar4 = (fdce) this.h;
                str2 = (String) this.g;
                fdciVar4 = (fdci) this.f;
                axcy axcyVar21 = (axcy) this.e;
                cmnyVar3 = (cmny) this.d;
                fdjxVar4 = (fdjx) this.v;
                fctl.b(obj);
                obj2 = objD4;
                axcyVar4 = axcyVar21;
                objA3 = obj;
                strN = (String) objA3;
                i4 = i3;
                cmtzVar3 = cmtzVar2;
                str3 = str2;
                fdciVar5 = fdciVar4;
                cmnyVar4 = cmnyVar3;
                fdjxVar5 = fdjxVar4;
                str4 = strN;
                fdci fdciVar3222 = new fdci();
                if (!((Boolean) avos.a.e()).booleanValue()) {
                }
                break;
            case 7:
                j = this.r;
                int i32 = this.q;
                fdciVar7 = (fdci) this.l;
                cmtzVar4 = (cmtz) this.k;
                fdciVar8 = (fdci) this.j;
                str4 = (String) this.i;
                fdceVar5 = (fdce) this.h;
                String str50 = (String) this.g;
                fdciVar6 = (fdci) this.f;
                axcyVar5 = (axcy) this.e;
                cmnyVar5 = (cmny) this.d;
                fctl.b(obj);
                i4 = i32;
                str3 = str50;
                objA4 = obj;
                obj3 = objD4;
                alqmVarF = (alqm) objA4;
                cmtz cmtzVar192 = cmtzVar4;
                fdciVar9 = fdciVar7;
                cmtzVar5 = cmtzVar192;
                fdciVar9.a = alqmVarF;
                aybe aybeVar1022 = this.c;
                Object obj3122 = obj3;
                fdciVar8.a = ((alrj) aybeVar1022.C.b()).g((alqm) fdciVar8.a, new ayab(str4));
                if (!((Boolean) avos.a.e()).booleanValue()) {
                }
                break;
            case 8:
                long j30 = this.r;
                int i33 = this.q;
                cmtzVar5 = (cmtz) this.k;
                atomicBoolean = (AtomicBoolean) this.j;
                fdciVar8 = (fdci) this.i;
                str4 = (String) this.h;
                fdceVar5 = (fdce) this.g;
                String str51 = (String) this.f;
                fdciVar6 = (fdci) this.e;
                axcyVar5 = (axcy) this.d;
                cmnyVar5 = (cmny) this.v;
                fctl.b(obj);
                i4 = i33;
                str3 = str51;
                j3 = j30;
                obj3 = objD4;
                objD = obj;
                bojh bojhVar = (bojh) objD;
                ((eksl) aybe.T.h()).E("BCM: conversationId: %s, isNew: %b", bojhVar.C(), atomicBoolean.get());
                bakc bakcVar = new bakc();
                bakcVar.b(bojhVar.C());
                bakcVar.c(atomicBoolean.get());
                baqvVarA = bakcVar.a();
                j2 = j3;
                i5 = i4;
                if (!((Boolean) avos.a.e()).booleanValue()) {
                    break;
                }
                i6 = i5;
                fdceVar6 = fdceVar5;
                str5 = str3;
                cmtzVar6 = cmtzVar5;
                axzsVar = null;
                str6 = str4;
                cmnyVar6 = cmnyVar5;
                fdciVar10 = fdciVar8;
                axcyVar6 = axcyVar5;
                baqvVar = baqvVarA;
                fdciVar11 = fdciVar6;
                cczv cczvVar2 = alvx.a;
                if (!((Boolean) new alvc().get()).booleanValue()) {
                }
                break;
            case 9:
                j2 = this.r;
                i5 = this.q;
                cmtz cmtzVar21 = (cmtz) this.k;
                baqvVarA = (baqv) this.j;
                fdciVar8 = (fdci) this.i;
                str4 = (String) this.h;
                fdceVar5 = (fdce) this.g;
                String str52 = (String) this.f;
                fdciVar6 = (fdci) this.e;
                axcyVar5 = (axcy) this.d;
                cmnyVar5 = (cmny) this.v;
                fctl.b(obj);
                cmtzVar7 = cmtzVar21;
                str3 = str52;
                objN = obj;
                obj3 = objD4;
                axzsVar = (axzs) objN;
                i6 = i5;
                fdceVar6 = fdceVar5;
                str5 = str3;
                cmtzVar6 = cmtzVar7;
                str6 = str4;
                cmnyVar6 = cmnyVar5;
                fdciVar10 = fdciVar8;
                axcyVar6 = axcyVar5;
                baqvVar = baqvVarA;
                fdciVar11 = fdciVar6;
                cczv cczvVar22 = alvx.a;
                if (!((Boolean) new alvc().get()).booleanValue()) {
                }
                break;
            case 10:
                long j31 = this.r;
                i8 = this.q;
                cmtzVar9 = (cmtz) this.l;
                axzsVar2 = (axzs) this.k;
                baqvVar = (baqv) this.j;
                fdciVar10 = (fdci) this.i;
                str6 = (String) this.h;
                fdce fdceVar31 = (fdce) this.g;
                str8 = (String) this.f;
                fdciVar11 = (fdci) this.e;
                axcyVar6 = (axcy) this.d;
                cmnyVar6 = (cmny) this.v;
                fctl.b(obj);
                j4 = j31;
                fdceVar7 = fdceVar31;
                objA5 = obj;
                obj3 = objD4;
                i7 = i8;
                str5 = str8;
                fdceVar6 = fdceVar7;
                axzs axzsVar222 = axzsVar2;
                alqmVarF2 = (alqm) objA5;
                j2 = j4;
                cmtzVar6 = cmtzVar9;
                axzsVar = axzsVar222;
                if (alqmVarF2 == null) {
                }
                brvpVarI = bbbd.g(i7, alqmVarF2);
                cmtzVar8 = cmtzVar6;
                str7 = str5;
                Object obj32222 = obj3;
                aybe aybeVar11222 = this.c;
                long j22222 = j2;
                fcyh fcyhVarA8222 = eicg.a(aybeVar11222.J);
                ayar ayarVar222 = new ayar(null, aybeVar11222, brvpVarI);
                this.v = cmnyVar6;
                this.d = axcyVar6;
                this.e = fdciVar11;
                this.f = str7;
                this.g = fdceVar6;
                this.h = str6;
                this.i = fdciVar10;
                this.j = baqvVar;
                this.k = axzsVar;
                this.l = cmtzVar8;
                this.m = brvpVarI;
                this.q = i7;
                fdce fdceVar28222 = fdceVar6;
                axzs axzsVar21222 = axzsVar;
                j5 = j22222;
                this.r = j5;
                this.a = 11;
                objA6 = fdil.a(fcyhVarA8222, ayarVar222, this);
                obj4 = obj32222;
                if (objA6 != obj4) {
                }
                return obj4;
            case 11:
                long j32 = this.r;
                int i34 = this.q;
                brvp brvpVar18 = (brvp) this.m;
                cmtz cmtzVar22 = (cmtz) this.l;
                axzs axzsVar24 = (axzs) this.k;
                baqv baqvVar15 = (baqv) this.j;
                fdci fdciVar39 = (fdci) this.i;
                String str53 = (String) this.h;
                fdce fdceVar32 = (fdce) this.g;
                String str54 = (String) this.f;
                fdci fdciVar40 = (fdci) this.e;
                axcy axcyVar22 = (axcy) this.d;
                cmny cmnyVar30 = (cmny) this.v;
                fctl.b(obj);
                i7 = i34;
                brvpVarI = brvpVar18;
                j5 = j32;
                obj4 = objD4;
                axcyVar7 = axcyVar22;
                cmnyVar6 = cmnyVar30;
                fdciVar13 = fdciVar40;
                str10 = str54;
                fdceVar8 = fdceVar32;
                str9 = str53;
                fdciVar12 = fdciVar39;
                baqvVar2 = baqvVar15;
                axzsVar3 = axzsVar24;
                cmtzVar10 = cmtzVar22;
                obj5 = obj4;
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (!((Boolean) avos.a.e()).booleanValue()) {
                    break;
                }
                axcy axcyVar172 = axcyVar7;
                z = zBooleanValue;
                cmnyVar7 = cmnyVar6;
                fdciVar14 = fdciVar13;
                fdceVar9 = fdceVar8;
                str11 = str10;
                fdciVar15 = fdciVar12;
                str12 = str9;
                axzsVar4 = axzsVar3;
                baqvVar3 = baqvVar2;
                brvpVar = brvpVarI;
                i9 = i7;
                cmtzVar11 = cmtzVar10;
                j6 = j5;
                axcyVar8 = axcyVar172;
                axzsVar5 = null;
                ccziVar2 = avos.a;
                if (!((Boolean) ccziVar2.e()).booleanValue()) {
                }
                cqca.u();
                return fdciVar31.a;
            case 12:
                boolean z53 = this.s;
                long j33 = this.r;
                int i35 = this.q;
                brvpVarI = (brvp) this.m;
                cmtzVar10 = (cmtz) this.l;
                axzsVar3 = (axzs) this.k;
                baqvVar2 = (baqv) this.j;
                fdciVar12 = (fdci) this.i;
                str9 = (String) this.h;
                fdceVar8 = (fdce) this.g;
                str10 = (String) this.f;
                fdci fdciVar41 = (fdci) this.e;
                axcy axcyVar23 = (axcy) this.d;
                z = z53;
                cmny cmnyVar31 = (cmny) this.v;
                fctl.b(obj);
                i7 = i35;
                j5 = j33;
                obj4 = objD4;
                axcyVar9 = axcyVar23;
                fdciVar13 = fdciVar41;
                cmnyVar6 = cmnyVar31;
                objN2 = obj;
                axzsVar11 = (axzs) objN2;
                if (axzsVar11 != null) {
                }
                j6 = j9;
                ccziVar2 = avos.a;
                if (!((Boolean) ccziVar2.e()).booleanValue()) {
                }
                cqca.u();
                return fdciVar31.a;
            case 13:
                boolean z54 = this.s;
                long j34 = this.r;
                i11 = this.q;
                axzsVar9 = (axzs) this.n;
                brvpVar3 = (brvp) this.m;
                cmtzVar13 = (cmtz) this.l;
                axzsVar10 = (axzs) this.k;
                baqvVar5 = (baqv) this.j;
                fdciVar18 = (fdci) this.i;
                str15 = (String) this.h;
                fdceVar11 = (fdce) this.g;
                str14 = (String) this.f;
                fdciVar17 = (fdci) this.e;
                axcy axcyVar24 = (axcy) this.d;
                cmny cmnyVar32 = (cmny) this.v;
                fctl.b(obj);
                cmnyVar9 = cmnyVar32;
                j7 = j34;
                z3 = z54;
                axcyVar8 = axcyVar24;
                objO = obj;
                z2 = z3;
                obj5 = objD4;
                str13 = str15;
                cmnyVar8 = cmnyVar9;
                j8 = j7;
                axzsVar6 = axzsVar10;
                fdceVar10 = fdceVar11;
                baqvVar4 = baqvVar5;
                brvpVar2 = brvpVar3;
                i10 = i11;
                axzsVar8 = (axzs) objO;
                fdciVar16 = fdciVar18;
                cmtzVar12 = cmtzVar13;
                axzsVar7 = axzsVar9;
                aybe aybeVar1322 = this.c;
                axzsVar12 = axzsVar8;
                zP = aybeVar1322.X.p(i10);
                axzsVar13 = axzsVar7;
                brvpVar4 = brvpVar2;
                cmtzVar14 = cmtzVar12;
                axzsVar14 = axzsVar6;
                fdkf fdkfVarB22 = fdil.b(aybeVar1322.ae, eicg.a(fcyi.a), fdjz.b, new ayag(null, aybeVar1322, i10));
                if (z2) {
                }
                obj6 = axzsVar12;
                obj7 = obj5;
                cmnyVar10 = cmnyVar8;
                fdciVar19 = fdciVar16;
                brvpVar5 = brvpVar4;
                axzsVar15 = axzsVar14;
                cmtzVar15 = cmtzVar14;
                obj8 = axzsVar13;
                z4 = z2;
                fdceVar12 = fdceVar10;
                baqv baqvVar13222 = baqvVar4;
                obj9 = obj8;
                baqvVar6 = baqvVar13222;
                str17 = str13;
                j10 = j8;
                obj10 = obj6;
                cmtzVar16 = cmtzVar15;
                z7 = z4;
                axzsVar17 = axzsVar15;
                fdceVar13 = fdceVar12;
                obj11 = obj7;
                cmnyVar11 = cmnyVar10;
                i12 = i10;
                z8 = false;
                fdci fdciVar342222 = fdciVar17;
                boolean z432222 = zP;
                String str402222 = str14;
                fdci fdciVar352222 = fdciVar19;
                fdceVar10.a = z8;
                aybe aybeVar142222 = this.c;
                fcyh fcyhVarA102222 = eicg.a(aybeVar142222.J);
                Object obj332222 = obj9;
                fdciVar20 = fdciVar342222;
                ayas ayasVar2222 = new ayas(null, baqvVar6, aybeVar142222, brvpVar5, z7, cmtzVar16);
                this.v = cmnyVar11;
                this.d = axcyVar8;
                this.e = fdciVar20;
                this.f = str402222;
                this.g = fdceVar13;
                this.h = str17;
                this.i = fdciVar352222;
                this.j = baqvVar6;
                this.k = axzsVar17;
                this.l = cmtzVar16;
                this.m = brvpVar5;
                this.n = obj332222;
                obj12 = obj10;
                this.o = obj12;
                String str412222 = str17;
                this.p = null;
                int i262222 = i12;
                this.q = i262222;
                axzs axzsVar232222 = axzsVar17;
                long j232222 = j10;
                this.r = j232222;
                this.s = z7;
                this.t = z432222;
                this.a = 15;
                objA7 = fdil.a(fcyhVarA102222, ayasVar2222, this);
                obj13 = obj11;
                if (objA7 == obj13) {
                }
                break;
            case 14:
                boolean z55 = this.t;
                boolean z56 = this.s;
                long j35 = this.r;
                int i36 = this.q;
                Object obj37 = this.p;
                obj8 = this.o;
                fdceVar10 = (fdce) this.n;
                brvpVar5 = (brvp) this.m;
                cmtzVar15 = (cmtz) this.l;
                axzs axzsVar25 = (axzs) this.k;
                baqvVar4 = (baqv) this.j;
                fdci fdciVar42 = (fdci) this.i;
                String str55 = (String) this.h;
                fdceVar12 = (fdce) this.g;
                String str56 = (String) this.f;
                fdci fdciVar43 = (fdci) this.e;
                axcy axcyVar25 = (axcy) this.d;
                cmny cmnyVar33 = (cmny) this.v;
                fctl.b(obj);
                fdciVar19 = fdciVar42;
                str16 = str55;
                str14 = str56;
                fdciVar17 = fdciVar43;
                j8 = j35;
                obj7 = objD4;
                axzsVar16 = axzsVar25;
                axcyVar8 = axcyVar25;
                obj6 = obj37;
                zP = z55;
                cmnyVar10 = cmnyVar33;
                i10 = i36;
                z5 = true;
                z6 = z56;
                objC = obj;
                if (((Boolean) objC).booleanValue()) {
                }
                break;
            case 15:
                boolean z57 = this.t;
                boolean z58 = this.s;
                long j36 = this.r;
                int i37 = this.q;
                Object obj38 = this.o;
                axzs axzsVar26 = (axzs) this.n;
                brvp brvpVar19 = (brvp) this.m;
                cmtz cmtzVar23 = (cmtz) this.l;
                axzs axzsVar27 = (axzs) this.k;
                baqv baqvVar16 = (baqv) this.j;
                fdci fdciVar44 = (fdci) this.i;
                String str57 = (String) this.h;
                fdce fdceVar33 = (fdce) this.g;
                String str58 = (String) this.f;
                fdci fdciVar45 = (fdci) this.e;
                axcy axcyVar26 = (axcy) this.d;
                cmnyVar12 = (cmny) this.v;
                fctl.b(obj);
                i13 = i37;
                obj14 = objD4;
                obj15 = axzsVar26;
                str18 = str58;
                axzsVar18 = axzsVar27;
                z7 = z58;
                str19 = str57;
                fdceVar14 = fdceVar33;
                fdciVar21 = fdciVar44;
                fdciVar20 = fdciVar45;
                obj12 = obj38;
                j11 = j36;
                z9 = z57;
                axcyVar8 = axcyVar26;
                cmtzVar17 = cmtzVar23;
                baqvVar7 = baqvVar16;
                brvpVar5 = brvpVar19;
                axzsVar19 = axzsVar18;
                bvdk bvdkVar72 = (bvdk) obj;
                if (baqvVar7 != null) {
                }
                break;
            case 16:
                boolean z59 = this.t;
                boolean z60 = this.s;
                long j37 = this.r;
                i15 = this.q;
                bvdk bvdkVar10 = (bvdk) this.n;
                axzs axzsVar28 = (axzs) this.m;
                axzs axzsVar29 = (axzs) this.l;
                brvpVar5 = (brvp) this.k;
                axzs axzsVar30 = (axzs) this.j;
                fdci fdciVar46 = (fdci) this.i;
                str20 = (String) this.h;
                fdceVar14 = (fdce) this.g;
                String str59 = (String) this.f;
                z11 = z59;
                fdciVar24 = (fdci) this.e;
                axcy axcyVar27 = (axcy) this.d;
                cmny cmnyVar34 = (cmny) this.v;
                fctl.b(obj);
                str21 = str59;
                fdciVar21 = fdciVar46;
                axzsVar19 = axzsVar30;
                bvdkVar = bvdkVar10;
                objA8 = obj;
                cmnyVar13 = cmnyVar34;
                z12 = z60;
                obj4 = objD4;
                obj17 = axzsVar29;
                axcyVar8 = axcyVar27;
                obj12 = axzsVar28;
                j11 = j37;
                fdci fdciVar362 = fdciVar21;
                baqvVar8 = (baqv) objA8;
                cmnyVar12 = cmnyVar13;
                z10 = z12;
                fdciVar23 = fdciVar362;
                fdci fdciVar372 = fdciVar24;
                obj16 = obj4;
                fdceVar15 = fdceVar14;
                fdciVar22 = fdciVar372;
                long j242 = j11;
                i14 = i15;
                obj15 = obj17;
                str18 = str21;
                j12 = j242;
                akbs akbsVar22 = (akbs) this.c.ah.b();
                ConversationIdType conversationIdTypeA32 = baqvVar8.a();
                List listB22 = fcva.b(fdciVar23.a);
                boolean zB22 = baqvVar8.b();
                this.v = cmnyVar12;
                this.d = axcyVar8;
                this.e = fdciVar22;
                this.f = str18;
                this.g = fdceVar15;
                this.h = str20;
                this.i = axzsVar19;
                this.j = brvpVar5;
                this.k = obj15;
                this.l = obj12;
                this.m = bvdkVar;
                this.n = baqvVar8;
                cmny cmnyVar2722 = cmnyVar12;
                this.o = null;
                this.q = i14;
                fdce fdceVar2922 = fdceVar15;
                this.r = j12;
                boolean z4622 = z10;
                this.s = z4622;
                boolean z4722 = z11;
                this.t = z4722;
                this.a = 17;
                z13 = z4722;
                objD2 = akbsVar22.d(conversationIdTypeA32, listB22, zB22, this);
                obj4 = obj16;
                if (objD2 != obj4) {
                }
                return obj4;
            case 17:
                boolean z61 = this.t;
                boolean z62 = this.s;
                long j38 = this.r;
                int i38 = this.q;
                baqv baqvVar17 = (baqv) this.n;
                bvdk bvdkVar11 = (bvdk) this.m;
                axzs axzsVar31 = (axzs) this.l;
                axzs axzsVar32 = (axzs) this.k;
                brvp brvpVar20 = (brvp) this.j;
                axzs axzsVar33 = (axzs) this.i;
                str20 = (String) this.h;
                fdce fdceVar34 = (fdce) this.g;
                str22 = (String) this.f;
                fdci fdciVar47 = (fdci) this.e;
                axcy axcyVar28 = (axcy) this.d;
                cmny cmnyVar35 = (cmny) this.v;
                fctl.b(obj);
                cmnyVar14 = cmnyVar35;
                obj19 = axzsVar32;
                axcyVar10 = axcyVar28;
                baqvVar9 = baqvVar17;
                z13 = z61;
                axzsVar20 = axzsVar33;
                obj20 = axzsVar31;
                i16 = i38;
                fdceVar16 = fdceVar34;
                fdciVar22 = fdciVar47;
                obj18 = objD4;
                z14 = z62;
                brvpVar6 = brvpVar20;
                bvdkVar = bvdkVar11;
                j13 = j38;
                z15 = z14;
                boolean zBooleanValue22 = ((Boolean) obj).booleanValue();
                ConversationIdType conversationIdTypeA22 = baqvVar9.a();
                if (axzsVar20 == null) {
                }
                break;
            case 18:
                boolean z63 = this.u;
                z17 = this.t;
                boolean z64 = this.s;
                long j39 = this.r;
                int i39 = this.q;
                conversationIdType2 = (ConversationIdType) this.n;
                baqv baqvVar18 = (baqv) this.m;
                bvdk bvdkVar12 = (bvdk) this.l;
                axzs axzsVar34 = (axzs) this.k;
                axzs axzsVar35 = (axzs) this.j;
                brvpVar8 = (brvp) this.i;
                String str60 = (String) this.h;
                fdce fdceVar35 = (fdce) this.g;
                z16 = z63;
                String str61 = (String) this.f;
                fdci fdciVar48 = (fdci) this.e;
                axcy axcyVar29 = (axcy) this.d;
                cmny cmnyVar36 = (cmny) this.v;
                fctl.b(obj);
                fdceVar18 = fdceVar35;
                str22 = str61;
                z15 = z64;
                j14 = j39;
                obj23 = axzsVar35;
                axcyVar10 = axcyVar29;
                cmnyVar14 = cmnyVar36;
                obj20 = axzsVar34;
                objA9 = obj;
                bvdkVar = bvdkVar12;
                baqvVar9 = baqvVar18;
                i16 = i39;
                obj22 = objD4;
                str24 = str60;
                fdciVar22 = fdciVar48;
                z13 = z17;
                obj21 = obj23;
                brvpVar7 = brvpVar8;
                fdceVar17 = fdceVar18;
                obj18 = obj22;
                bvdkVar2 = bvdkVar;
                str23 = str24;
                conversationIdType = conversationIdType2;
                String str4322 = str22;
                obj24 = obj20;
                baqvVar10 = baqvVar9;
                boolean z4822 = z15;
                int i2822 = i16;
                j15 = j14;
                if (obj21 != null) {
                }
                break;
            case 19:
                boolean z65 = this.u;
                z21 = this.t;
                boolean z66 = this.s;
                long j40 = this.r;
                i17 = this.q;
                ConversationIdType conversationIdType6 = (ConversationIdType) this.m;
                baqv baqvVar19 = (baqv) this.l;
                bvdkVar3 = (bvdk) this.k;
                axzs axzsVar36 = (axzs) this.j;
                brvp brvpVar21 = (brvp) this.i;
                str27 = (String) this.h;
                fdce fdceVar36 = (fdce) this.g;
                String str62 = (String) this.f;
                z16 = z65;
                fdci fdciVar49 = (fdci) this.e;
                axcy axcyVar30 = (axcy) this.d;
                cmny cmnyVar37 = (cmny) this.v;
                fctl.b(obj);
                z18 = z66;
                brvpVar9 = brvpVar21;
                cmnyVar14 = cmnyVar37;
                baqvVar10 = baqvVar19;
                objA10 = obj;
                conversationIdType = conversationIdType6;
                j15 = j40;
                fdceVar20 = fdceVar36;
                fdciVar22 = fdciVar49;
                axcyVar10 = axcyVar30;
                str28 = str62;
                obj24 = axzsVar36;
                String str442 = str28;
                obj18 = objD4;
                str25 = str442;
                cmnyVar15 = cmnyVar14;
                z20 = z16;
                z19 = z21;
                fdciVar25 = fdciVar22;
                obj25 = obj24;
                fdceVar19 = fdceVar20;
                str26 = str27;
                z22 = z18;
                brvpVar10 = brvpVar9;
                if (obj25 != null) {
                }
                break;
            case 20:
                boolean z67 = this.u;
                z26 = this.t;
                boolean z68 = this.s;
                long j41 = this.r;
                i17 = this.q;
                ConversationIdType conversationIdType7 = (ConversationIdType) this.l;
                baqv baqvVar20 = (baqv) this.k;
                bvdkVar3 = (bvdk) this.j;
                brvp brvpVar22 = (brvp) this.i;
                String str63 = (String) this.h;
                fdce fdceVar37 = (fdce) this.g;
                String str64 = (String) this.f;
                fdci fdciVar50 = (fdci) this.e;
                z24 = z67;
                axcy axcyVar31 = (axcy) this.d;
                cmny cmnyVar38 = (cmny) this.v;
                fctl.b(obj);
                cmnyVar16 = cmnyVar38;
                objA11 = obj;
                z22 = z68;
                obj26 = objD4;
                str25 = str64;
                axcyVar10 = axcyVar31;
                str26 = str63;
                fdciVar26 = fdciVar50;
                baqvVar10 = baqvVar20;
                fdceVar19 = fdceVar37;
                brvpVar10 = brvpVar22;
                conversationIdType = conversationIdType7;
                j15 = j41;
                z23 = z22;
                z25 = z26;
                fdciVar25 = fdciVar26;
                obj18 = obj26;
                axcyVar11 = axcyVar10;
                fdceVar21 = fdceVar19;
                brvpVar11 = brvpVar10;
                bvdkVar4 = bvdkVar3;
                i18 = i17;
                str29 = str25;
                str30 = str26;
                cmnyVar17 = cmnyVar16;
                aybe aybeVar1622 = this.c;
                z27 = z25;
                ((bwwe) aybeVar1622.V.b()).f(conversationIdType);
                zG = ((bwwe) aybeVar1622.V.b()).g(conversationIdType);
                cmnyVar17.l = false;
                if (zG) {
                }
                obj27 = obj18;
                brvpVar12 = brvpVar11;
                axcyVar12 = axcyVar11;
                str31 = str30;
                cmnyVar18 = cmnyVar17;
                z28 = z27;
                bvdkVar5 = bvdkVar4;
                z29 = z24;
                baqvVar11 = baqvVar10;
                cmnyVar19 = cmnyVar18;
                conversationIdType3 = conversationIdType;
                i19 = i18;
                j16 = j15;
                str32 = str29;
                z30 = z23;
                z34 = z30;
                z35 = zG;
                z36 = true;
                z37 = z28;
                brvpVar13 = brvpVar12;
                obj28 = obj27;
                axcyVar14 = axcyVar12;
                cmnyVar20 = cmnyVar19;
                z24 = z29;
                fdceVar23 = fdceVar21;
                String str452222 = str31;
                cmnyVar18.m = z36;
                aybe.a.q("New MMS is not read because conversation 2 is enabled");
                if (!z35) {
                }
                aybe aybeVar172222 = this.c;
                fcyh fcyhVarA122222 = eicg.a(aybeVar172222.J);
                ayai ayaiVar2222 = new ayai(null, aybeVar172222, conversationIdType3);
                this.v = cmnyVar20;
                this.d = axcyVar14;
                this.e = fdciVar25;
                this.f = str32;
                this.g = fdceVar23;
                this.h = str452222;
                this.i = brvpVar13;
                this.j = bvdkVar5;
                this.k = baqvVar11;
                this.l = conversationIdType3;
                this.m = null;
                this.n = null;
                this.q = i19;
                j18 = j16;
                this.r = j18;
                z38 = z37;
                this.s = z38;
                cmny cmnyVar282222 = cmnyVar20;
                this.t = z24;
                this.a = 22;
                objA13 = fdil.a(fcyhVarA122222, ayaiVar2222, this);
                obj29 = obj28;
                if (objA13 != obj29) {
                }
                break;
            case 21:
                boolean z69 = this.u;
                boolean z70 = this.t;
                z33 = this.s;
                long j42 = this.r;
                int i40 = this.q;
                ConversationIdType conversationIdType8 = (ConversationIdType) this.m;
                baqv baqvVar21 = (baqv) this.l;
                bvdk bvdkVar13 = (bvdk) this.k;
                cmny cmnyVar39 = (cmny) this.j;
                brvp brvpVar23 = (brvp) this.i;
                String str65 = (String) this.h;
                fdce fdceVar38 = (fdce) this.g;
                str29 = (String) this.f;
                z24 = z69;
                fdci fdciVar51 = (fdci) this.e;
                axcyVar13 = (axcy) this.d;
                cmny cmnyVar40 = (cmny) this.v;
                fctl.b(obj);
                str31 = str65;
                fdceVar22 = fdceVar38;
                cmnyVar17 = cmnyVar40;
                cmnyVar18 = cmnyVar39;
                objA12 = obj;
                baqvVar10 = baqvVar21;
                i18 = i40;
                z31 = z70;
                obj27 = objD4;
                fdciVar25 = fdciVar51;
                z32 = false;
                brvpVar12 = brvpVar23;
                bvdkVar4 = bvdkVar13;
                conversationIdType = conversationIdType8;
                j17 = j42;
                if (((Boolean) objA12).booleanValue()) {
                }
                axcyVar12 = axcyVar13;
                zG = z32;
                z28 = z31;
                z29 = z24;
                cmnyVar19 = cmnyVar17;
                bvdkVar5 = bvdkVar4;
                baqvVar11 = baqvVar10;
                conversationIdType3 = conversationIdType;
                i19 = i18;
                j16 = j17;
                str32 = str29;
                z30 = z33;
                fdceVar21 = fdceVar22;
                z34 = z30;
                z35 = zG;
                z36 = true;
                z37 = z28;
                brvpVar13 = brvpVar12;
                obj28 = obj27;
                axcyVar14 = axcyVar12;
                cmnyVar20 = cmnyVar19;
                z24 = z29;
                fdceVar23 = fdceVar21;
                String str4522222 = str31;
                cmnyVar18.m = z36;
                aybe.a.q("New MMS is not read because conversation 2 is enabled");
                if (!z35) {
                }
                aybe aybeVar1722222 = this.c;
                fcyh fcyhVarA1222222 = eicg.a(aybeVar1722222.J);
                ayai ayaiVar22222 = new ayai(null, aybeVar1722222, conversationIdType3);
                this.v = cmnyVar20;
                this.d = axcyVar14;
                this.e = fdciVar25;
                this.f = str32;
                this.g = fdceVar23;
                this.h = str4522222;
                this.i = brvpVar13;
                this.j = bvdkVar5;
                this.k = baqvVar11;
                this.l = conversationIdType3;
                this.m = null;
                this.n = null;
                this.q = i19;
                j18 = j16;
                this.r = j18;
                z38 = z37;
                this.s = z38;
                cmny cmnyVar2822222 = cmnyVar20;
                this.t = z24;
                this.a = 22;
                objA13 = fdil.a(fcyhVarA1222222, ayaiVar22222, this);
                obj29 = obj28;
                if (objA13 != obj29) {
                }
                break;
            case 22:
                boolean z71 = this.t;
                boolean z72 = this.s;
                long j43 = this.r;
                i20 = this.q;
                ConversationIdType conversationIdType9 = (ConversationIdType) this.l;
                baqv baqvVar22 = (baqv) this.k;
                bvdk bvdkVar14 = (bvdk) this.j;
                brvp brvpVar24 = (brvp) this.i;
                String str66 = (String) this.h;
                fdce fdceVar39 = (fdce) this.g;
                String str67 = (String) this.f;
                fdciVar27 = (fdci) this.e;
                axcy axcyVar32 = (axcy) this.d;
                z39 = z71;
                cmny cmnyVar41 = (cmny) this.v;
                fctl.b(obj);
                cmnyVar21 = cmnyVar41;
                fdceVar24 = fdceVar39;
                conversationIdType3 = conversationIdType9;
                z38 = z72;
                baqvVar11 = baqvVar22;
                axcyVar15 = axcyVar32;
                str34 = str67;
                obj30 = objD4;
                brvpVar13 = brvpVar24;
                bvdkVar6 = bvdkVar14;
                j18 = j43;
                str33 = str66;
                crbi crbiVar2 = (crbi) this.c.Y.b();
                this.v = cmnyVar21;
                this.d = axcyVar15;
                this.e = fdciVar27;
                this.f = str34;
                this.g = fdceVar24;
                this.h = str33;
                this.i = brvpVar13;
                this.j = bvdkVar6;
                this.k = baqvVar11;
                this.l = conversationIdType3;
                this.q = i20;
                this.r = j18;
                this.s = z38;
                fdce fdceVar302 = fdceVar24;
                this.t = z39;
                this.a = 23;
                objL = crbiVar2.l((MessageCoreData) obj, this);
                obj26 = obj30;
                if (objL != obj26) {
                }
                return obj26;
            case 23:
                boolean z73 = this.t;
                boolean z74 = this.s;
                long j44 = this.r;
                i20 = this.q;
                ConversationIdType conversationIdType10 = (ConversationIdType) this.l;
                baqv baqvVar23 = (baqv) this.k;
                bvdkVar6 = (bvdk) this.j;
                brvp brvpVar25 = (brvp) this.i;
                String str68 = (String) this.h;
                fdce fdceVar40 = (fdce) this.g;
                str34 = (String) this.f;
                fdci fdciVar52 = (fdci) this.e;
                axcyVar15 = (axcy) this.d;
                z39 = z73;
                cmny cmnyVar42 = (cmny) this.v;
                fctl.b(obj);
                cmnyVar22 = cmnyVar42;
                z40 = z74;
                j19 = j44;
                obj26 = objD4;
                conversationIdType4 = conversationIdType10;
                fdciVar28 = fdciVar52;
                baqvVar12 = baqvVar23;
                brvpVar14 = brvpVar25;
                str35 = str68;
                fdceVar25 = fdceVar40;
                axcy axcyVar182 = axcyVar15;
                bvdk bvdkVar92 = bvdkVar6;
                String str462 = str34;
                boolean z502 = z39;
                aybe aybeVar182 = this.c;
                fdceVar26 = fdceVar25;
                z41 = z40;
                cmnyVar23 = cmnyVar22;
                conversationIdType5 = conversationIdType4;
                eiju eijuVarA3 = aybeVar182.ai.a("ReceiveMmsMessageAction#executeAction", new ayad(aybeVar182, brvpVar14, fdceVar25, z40, cmnyVar22, conversationIdType4, axcyVar182, j19, str35, baqvVar12, z502, bvdkVar92, str462));
                eijuVarA3.getClass();
                this.v = cmnyVar23;
                this.d = fdciVar28;
                this.e = fdceVar26;
                this.f = fdciVar28;
                this.g = conversationIdType5;
                this.h = null;
                this.i = null;
                this.j = null;
                this.k = null;
                this.l = null;
                this.q = i20;
                this.s = z41;
                this.a = 24;
                objD3 = auvw.d(eijuVarA3, this);
                if (objD3 != obj26) {
                }
                return obj26;
            case 24:
                boolean z75 = this.s;
                i21 = this.q;
                ConversationIdType conversationIdType11 = (ConversationIdType) this.g;
                fdciVar28 = (fdci) this.f;
                fdce fdceVar41 = (fdce) this.e;
                fdci fdciVar53 = (fdci) this.d;
                cmny cmnyVar43 = (cmny) this.v;
                fctl.b(obj);
                fdceVar26 = fdceVar41;
                fdciVar29 = fdciVar53;
                cmnyVar23 = cmnyVar43;
                conversationIdType5 = conversationIdType11;
                obj26 = objD4;
                z41 = z75;
                objD3 = obj;
                fdciVar28.a = objD3;
                if (!fdceVar26.a) {
                }
                cqbd cqbdVarC2 = aybe.a.c();
                cqbdVarC2.I("Received MMS message.");
                cqbdVarC2.d(((MessageCoreData) fdciVar29.a).C());
                cqbdVarC2.w(((MessageCoreData) fdciVar29.a).t());
                cqbdVarC2.u(',');
                cqbdVarC2.c(((MessageCoreData) fdciVar29.a).A());
                cqbdVarC2.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, ((MessageCoreData) fdciVar29.a).u());
                cqbdVarC2.r();
                i2 = i21;
                objD4 = obj26;
                fdciVar2 = fdciVar29;
                cmnyVar2 = cmnyVar23;
                fdceVar2 = fdceVar26;
                aybe aybeVar5222 = this.c;
                fcyhVarA2 = eicg.a(aybeVar5222.af);
                ayajVar = new ayaj(null, aybeVar5222);
                this.v = cmnyVar2;
                this.d = fdciVar2;
                this.e = fdceVar2;
                this.f = null;
                this.g = null;
                this.q = i2;
                this.a = 26;
                if (fdil.a(fcyhVarA2, ayajVar, this) == objD4) {
                }
                int i23222 = i2;
                fdce fdceVar27222 = fdceVar2;
                fdciVar31 = fdciVar2;
                cmny cmnyVar25222 = cmnyVar2;
                if (fdciVar31.a != null) {
                }
                cqca.u();
                return fdciVar31.a;
            case 25:
                z42 = this.s;
                i21 = this.q;
                fdce fdceVar42 = (fdce) this.e;
                fdciVar30 = (fdci) this.d;
                cmnyVar24 = (cmny) this.v;
                fctl.b(obj);
                fdceVar26 = fdceVar42;
                obj26 = objD4;
                if (z42) {
                }
                cmnyVar23 = cmnyVar24;
                fdciVar29 = fdciVar30;
                cqbd cqbdVarC22 = aybe.a.c();
                cqbdVarC22.I("Received MMS message.");
                cqbdVarC22.d(((MessageCoreData) fdciVar29.a).C());
                cqbdVarC22.w(((MessageCoreData) fdciVar29.a).t());
                cqbdVarC22.u(',');
                cqbdVarC22.c(((MessageCoreData) fdciVar29.a).A());
                cqbdVarC22.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, ((MessageCoreData) fdciVar29.a).u());
                cqbdVarC22.r();
                i2 = i21;
                objD4 = obj26;
                fdciVar2 = fdciVar29;
                cmnyVar2 = cmnyVar23;
                fdceVar2 = fdceVar26;
                aybe aybeVar52222 = this.c;
                fcyhVarA2 = eicg.a(aybeVar52222.af);
                ayajVar = new ayaj(null, aybeVar52222);
                this.v = cmnyVar2;
                this.d = fdciVar2;
                this.e = fdceVar2;
                this.f = null;
                this.g = null;
                this.q = i2;
                this.a = 26;
                if (fdil.a(fcyhVarA2, ayajVar, this) == objD4) {
                }
                int i232222 = i2;
                fdce fdceVar272222 = fdceVar2;
                fdciVar31 = fdciVar2;
                cmny cmnyVar252222 = cmnyVar2;
                if (fdciVar31.a != null) {
                }
                cqca.u();
                return fdciVar31.a;
            case 26:
                i2 = this.q;
                fdceVar2 = (fdce) this.e;
                fdciVar2 = (fdci) this.d;
                cmnyVar2 = (cmny) this.v;
                fctl.b(obj);
                int i2322222 = i2;
                fdce fdceVar2722222 = fdceVar2;
                fdciVar31 = fdciVar2;
                cmny cmnyVar2522222 = cmnyVar2;
                if (fdciVar31.a != null) {
                }
                cqca.u();
                return fdciVar31.a;
            default:
                fdciVar31 = (fdci) this.v;
                fctl.b(obj);
                cqca.u();
                return fdciVar31.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ayaa ayaaVar = new ayaa(fcxyVar, this.b, this.c);
        ayaaVar.v = obj;
        return ayaaVar;
    }
}
