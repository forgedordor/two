package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csrt {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/tachyon/TachyonSpamReporter");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fdjx e;
    public final fdjx f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csrt(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fdjx fdjxVar, fdjx fdjxVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.b = fcsuVar;
        this.g = fcsuVar2;
        this.c = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.d = fcsuVar6;
        this.j = fcsuVar7;
        this.e = fdjxVar;
        this.f = fdjxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a A[LOOP:0: B:17:0x0074->B:19:0x007a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final csrn a(ConversationIdType conversationIdType, ParticipantsTable.BindData bindData) {
        int iQ;
        Iterator it;
        ecem.b();
        bojh bojhVarR = ((bakt) this.g.b()).r(conversationIdType);
        if (bojhVarR != null) {
            iQ = bojhVarR.q();
            String strAe = bojhVarR.ae();
            String str = strAe != null ? strAe : "";
            int i = iQ;
            boolean z = !TextUtils.isEmpty(bindData.S());
            fcsu fcsuVar = this.c;
            MessageCoreData messageCoreDataF = ((baxe) fcsuVar.b()).f(conversationIdType);
            long jO = messageCoreDataF == null ? messageCoreDataF.o() : 0L;
            MessageCoreData messageCoreDataI = ((baxe) fcsuVar.b()).i(conversationIdType);
            long jO2 = messageCoreDataI != null ? messageCoreDataI.o() : 0L;
            Set set = csdm.a(bindData.o()).a;
            ArrayList arrayList = new ArrayList(fcva.p(set, 10));
            it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((csdl) it.next()).n));
            }
            List listA = csdy.a((csea) this.i.b(), null, csof.a(conversationIdType), 1);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listA) {
                if (((csnw) obj).c == eoff.SPAM) {
                    arrayList2.add(obj);
                }
            }
            int iD = baxe.d(conversationIdType);
            String strR = bindData.R();
            strR.getClass();
            return new csrn(z, jO, jO2, arrayList, arrayList2, iD, baxe.b(conversationIdType, strR), baxe.a(conversationIdType), i, str);
        }
        iQ = 0;
        int i2 = iQ;
        boolean z2 = !TextUtils.isEmpty(bindData.S());
        fcsu fcsuVar2 = this.c;
        MessageCoreData messageCoreDataF2 = ((baxe) fcsuVar2.b()).f(conversationIdType);
        if (messageCoreDataF2 == null) {
        }
        MessageCoreData messageCoreDataI2 = ((baxe) fcsuVar2.b()).i(conversationIdType);
        long jO22 = messageCoreDataI2 != null ? messageCoreDataI2.o() : 0L;
        Set set2 = csdm.a(bindData.o()).a;
        ArrayList arrayList3 = new ArrayList(fcva.p(set2, 10));
        it = set2.iterator();
        while (it.hasNext()) {
        }
        List listA2 = csdy.a((csea) this.i.b(), null, csof.a(conversationIdType), 1);
        ArrayList arrayList22 = new ArrayList();
        while (r2.hasNext()) {
        }
        int iD2 = baxe.d(conversationIdType);
        String strR2 = bindData.R();
        strR2.getClass();
        return new csrn(z2, jO, jO22, arrayList3, arrayList22, iD2, baxe.b(conversationIdType, strR2), baxe.a(conversationIdType), i2, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(csny csnyVar, csoc csocVar, fcxy fcxyVar) throws Throwable {
        csro csroVar;
        csny csnyVar2;
        csoc csocVar2;
        boolean z;
        csny csnyVar3;
        csoc csocVar3;
        long j;
        csob csobVarC;
        List arrayList;
        long j2;
        boolean z2;
        Object obj;
        ArrayList arrayList2;
        long j3;
        long j4;
        Object objC;
        csny csnyVar4;
        Object obj2;
        int i;
        Object obj3;
        int i2;
        Object objC2;
        int i3;
        long j5;
        long j6;
        boolean z3;
        int i4;
        int i5;
        Object objC3;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        long j7;
        ?? r10;
        ?? r9;
        String str;
        if (fcxyVar instanceof csro) {
            csroVar = (csro) fcxyVar;
            int i10 = csroVar.n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                csroVar.n = i10 - Integer.MIN_VALUE;
            } else {
                csroVar = new csro(this, fcxyVar);
            }
        }
        Object objC4 = csroVar.l;
        fcyl fcylVar = fcyl.a;
        switch (csroVar.n) {
            case 0:
                fctl.b(objC4);
                ecem.b();
                boolean zI = csocVar.i();
                fdkf fdkfVarB = csnyVar.b();
                csnyVar2 = csnyVar;
                csroVar.a = csnyVar2;
                csocVar2 = csocVar;
                csroVar.b = csocVar2;
                csroVar.e = zI;
                csroVar.n = 1;
                Object objC5 = fdkfVarB.c(csroVar);
                if (objC5 == fcylVar) {
                    return fcylVar;
                }
                z = zI;
                objC4 = objC5;
                Instant instant = (Instant) objC4;
                long epochMilli = instant == null ? instant.toEpochMilli() : 0L;
                fdkf fdkfVarD = csnyVar2.d();
                csroVar.a = csnyVar2;
                csroVar.b = csocVar2;
                csroVar.e = z;
                csroVar.f = epochMilli;
                csroVar.n = 2;
                objC4 = fdkfVarD.c(csroVar);
                if (objC4 != fcylVar) {
                    return fcylVar;
                }
                csnyVar3 = csnyVar2;
                csocVar3 = csocVar2;
                j = epochMilli;
                Instant instant2 = (Instant) objC4;
                long epochMilli2 = instant2 != null ? instant2.toEpochMilli() : 0L;
                csobVarC = csocVar3.c();
                if (csobVarC == null) {
                    Set set = csobVarC.b.a;
                    arrayList = new ArrayList(fcva.p(set, 10));
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Integer(((csdl) it.next()).n));
                    }
                } else {
                    arrayList = fcvo.a;
                }
                List listA = csnyVar3.a();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : listA) {
                    if (((csnw) obj4).c == eoff.SPAM) {
                        arrayList3.add(obj4);
                    }
                }
                fdkf fdkfVarG = csnyVar3.g();
                csroVar.a = csnyVar3;
                csroVar.b = csocVar3;
                csroVar.c = arrayList;
                csroVar.d = arrayList3;
                csroVar.e = z;
                csroVar.f = j;
                csroVar.g = epochMilli2;
                csroVar.n = 3;
                objC4 = fdkfVarG.c(csroVar);
                if (objC4 != fcylVar) {
                    return fcylVar;
                }
                j2 = epochMilli2;
                z2 = z;
                obj = arrayList;
                arrayList2 = arrayList3;
                j3 = j;
                j4 = j2;
                int iIntValue = ((Number) objC4).intValue();
                int i11 = csnyVar3.i(csocVar3.l());
                fdkf fdkfVarH = csnyVar3.h();
                csroVar.a = csnyVar3;
                csroVar.b = obj;
                csroVar.c = arrayList2;
                csroVar.d = null;
                csroVar.e = z2;
                csroVar.f = j3;
                csroVar.g = j4;
                csroVar.h = iIntValue;
                csroVar.i = i11;
                csroVar.n = 4;
                objC = fdkfVarH.c(csroVar);
                if (objC != fcylVar) {
                    return fcylVar;
                }
                csnyVar4 = csnyVar3;
                obj2 = obj;
                i = iIntValue;
                objC4 = objC;
                obj3 = arrayList2;
                i2 = i11;
                int iIntValue2 = ((Number) objC4).intValue();
                fdkf fdkfVarF = csnyVar4.f();
                csroVar.a = csnyVar4;
                csroVar.b = obj2;
                csroVar.c = obj3;
                csroVar.e = z2;
                csroVar.f = j3;
                csroVar.g = j4;
                csroVar.h = i;
                csroVar.i = i2;
                csroVar.j = iIntValue2;
                csroVar.n = 5;
                objC2 = fdkfVarF.c(csroVar);
                if (objC2 != fcylVar) {
                    return fcylVar;
                }
                int i12 = i2;
                i3 = iIntValue2;
                objC4 = objC2;
                j5 = j4;
                j6 = j3;
                z3 = z2;
                i4 = i;
                i5 = i12;
                int size = ((Collection) objC4).size();
                fdkf fdkfVarE = csnyVar4.e();
                csroVar.a = obj2;
                csroVar.b = obj3;
                csroVar.c = null;
                csroVar.e = z3;
                csroVar.f = j6;
                csroVar.g = j5;
                csroVar.h = i4;
                csroVar.i = i5;
                csroVar.j = i3;
                csroVar.k = size;
                csroVar.n = 6;
                objC3 = fdkfVarE.c(csroVar);
                if (objC3 != fcylVar) {
                    return fcylVar;
                }
                i6 = size;
                objC4 = objC3;
                Object obj5 = obj2;
                i7 = i3;
                z4 = z3;
                i8 = i4;
                Object obj6 = obj3;
                i9 = i5;
                j7 = j6;
                r10 = obj6;
                r9 = obj5;
                str = (String) objC4;
                if (str == null) {
                    str = "";
                }
                return new csrn(z4, j7, j5, r9, r10, i8, i9, i7, i6, str);
            case 1:
                z = csroVar.e;
                csoc csocVar4 = (csoc) csroVar.b;
                csny csnyVar5 = (csny) csroVar.a;
                fctl.b(objC4);
                csocVar2 = csocVar4;
                csnyVar2 = csnyVar5;
                Instant instant3 = (Instant) objC4;
                if (instant3 == null) {
                }
                fdkf fdkfVarD2 = csnyVar2.d();
                csroVar.a = csnyVar2;
                csroVar.b = csocVar2;
                csroVar.e = z;
                csroVar.f = epochMilli;
                csroVar.n = 2;
                objC4 = fdkfVarD2.c(csroVar);
                if (objC4 != fcylVar) {
                }
                break;
            case 2:
                j = csroVar.f;
                z = csroVar.e;
                csoc csocVar5 = (csoc) csroVar.b;
                csny csnyVar6 = (csny) csroVar.a;
                fctl.b(objC4);
                csocVar3 = csocVar5;
                csnyVar3 = csnyVar6;
                Instant instant22 = (Instant) objC4;
                if (instant22 != null) {
                }
                csobVarC = csocVar3.c();
                if (csobVarC == null) {
                }
                List listA2 = csnyVar3.a();
                ArrayList arrayList32 = new ArrayList();
                while (r0.hasNext()) {
                }
                fdkf fdkfVarG2 = csnyVar3.g();
                csroVar.a = csnyVar3;
                csroVar.b = csocVar3;
                csroVar.c = arrayList;
                csroVar.d = arrayList32;
                csroVar.e = z;
                csroVar.f = j;
                csroVar.g = epochMilli2;
                csroVar.n = 3;
                objC4 = fdkfVarG2.c(csroVar);
                if (objC4 != fcylVar) {
                }
                break;
            case 3:
                long j8 = csroVar.g;
                j = csroVar.f;
                z2 = csroVar.e;
                ?? r102 = csroVar.d;
                Object obj7 = csroVar.c;
                csocVar3 = (csoc) csroVar.b;
                csnyVar3 = (csny) csroVar.a;
                fctl.b(objC4);
                j2 = j8;
                arrayList2 = r102;
                obj = obj7;
                j3 = j;
                j4 = j2;
                int iIntValue3 = ((Number) objC4).intValue();
                int i112 = csnyVar3.i(csocVar3.l());
                fdkf fdkfVarH2 = csnyVar3.h();
                csroVar.a = csnyVar3;
                csroVar.b = obj;
                csroVar.c = arrayList2;
                csroVar.d = null;
                csroVar.e = z2;
                csroVar.f = j3;
                csroVar.g = j4;
                csroVar.h = iIntValue3;
                csroVar.i = i112;
                csroVar.n = 4;
                objC = fdkfVarH2.c(csroVar);
                if (objC != fcylVar) {
                }
                break;
            case 4:
                i2 = csroVar.i;
                i = csroVar.h;
                j4 = csroVar.g;
                j3 = csroVar.f;
                z2 = csroVar.e;
                obj3 = csroVar.c;
                obj2 = (List) csroVar.b;
                csny csnyVar7 = (csny) csroVar.a;
                fctl.b(objC4);
                csnyVar4 = csnyVar7;
                int iIntValue22 = ((Number) objC4).intValue();
                fdkf fdkfVarF2 = csnyVar4.f();
                csroVar.a = csnyVar4;
                csroVar.b = obj2;
                csroVar.c = obj3;
                csroVar.e = z2;
                csroVar.f = j3;
                csroVar.g = j4;
                csroVar.h = i;
                csroVar.i = i2;
                csroVar.j = iIntValue22;
                csroVar.n = 5;
                objC2 = fdkfVarF2.c(csroVar);
                if (objC2 != fcylVar) {
                }
                break;
            case 5:
                i3 = csroVar.j;
                i5 = csroVar.i;
                i4 = csroVar.h;
                long j9 = csroVar.g;
                long j10 = csroVar.f;
                boolean z5 = csroVar.e;
                Object obj8 = csroVar.c;
                List list = (List) csroVar.b;
                csnyVar4 = (csny) csroVar.a;
                fctl.b(objC4);
                j5 = j9;
                j6 = j10;
                z3 = z5;
                obj3 = obj8;
                obj2 = list;
                int size2 = ((Collection) objC4).size();
                fdkf fdkfVarE2 = csnyVar4.e();
                csroVar.a = obj2;
                csroVar.b = obj3;
                csroVar.c = null;
                csroVar.e = z3;
                csroVar.f = j6;
                csroVar.g = j5;
                csroVar.h = i4;
                csroVar.i = i5;
                csroVar.j = i3;
                csroVar.k = size2;
                csroVar.n = 6;
                objC3 = fdkfVarE2.c(csroVar);
                if (objC3 != fcylVar) {
                }
                break;
            case 6:
                int i13 = csroVar.k;
                int i14 = csroVar.j;
                int i15 = csroVar.i;
                int i16 = csroVar.h;
                j5 = csroVar.g;
                long j11 = csroVar.f;
                boolean z6 = csroVar.e;
                List list2 = (List) csroVar.b;
                List list3 = (List) csroVar.a;
                fctl.b(objC4);
                i6 = i13;
                i7 = i14;
                z4 = z6;
                i8 = i16;
                r9 = list3;
                r10 = list2;
                i9 = i15;
                j7 = j11;
                str = (String) objC4;
                if (str == null) {
                }
                return new csrn(z4, j7, j5, r9, r10, i8, i9, i7, i6, str);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:125:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:59:0x0179 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x007c: MOVE (r24 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:125), block:B:21:0x0075 */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014c A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #8 {all -> 0x017b, blocks: (B:52:0x0148, B:54:0x014c), top: B:124:0x0148 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f A[Catch: all -> 0x0179, TryCatch #5 {all -> 0x0179, blocks: (B:56:0x0156, B:57:0x016f, B:58:0x0178), top: B:119:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a3 A[Catch: all -> 0x025f, TRY_ENTER, TryCatch #11 {all -> 0x025f, blocks: (B:73:0x01a3, B:75:0x01a8, B:78:0x01c2, B:83:0x01d1, B:84:0x01d6, B:85:0x01d7, B:88:0x01e1, B:90:0x021a, B:94:0x0239, B:95:0x023e, B:96:0x023f, B:89:0x01fe, B:100:0x025e, B:74:0x01a6), top: B:131:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a6 A[Catch: all -> 0x025f, TryCatch #11 {all -> 0x025f, blocks: (B:73:0x01a3, B:75:0x01a8, B:78:0x01c2, B:83:0x01d1, B:84:0x01d6, B:85:0x01d7, B:88:0x01e1, B:90:0x021a, B:94:0x0239, B:95:0x023e, B:96:0x023f, B:89:0x01fe, B:100:0x025e, B:74:0x01a6), top: B:131:0x01a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /* JADX WARN: Type inference failed for: r10v0, types: [csrr, fcxy] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [fcyl] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ParticipantsTable.BindData bindData, ConversationIdType conversationIdType, List list, boolean z, int i, int i2, int i3, fcxy fcxyVar) throws Throwable {
        csrr csrrVar;
        int i4;
        int i5;
        Object obj;
        int i6;
        ConversationIdType conversationIdType2;
        ConversationIdType conversationIdType3;
        int i7;
        ConversationIdType conversationIdType4;
        String str;
        Object obj2;
        ParticipantsTable.BindData bindData2;
        int i8;
        eieu eieuVar;
        boolean z2;
        ezsq ezsqVar;
        ParticipantsTable.BindData bindData3;
        eieu eieuVar2;
        boolean z3;
        ?? r5;
        ?? r52;
        Throwable th;
        Throwable th2;
        ParticipantsTable.BindData bindData4;
        Object obj3;
        boolean z4;
        Throwable th3;
        ?? r4;
        int i9;
        eieu eieuVar3;
        eieu eieuVar4;
        csrb csrbVar;
        Object obj4;
        ParticipantsTable.BindData bindData5 = bindData;
        int i10 = i2;
        int i11 = i3;
        if (fcxyVar instanceof csrr) {
            csrrVar = (csrr) fcxyVar;
            int i12 = csrrVar.e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                csrrVar.e = i12 - Integer.MIN_VALUE;
            } else {
                csrrVar = new csrr(this, fcxyVar);
            }
        }
        ?? r10 = csrrVar;
        Object obj5 = r10.c;
        ?? r2 = fcyl.a;
        int i13 = r10.e;
        try {
            if (i13 != 0) {
                try {
                } catch (Throwable th4) {
                    th = th4;
                    i4 = i13;
                    i5 = 2;
                    obj = "BugleSpam";
                    i6 = 1;
                    conversationIdType3 = conversationIdType2;
                    z4 = r2;
                    obj3 = bindData5;
                    bindData4 = r10;
                }
                if (i13 != 1) {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z5 = r10.b;
                    eieu eieuVar5 = r10.g;
                    int i14 = r10.j;
                    int i15 = r10.i;
                    i7 = r10.h;
                    conversationIdType4 = r10.f;
                    ?? r102 = r10.a;
                    fctl.b(obj5);
                    str = "TachyonSpamReporter.kt";
                    i11 = i14;
                    i10 = i15;
                    obj2 = "BugleSpam";
                    z3 = z5;
                    eieuVar2 = eieuVar5;
                    i9 = i14;
                    bindData3 = r102;
                    try {
                        ezsqVar = (ezsq) obj5;
                        z3 = z3;
                        eieuVar2 = eieuVar2;
                        r5 = i9;
                        bindData3 = bindData3;
                        try {
                        } catch (Throwable th5) {
                            th = th5;
                            i6 = i7;
                            conversationIdType3 = conversationIdType4;
                            i5 = i10;
                            i4 = i11;
                            z4 = z3;
                            obj3 = eieuVar2;
                            obj = r5;
                            bindData4 = bindData3;
                            eofr eofrVar = z4 ? eofr.REPORTED_SPAM : eofr.REPORTED_NOT_SPAM;
                            csed csedVar = (csed) this.j.b();
                            csog csogVarB = csof.b(conversationIdType3);
                            conversationIdType3.getClass();
                            eofrVar.getClass();
                            if (i6 != 0) {
                            }
                            throw null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r5 = obj2;
                        i6 = i7;
                        conversationIdType3 = conversationIdType4;
                        i5 = i10;
                        i4 = i11;
                        z4 = z3;
                        obj3 = eieuVar2;
                        obj = r5;
                        bindData4 = bindData3;
                        eofr eofrVar2 = z4 ? eofr.REPORTED_SPAM : eofr.REPORTED_NOT_SPAM;
                        csed csedVar2 = (csed) this.j.b();
                        csog csogVarB2 = csof.b(conversationIdType3);
                        conversationIdType3.getClass();
                        eofrVar2.getClass();
                        if (i6 != 0) {
                        }
                        throw null;
                    }
                    if (ezsqVar != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, obj2);
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/tachyon/TachyonSpamReporter", "sendSpamReport", 225, str)).q("TachyonSpamReporter: Spam report sent successfully");
                    th3 = null;
                    r4 = eieuVar2;
                    fczl.a(r4, th3);
                    return fctx.a;
                }
                boolean z6 = r10.b;
                eieu eieuVar6 = r10.g;
                int i16 = r10.j;
                int i17 = r10.i;
                i7 = r10.h;
                conversationIdType4 = r10.f;
                ?? r103 = r10.a;
                fctl.b(obj5);
                str = "TachyonSpamReporter.kt";
                i11 = i16;
                i10 = i17;
                obj2 = "BugleSpam";
                z2 = z6;
                eieuVar = eieuVar6;
                i8 = i16;
                bindData2 = r103;
                try {
                    ezsqVar = (ezsq) obj5;
                    z3 = z2;
                    eieuVar2 = eieuVar;
                    r5 = i8;
                    bindData3 = bindData2;
                    if (ezsqVar != null) {
                    }
                } catch (Throwable th7) {
                    th = th7;
                    i6 = i7;
                    conversationIdType3 = conversationIdType4;
                    i5 = i10;
                    i4 = i11;
                    obj = obj2;
                    z4 = z2;
                    obj3 = eieuVar;
                    bindData4 = bindData2;
                }
            } else {
                fctl.b(obj5);
                ecem.b();
                eieu eieuVarH = eiiy.h("TachyonSpamReporter#sendSpamReport");
                try {
                    cspj cspjVarA = !list.isEmpty() ? ((cspk) this.h.b()).a((MessageCoreData) fcva.S(list)) : null;
                    try {
                        if (z) {
                            try {
                                csrbVar = (csrb) this.d.b();
                            } catch (Throwable th8) {
                                th = th8;
                                eieuVar3 = eieuVarH;
                                obj2 = "BugleSpam";
                            }
                            try {
                                csrn csrnVarA = a(conversationIdType, bindData5);
                                r10.a = bindData5;
                                r10.f = conversationIdType;
                                r10.h = i;
                                r10.i = i10;
                                r10.j = i11;
                                r10.g = eieuVarH;
                                r10.b = true;
                                r10.e = 1;
                                i8 = 0;
                                str = "TachyonSpamReporter.kt";
                                obj2 = "BugleSpam";
                                eieuVar3 = eieuVarH;
                                cspj cspjVar = cspjVarA;
                                obj4 = r2;
                                Object objQ = csrb.q(csrbVar, felv.USER_MARKED_AS_SPAM, bindData5, null, list, csrnVarA, cspjVar, null, r10, 64);
                                if (objQ != obj4) {
                                    obj5 = objQ;
                                    bindData2 = bindData5;
                                    conversationIdType4 = conversationIdType;
                                    i7 = i;
                                    eieuVar = eieuVar3;
                                    z2 = z;
                                    ezsqVar = (ezsq) obj5;
                                    z3 = z2;
                                    eieuVar2 = eieuVar;
                                    r5 = i8;
                                    bindData3 = bindData2;
                                    if (ezsqVar != null) {
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                eieuVar3 = eieuVarH;
                                obj2 = "BugleSpam";
                                eieuVar4 = eieuVar3;
                                obj = obj2;
                                bindData4 = bindData;
                                z4 = z;
                                conversationIdType3 = conversationIdType;
                                i6 = i;
                                i5 = i10;
                                i4 = i11;
                                obj3 = eieuVar4;
                                eofr eofrVar22 = z4 ? eofr.REPORTED_SPAM : eofr.REPORTED_NOT_SPAM;
                                csed csedVar22 = (csed) this.j.b();
                                csog csogVarB22 = csof.b(conversationIdType3);
                                conversationIdType3.getClass();
                                eofrVar22.getClass();
                                if (i6 != 0) {
                                }
                                throw null;
                            }
                        } else {
                            cspj cspjVar2 = cspjVarA;
                            obj4 = r2;
                            str = "TachyonSpamReporter.kt";
                            eieuVar3 = eieuVarH;
                            obj2 = "BugleSpam";
                            csrb csrbVar2 = (csrb) this.d.b();
                            csrn csrnVarA2 = a(conversationIdType, bindData5);
                            r10.a = bindData5;
                            r10.f = conversationIdType;
                            r10.h = i;
                            r10.i = i10;
                            r10.j = i11;
                            try {
                                r10.g = eieuVar3;
                                r10.b = false;
                                r10.e = 2;
                                eieuVar4 = eieuVar3;
                                try {
                                    i9 = 0;
                                    Object objQ2 = csrb.q(csrbVar2, felv.USER_MARKED_AS_NOT_SPAM, bindData5, null, null, csrnVarA2, cspjVar2, null, r10, 72);
                                    if (objQ2 != obj4) {
                                        bindData3 = bindData;
                                        obj5 = objQ2;
                                        conversationIdType4 = conversationIdType;
                                        i7 = i;
                                        eieuVar2 = eieuVar4;
                                        z3 = z;
                                        ezsqVar = (ezsq) obj5;
                                        z3 = z3;
                                        eieuVar2 = eieuVar2;
                                        r5 = i9;
                                        bindData3 = bindData3;
                                        if (ezsqVar != null) {
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    obj = obj2;
                                    bindData4 = bindData;
                                    z4 = z;
                                    conversationIdType3 = conversationIdType;
                                    i6 = i;
                                    i5 = i10;
                                    i4 = i11;
                                    obj3 = eieuVar4;
                                    eofr eofrVar222 = z4 ? eofr.REPORTED_SPAM : eofr.REPORTED_NOT_SPAM;
                                    csed csedVar222 = (csed) this.j.b();
                                    csog csogVarB222 = csof.b(conversationIdType3);
                                    conversationIdType3.getClass();
                                    eofrVar222.getClass();
                                    if (i6 != 0) {
                                    }
                                    throw null;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                eieuVar4 = eieuVar3;
                            }
                        }
                        return obj4;
                    } catch (Throwable th12) {
                        th = th12;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    r52 = eieuVarH;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th14) {
                        fczl.a(r52, th2);
                        throw th14;
                    }
                }
            }
            eofr eofrVar2222 = z4 ? eofr.REPORTED_SPAM : eofr.REPORTED_NOT_SPAM;
            csed csedVar2222 = (csed) this.j.b();
            csog csogVarB2222 = csof.b(conversationIdType3);
            conversationIdType3.getClass();
            eofrVar2222.getClass();
            if (i6 != 0 || i5 == 0) {
                throw null;
            }
            if (csds.a().booleanValue() && csogVarB2222 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (th instanceof fbtf) {
                ekrw ekrwVarH2 = csed.a.h();
                ekrwVarH2.X(eksq.a, obj);
                ((ekrd) ((ekrd) ekrwVarH2).g(th).h("com/google/android/apps/messaging/shared/util/spam/common/SpamErrorHandler", "handleReportError", 120, "SpamErrorHandler.kt")).q("SpamErrorHandler#handleReportError: failed to report spam/not-spam");
            } else {
                ekrw ekrwVarJ = csed.a.j();
                ekrwVarJ.X(eksq.a, obj);
                ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/util/spam/common/SpamErrorHandler", "handleReportError", 125, "SpamErrorHandler.kt")).q("SpamErrorHandler#handleReportError: failed to report spam/not-spam");
            }
            eofg eofgVarA = csedVar2222.a(th);
            csedVar2222.c(th, eofgVarA);
            cryo cryoVar = (cryo) csedVar2222.d.b();
            eofgVarA.getClass();
            if (csds.a().booleanValue() && csogVarB2222 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            th3 = null;
            auvw.k(cryoVar.c, null, null, new cryn(cryoVar, bindData4, conversationIdType3, csogVarB2222, eofrVar2222, i6, i5, i4, eofgVarA, null), 3);
            r4 = obj3;
            fczl.a(r4, th3);
            return fctx.a;
        } catch (Throwable th15) {
            th = th15;
            r52 = obj3;
            th2 = th;
            throw th2;
        }
    }
}
